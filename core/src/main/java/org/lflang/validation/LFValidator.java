/* Validation checks for Lingua Franca code. */
/**
 * **********
 *  Copyright (c) 2019-2020, The University of California at Berkeley.
 *
 *  Redistribution and use in source and binary forms, with or without modification,
 *  are permitted provided that the following conditions are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice,
 *     this list of conditions and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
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
package org.lflang.validation;

import static org.lflang.AttributeUtils.isEnclave;
import static org.lflang.ast.ASTUtils.allInstantiations;
import static org.lflang.ast.ASTUtils.inferPortWidth;
import static org.lflang.ast.ASTUtils.isGeneric;
import static org.lflang.ast.ASTUtils.toDefinition;
import static org.lflang.ast.ASTUtils.toOriginalText;
import com.google.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.validation.Check;
import org.eclipse.xtext.validation.CheckType;
import org.eclipse.xtext.validation.ValidationMessageAcceptor;
import org.lflang.AttributeUtils;
import org.lflang.InferredType;
import org.lflang.ModelInfo;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.serialization.SupportedSerializers;
import org.lflang.federated.validation.FedValidator;
import org.lflang.generator.GeneratorArguments;
import org.lflang.generator.GeneratorUtils;
import org.lflang.generator.NamedInstance;
import org.lflang.generator.c.TypeParameterizedReactor;
import org.lflang.lf.Action;
import org.lflang.lf.ActionOrigin;
import org.lflang.lf.Assignment;
import org.lflang.lf.Attribute;
import org.lflang.lf.BracedListExpression;
import org.lflang.lf.BracketListExpression;
import org.lflang.lf.BuiltinTrigger;
import org.lflang.lf.BuiltinTriggerRef;
import org.lflang.lf.CodeExpr;
import org.lflang.lf.Connection;
import org.lflang.lf.Deadline;
import org.lflang.lf.Expression;
import org.lflang.lf.Host;
import org.lflang.lf.IPV4Host;
import org.lflang.lf.IPV6Host;
import org.lflang.lf.Import;
import org.lflang.lf.ImportedReactor;
import org.lflang.lf.Initializer;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.lf.Literal;
import org.lflang.lf.Mode;
import org.lflang.lf.ModeTransition;
import org.lflang.lf.Model;
import org.lflang.lf.NamedHost;
import org.lflang.lf.Output;
import org.lflang.lf.Parameter;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.ParenthesisListExpression;
import org.lflang.lf.Port;
import org.lflang.lf.Preamble;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.ReactorDecl;
import org.lflang.lf.Serializer;
import org.lflang.lf.StateVar;
import org.lflang.lf.TargetDecl;
import org.lflang.lf.Time;
import org.lflang.lf.Timer;
import org.lflang.lf.TriggerRef;
import org.lflang.lf.Type;
import org.lflang.lf.TypedVariable;
import org.lflang.lf.VarRef;
import org.lflang.lf.Variable;
import org.lflang.lf.Visibility;
import org.lflang.lf.WidthSpec;
import org.lflang.lf.WidthTerm;
import org.lflang.target.Target;
import org.lflang.target.TargetConfig;
import org.lflang.util.FileUtil;

/**
 * Custom validation checks for Lingua Franca programs.
 *
 * <p>Also see: <a
 * href="https://www.eclipse.org/Xtext/documentation/303_runtime_concepts.html#validation">...</a>
 *
 * @author Edward A. Lee
 * @author Marten Lohstroh
 * @author Matt Weber
 * @author Christian Menard
 * @author Hou Seng Wong
 * @author Clément Fournier
 */
public class LFValidator extends BaseLFValidator {

    // The methods annotated with @Check are automatically invoked on AST nodes matching the types of
    // their arguments. CheckType.FAST ensures that these checks run whenever a file is modified;
    // when CheckType.NORMAL is used, the check is run upon saving.
    // NOTE: please list methods in alphabetical order, and follow a naming convention checkClass,
    // where Class is the AST class.
    @Check(CheckType.FAST)
    public void checkAction(Action action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkInitializer(Initializer init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkBracedExpression(BracedListExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkBracketExpression(BracketListExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkParenthesisExpression(ParenthesisListExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkAssignment(Assignment assignment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve the port type if it is known.
     */
    private Type portTypeIfResolvable(VarRef port) {
        var portType = ((Port) port.getVariable()).getType();
        return port.getContainer() == null ? portType : new TypeParameterizedReactor(port.getContainer(), List.of()).resolveType(portType);
    }

    @Check(CheckType.FAST)
    public void checkConnection(Connection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkDeadline(Deadline deadline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Check that in the C target we have no enclaves within modes.
    @Check(CheckType.NORMAL)
    public void checkCEnclaveNotInMode(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper function to search down the containment hierarchy for enclaves in modes.
     *
     * @param reactor The reactor in which to search for enclaves and modes.
     * @param reactorIsInMode Whether this reactor itself is in a mode.
     */
    private void searchForEnclavesInModes(Reactor reactor, boolean reactorIsInMode) {
        for (var inst : ASTUtils.allInstantiations(reactor)) {
            boolean isInMode = inst.eContainer() instanceof Mode;
            boolean isEnclave = isEnclave(inst);
            if ((isInMode || reactorIsInMode) && isEnclave) {
                error("Enclaves in modes not supported", Literals.WIDTH_SPEC__TERMS);
                return;
            }
            searchForEnclavesInModes(ASTUtils.toDefinition(inst.getReactorClass()), isInMode);
        }
    }

    @Check(CheckType.NORMAL)
    public void checkCEnclaves(Instantiation inst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkEnclaveOnWindows(Instantiation inst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkHost(Host host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check
    public void checkImport(Import imp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check
    public void checkImportedReactor(ImportedReactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkInput(Input input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkInstantiation(Instantiation instantiation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkModel(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.NORMAL)
    public void updateModelInfo(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkOutput(Output output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkParameter(Parameter param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkPreamble(Preamble preamble) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkReaction(Reaction reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkReactorName(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkReactor(Reactor reactor) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkSerializer(Serializer serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkState(StateVar stateVar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkTargetDecl(TargetDecl target) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.NORMAL)
    public void checkTargetProperties(KeyValuePairs targetProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkTimer(Timer timer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkVarRef(VarRef varRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkAttributes(Attribute attr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkMaxWaitAttribute(Attribute attr) {
        // Check that the attribute is at the top level.
        var container = attr.eContainer();
        if (!(container instanceof Instantiation) && !(container instanceof Connection)) {
            warning("maxwait attribute can only be used in an instantiation or connection.", attr, Literals.ATTRIBUTE__ATTR_NAME);
        }
        var top = container.eContainer();
        if (!(top instanceof Reactor) || !((Reactor) top).isFederated()) {
            warning("maxwait attribute can only be used at the top level in a federated reactor.", attr, Literals.ATTRIBUTE__ATTR_NAME);
            return;
        }
    }

    private void checkGlobalAttribute(Attribute attr) {
        var container = attr.eContainer();
        if (!(container instanceof Reactor)) {
            error("The @" + attr.getAttrName() + " attribute is only allowed on a main or federated reactor.", Literals.ATTRIBUTE__ATTR_NAME);
            return;
        }
        Reactor reactor = (Reactor) container;
        if (!reactor.isMain() && !reactor.isFederated()) {
            error("The @" + attr.getAttrName() + " attribute is only allowed on a main or federated reactor.", Literals.ATTRIBUTE__ATTR_NAME);
        }
    }

    private void checkAbsentAfterAttribute(Attribute attr) {
        // Check that the attribute is at the top level.
        var container = attr.eContainer();
        if (!(container instanceof Connection)) {
            warning("absent_after attribute can only be used in a connection.", attr, Literals.ATTRIBUTE__ATTR_NAME);
        }
        var top = container.eContainer();
        if (!(top instanceof Reactor) || !((Reactor) top).isFederated()) {
            warning("absent_after attribute can only be used at the top level in a federated reactor.", attr, Literals.ATTRIBUTE__ATTR_NAME);
            return;
        }
    }

    @Check(CheckType.FAST)
    public void checkWidthSpec(WidthSpec widthSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkReactorIconAttribute(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkInitialMode(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkModeStateNamespace(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkModeTimerNamespace(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkModeActionNamespace(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkModeInstanceNamespace(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkMissingStateResetInMode(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkStateResetWithoutInitialValue(StateVar state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Check(CheckType.FAST)
    public void checkUnspecifiedTransitionType(Reaction reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////////////
    //// Public methods.
    public ValidatorMessageReporter getErrorReporter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ValidationMessageAcceptor getMessageAcceptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////////////
    //// Protected methods.
    @Override
    protected void error(java.lang.String message, org.eclipse.emf.ecore.EStructuralFeature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////////////
    //// Private methods.
    /**
     * For each input, report a conflict if: 1) the input exists and the type doesn't match; or 2) the
     * input has a name clash with variable that is not an input.
     *
     * @param superVars List of typed variables of a particular kind (i.e., inputs, outputs, or
     *     actions), found in a super class.
     * @param sameKind Typed variables of the same kind, found in the subclass.
     * @param allOwn Accumulator of non-conflicting variables incorporated in the subclass.
     * @param conflicts Set of variables that are in conflict, to be used by this function to report
     *     conflicts.
     */
    private <T extends TypedVariable> void checkConflict(EList<T> superVars, EList<T> sameKind, List<Variable> allOwn, HashSet<Variable> conflicts) {
        for (T superVar : superVars) {
            T match = null;
            for (T it : sameKind) {
                if (it.getName().equals(superVar.getName())) {
                    match = it;
                    break;
                }
            }
            List<Variable> rest = new ArrayList<>(allOwn);
            rest.removeIf(it -> sameKind.contains(it));
            if ((match != null && superVar.getType() != match.getType()) || hasNameConflict(superVar, rest)) {
                conflicts.add(superVar);
            } else {
                allOwn.add(superVar);
            }
        }
    }

    /**
     * Check the name of a feature for illegal substrings such as reserved identifiers and names with
     * double leading underscores.
     *
     * @param name The name.
     * @param feature The feature containing the name (for error reporting).
     */
    private void checkName(String name, EStructuralFeature feature) {
        // Raises an error if the string starts with two underscores.
        if (name.length() >= 2 && name.substring(0, 2).equals("__")) {
            error(UNDERSCORE_MESSAGE + name, feature);
        }
        if (this.target.isReservedIdent(name)) {
            error(RESERVED_MESSAGE + name, feature);
        }
        if (this.target == Target.TS) {
            // "actions" is a reserved word within a TS reaction
            if (name.equals("actions")) {
                error(ACTIONS_MESSAGE + name, feature);
            }
        }
    }

    public void typeCheck(Initializer init, InferredType type, EStructuralFeature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkExpressionIsTime(Expression value, EStructuralFeature feature) {
        if (value == null || value instanceof Time) {
            return;
        }
        if (value instanceof ParameterReference) {
            if (!ASTUtils.isOfTimeType(((ParameterReference) value).getParameter()) && target.requiresTypes) {
                error("Referenced parameter is not of time type.", feature);
            }
            return;
        } else if (value instanceof Literal) {
            if (ASTUtils.isZero(((Literal) value).getLiteral())) {
                return;
            }
            if (ASTUtils.isInteger(((Literal) value).getLiteral())) {
                error("Missing time unit.", feature);
                return;
            }
        } else if (target == Target.CPP) {
            if (value instanceof ParenthesisListExpression) {
                final var exprs = ((ParenthesisListExpression) value).getItems();
                if (exprs.size() == 1) {
                    checkExpressionIsTime(exprs.get(0), feature);
                    return;
                }
            } else if (value instanceof BracedListExpression) {
                final var exprs = ((BracedListExpression) value).getItems();
                if (exprs.size() == 1) {
                    checkExpressionIsTime(exprs.get(0), feature);
                    return;
                }
            } else if (value instanceof CodeExpr) {
                // We leave checking of target code expressions to the target compiler
                return;
            }
        }
        // fallthrough
        error("Invalid time value.", feature);
    }

    /**
     * Return the number of main or federated reactors declared.
     *
     * @param iter An iterator over all objects in the resource.
     */
    private int countMainOrFederated(TreeIterator<EObject> iter) {
        int nMain = 0;
        while (iter.hasNext()) {
            EObject obj = iter.next();
            if (!(obj instanceof Reactor)) {
                continue;
            }
            Reactor r = (Reactor) obj;
            if (r.isMain() || r.isFederated()) {
                nMain++;
            }
        }
        return nMain;
    }

    /**
     * Report whether a given reactor has dependencies on a cyclic instantiation pattern. This means
     * the reactor has an instantiation in it -- directly or in one of its contained reactors -- that
     * is self-referential.
     *
     * @param reactor The reactor definition to find out whether it has any dependencies on cyclic
     *     instantiations.
     * @param cycleSet The set of all reactors that are part of an instantiation cycle.
     * @param visited The set of nodes already visited in this graph traversal.
     */
    private boolean dependsOnCycle(Reactor reactor, Set<Reactor> cycleSet, Set<Reactor> visited) {
        Set<Reactor> origins = info.instantiationGraph.getUpstreamAdjacentNodes(reactor);
        if (visited.contains(reactor)) {
            return false;
        } else {
            visited.add(reactor);
            for (Reactor it : origins) {
                if (cycleSet.contains(it) || dependsOnCycle(it, cycleSet, visited)) {
                    // Reached a cycle.
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Report whether the name of the given element matches any variable in the ones to check against.
     *
     * @param element The element to compare against all variables in the given iterable.
     * @param toCheckAgainst Iterable variables to compare the given element against.
     */
    private boolean hasNameConflict(Variable element, Iterable<Variable> toCheckAgainst) {
        int numNameConflicts = 0;
        for (Variable it : toCheckAgainst) {
            if (it.getName().equals(element.getName())) {
                numNameConflicts++;
            }
        }
        return numNameConflicts > 0;
    }

    /**
     * Return true if target is C or a C-based target like CCpp.
     */
    private boolean isCBasedTarget() {
        return (this.target == Target.C || this.target == Target.CCPP);
    }

    /**
     * Report whether a given imported reactor is used in this resource or not.
     *
     * @param reactor The imported reactor to check whether it is used.
     */
    private boolean isUnused(ImportedReactor reactor) {
        TreeIterator<EObject> instantiations = reactor.eResource().getAllContents();
        TreeIterator<EObject> subclasses = reactor.eResource().getAllContents();
        boolean instantiationsCheck = true;
        while (instantiations.hasNext() && instantiationsCheck) {
            EObject obj = instantiations.next();
            if (!(obj instanceof Instantiation)) {
                continue;
            }
            Instantiation inst = (Instantiation) obj;
            instantiationsCheck &= (inst.getReactorClass() != reactor && inst.getReactorClass() != reactor.getReactorClass());
        }
        boolean subclassesCheck = true;
        while (subclasses.hasNext() && subclassesCheck) {
            EObject obj = subclasses.next();
            if (!(obj instanceof Reactor)) {
                continue;
            }
            Reactor subclass = (Reactor) obj;
            for (ReactorDecl decl : subclass.getSuperClasses()) {
                subclassesCheck &= (decl != reactor && decl != reactor.getReactorClass());
            }
        }
        return instantiationsCheck && subclassesCheck;
    }

    /**
     * Return true if the two types match. Unfortunately, xtext does not seem to create a suitable
     * equals() method for Type, so we have to do this manually.
     */
    private boolean sameType(Type type1, Type type2) {
        if (type1 == null) {
            return type2 == null;
        }
        if (type2 == null) {
            return type1 == null;
        }
        // Most common case first.
        if (type1.getId() != null) {
            if (type1.getStars() != null) {
                if (type2.getStars() == null) {
                    return false;
                }
                if (type1.getStars().size() != type2.getStars().size()) {
                    return false;
                }
            }
            return (type1.getId().equals(type2.getId()));
        }
        // Type specification in the grammar is:
        // (time?='time' (arraySpec=ArraySpec)?) | ((id=(DottedName) (stars+='*')* ('<'
        // typeParms+=TypeParm (',' typeParms+=TypeParm)* '>')? (arraySpec=ArraySpec)?) | code=Code);
        if (type1.isTime()) {
            if (!type2.isTime()) {
                return false;
            }
            // Ignore the arraySpec because that is checked when connection
            // is checked for balance.
            return true;
        }
        // Type must be given in a code body
        return type1.getCode().getBody().equals(type2.getCode().getBody());
    }

    //////////////////////////////////////////////////////////////
    //// Private fields.
    /**
     * The error reporter.
     */
    private ValidatorMessageReporter errorReporter = new ValidatorMessageReporter(getMessageAcceptor(), new ValidatorStateAccess());

    /**
     * Helper class containing information about the model.
     */
    private ModelInfo info = new ModelInfo();

    @Inject(optional = true)
    private ValidationMessageAcceptor messageAcceptor;

    /**
     * The declared target.
     */
    private Target target;

    //////////////////////////////////////////////////////////////
    //// Private static constants.
    private static String ACTIONS_MESSAGE = "\"actions\" is a reserved word for the TypeScript target for objects " + "(inputs, outputs, actions, timers, parameters, state, reactor definitions, " + "and reactor instantiation): ";

    private static String HOST_OR_FQN_REGEX = "^([a-z0-9]+(-[a-z0-9]+)*)|(([a-z0-9]+(-[a-z0-9]+)*\\.)+[a-z]{2,})$";

    /**
     * Regular expression to check the validity of IPV4 addresses (due to David M. Syzdek).
     */
    private static String IPV4_REGEX = "((25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])\\.){3,3}" + "(25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])";

    /**
     * Regular expression to check the validity of IPV6 addresses (due to David M. Syzdek), with minor
     * adjustment to allow up to six IPV6 segments (without truncation) in front of an embedded
     * IPv4-address.
     */
    private static String IPV6_REGEX = "(([0-9a-fA-F]{1,4}:){7,7}[0-9a-fA-F]{1,4}|" + "([0-9a-fA-F]{1,4}:){1,7}:|" + "([0-9a-fA-F]{1,4}:){1,6}:[0-9a-fA-F]{1,4}|" + "([0-9a-fA-F]{1,4}:){1,5}(:[0-9a-fA-F]{1,4}){1,2}|" + "([0-9a-fA-F]{1,4}:){1,4}(:[0-9a-fA-F]{1,4}){1,3}|" + "([0-9a-fA-F]{1,4}:){1,3}(:[0-9a-fA-F]{1,4}){1,4}|" + "([0-9a-fA-F]{1,4}:){1,2}(:[0-9a-fA-F]{1,4}){1,5}|" + "[0-9a-fA-F]{1,4}:((:[0-9a-fA-F]{1,4}){1,6})|" + ":((:[0-9a-fA-F]{1,4}){1,7}|:)|" + "fe80:(:[0-9a-fA-F]{0,4}){0,4}%[0-9a-zA-Z]{1,}|" + "::(ffff(:0{1,4}){0,1}:){0,1}" + IPV4_REGEX + "|" + "([0-9a-fA-F]{1,4}:){1,4}:" + IPV4_REGEX + "|" + "([0-9a-fA-F]{1,4}:){1,6}" + IPV4_REGEX + ")";

    private static String RESERVED_MESSAGE = "Reserved words in the target language are not allowed for objects (inputs, outputs, actions," + " timers, parameters, state, reactor definitions, and reactor instantiation): ";

    private static final Set<String> GLOBAL_ATTRIBUTE_NAMES = Set.of("build_type", "logging", "timeout", "fast", "keepalive", "clock_sync", "platform");

    private static List<String> SPACING_VIOLATION_POLICIES = List.of("defer", "drop", "replace", "update");

    private static String UNDERSCORE_MESSAGE = "Names of objects (inputs, outputs, actions, timers, parameters, " + "state, reactor definitions, and reactor instantiation) may not start with \"__\": ";

    private static String USERNAME_REGEX = "^[a-z_]([a-z0-9_-]{0,31}|[a-z0-9_-]{0,30}\\$)$";
}
