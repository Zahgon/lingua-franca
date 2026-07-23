/**
 * **********
 *  Copyright (c) 2020, The University of California at Berkeley.
 *
 *  Redistribution and use in source and binary forms, with or without modification,
 *  are permitted provided that the following conditions are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice,
 *  this list of conditions and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice,
 *  this list of conditions and the following disclaimer in the documentation
 *  and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON
 *  ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 * *************
 */
package org.lflang.scoping;

import static java.util.Collections.emptyList;
import static org.lflang.ast.ASTUtils.allActions;
import static org.lflang.ast.ASTUtils.allInputs;
import static org.lflang.ast.ASTUtils.allInstantiations;
import static org.lflang.ast.ASTUtils.allOutputs;
import static org.lflang.ast.ASTUtils.allParameters;
import static org.lflang.ast.ASTUtils.allTimers;
import static org.lflang.ast.ASTUtils.allWatchdogs;
import static org.lflang.ast.ASTUtils.toDefinition;
import com.google.inject.Inject;
import java.util.ArrayList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.xtext.naming.SimpleNameProvider;
import org.eclipse.xtext.scoping.IScope;
import org.eclipse.xtext.scoping.Scopes;
import org.eclipse.xtext.scoping.impl.SelectableBasedScope;
import org.lflang.lf.Assignment;
import org.lflang.lf.Connection;
import org.lflang.lf.Deadline;
import org.lflang.lf.Import;
import org.lflang.lf.ImportedReactor;
import org.lflang.lf.Instantiation;
import org.lflang.lf.LfPackage;
import org.lflang.lf.Mode;
import org.lflang.lf.Model;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.ReactorDecl;
import org.lflang.lf.VarRef;
import org.lflang.lf.Watchdog;
import org.lflang.lf.WidthTerm;
import org.lflang.util.ImportUtil;

/**
 * This class enforces custom rules. In particular, it resolves references to parameters, ports,
 * actions, and timers. Ports can be referenced across at most one level of hierarchy. Parameters,
 * actions, and timers can be referenced locally, within the reactor.
 *
 * @author Marten Lohstroh
 * @see <a href="https://www.eclipse.org/Xtext/documentation/303_runtime_concepts.html#scoping"></a>
 */
public class LFScopeProviderImpl extends AbstractLFScopeProvider {

    @Inject
    private SimpleNameProvider nameProvider;

    @Inject
    private LFGlobalScopeProvider scopeProvider;

    /**
     * Enumerate of the kinds of references.
     */
    enum RefType {

        NULL,
        TRIGGER,
        SOURCE,
        EFFECT,
        WATCHDOG,
        DEADLINE,
        CLEFT,
        CRIGHT
    }

    @Override
    public IScope getScope(EObject context, EReference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IScope getScopeForImportedReactor(ImportedReactor context, EReference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IScope getScopeForReactorDecl(EObject obj, EReference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IScope getScopeForWidthTerm(WidthTerm term, EReference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IScope getScopeForParameterReference(ParameterReference term, EReference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IScope getScopeForAssignment(Assignment assignment, EReference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IScope getScopeForVarRef(VarRef variable, EReference reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RefType getRefType(VarRef variable) {
        if (variable.eContainer() instanceof Deadline) {
            return RefType.DEADLINE;
        } else if (variable.eContainer() instanceof Reaction) {
            var reaction = (Reaction) variable.eContainer();
            if (reaction.getTriggers().contains(variable)) {
                return RefType.TRIGGER;
            } else if (reaction.getSources().contains(variable)) {
                return RefType.SOURCE;
            } else if (reaction.getEffects().contains(variable)) {
                return RefType.EFFECT;
            }
        } else if (variable.eContainer() instanceof Connection) {
            var conn = (Connection) variable.eContainer();
            if (conn.getLeftPorts().contains(variable)) {
                return RefType.CLEFT;
            } else if (conn.getRightPorts().contains(variable)) {
                return RefType.CRIGHT;
            }
        } else if (variable.eContainer() instanceof Watchdog) {
            var watchdog = (Watchdog) variable.eContainer();
            if (watchdog.getEffects().contains(variable)) {
                return RefType.EFFECT;
            }
        }
        return RefType.NULL;
    }

    /**
     * Return the nearest enclosing reactor or null if one is not found.
     *
     * @param term A term in the abstract syntax tree.
     */
    private Reactor enclosingReactor(EObject term) {
        EObject reactor = term.eContainer();
        while (reactor != null && !(reactor instanceof Reactor)) {
            reactor = reactor.eContainer();
        }
        return (Reactor) reactor;
    }

    /**
     * If the term is within a Mode before it is within a Reactor, then return that mode. Otherwise,
     * return null.
     *
     * @param term A term in the abstract syntax tree.
     */
    private Mode enclosingMode(EObject term) {
        EObject mode = term.eContainer();
        while (mode != null && !(mode instanceof Mode)) {
            if (mode instanceof Reactor)
                return null;
            mode = mode.eContainer();
        }
        return (Mode) mode;
    }

    /**
     * Return the enclosing Model or null if one is not found.
     *
     * @param term A term in the abstract syntax tree.
     */
    private Model enclosingModel(EObject term) {
        EObject model = term.eContainer();
        while (model != null && !(model instanceof Model)) {
            model = model.eContainer();
        }
        return (Model) model;
    }
}
