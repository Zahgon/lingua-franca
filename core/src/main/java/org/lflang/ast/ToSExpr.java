package org.lflang.ast;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.util.LineAndColumn;
import org.lflang.ast.ToSExpr.SExpr;
import org.lflang.ast.ToSExpr.SList.Fingerprint;
import org.lflang.ast.ToSExpr.SList.Metadata;
import org.lflang.ast.ToSExpr.SList.SAtom;
import org.lflang.ast.ToSExpr.SList.Sym;
import org.lflang.generator.Position;
import org.lflang.generator.Range;
import org.lflang.lf.Action;
import org.lflang.lf.Array;
import org.lflang.lf.Assignment;
import org.lflang.lf.AttrParm;
import org.lflang.lf.Attribute;
import org.lflang.lf.BracedListExpression;
import org.lflang.lf.BracketListExpression;
import org.lflang.lf.BuiltinTriggerRef;
import org.lflang.lf.CStyleArraySpec;
import org.lflang.lf.Code;
import org.lflang.lf.CodeExpr;
import org.lflang.lf.Connection;
import org.lflang.lf.Deadline;
import org.lflang.lf.Element;
import org.lflang.lf.Expression;
import org.lflang.lf.Host;
import org.lflang.lf.IPV4Host;
import org.lflang.lf.IPV6Host;
import org.lflang.lf.Import;
import org.lflang.lf.ImportedReactor;
import org.lflang.lf.Initializer;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.Literal;
import org.lflang.lf.Method;
import org.lflang.lf.MethodArgument;
import org.lflang.lf.Mode;
import org.lflang.lf.Model;
import org.lflang.lf.NamedHost;
import org.lflang.lf.Output;
import org.lflang.lf.Parameter;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.Port;
import org.lflang.lf.Preamble;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.ReactorDecl;
import org.lflang.lf.STP;
import org.lflang.lf.Serializer;
import org.lflang.lf.StateVar;
import org.lflang.lf.Tardy;
import org.lflang.lf.TargetDecl;
import org.lflang.lf.Time;
import org.lflang.lf.Timer;
import org.lflang.lf.TriggerRef;
import org.lflang.lf.Type;
import org.lflang.lf.TypeParm;
import org.lflang.lf.TypedVariable;
import org.lflang.lf.VarRef;
import org.lflang.lf.Variable;
import org.lflang.lf.Watchdog;
import org.lflang.lf.WidthSpec;
import org.lflang.lf.WidthTerm;
import org.lflang.lf.util.LfSwitch;

/**
 * Converts an LF model to an S-expression.
 *
 * @ingroup Utilities
 */
public class ToSExpr extends LfSwitch<SExpr> {

    /**
     * The eObjects in the syntax tree on the path from the root up to and including the current
     * eObject.
     */
    private final List<EObject> callStack = new ArrayList<>();

    @Override
    public SExpr doSwitch(EObject theEObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> boolean inside(Class<T> tClass) {
        return callStack.size() >= 2 && tClass.isInstance(callStack.get(callStack.size() - 2));
    }

    private boolean inVarRef() {
        // uses variable, typedvariable, timer, mode, watchdog, port, input, output, action
        return inside(VarRef.class);
    }

    //  private boolean inReaction() {
    //    // uses triggerref
    //    return inside(Reaction.class);
    //  }
    private SExpr doSwitchHelper(EObject theEObject) {
        var node = NodeModelUtils.getNode(theEObject);
        var range = getLfRange(theEObject);
        var metadata = new Metadata(theEObject.eResource().getURI(), node.getTotalOffset(), range.getStartInclusive().getZeroBasedLine(), range.getStartInclusive().getZeroBasedColumn(), range.getEndExclusive().getZeroBasedLine(), range.getEndExclusive().getZeroBasedColumn());
        var ret = super.doSwitch(theEObject);
        ret.setMetadata(metadata);
        return ret;
    }

    private static Range getLfRange(EObject astNode) {
        final INode node = NodeModelUtils.getNode(astNode);
        final LineAndColumn oneBasedLfLineAndColumn = NodeModelUtils.getLineAndColumn(node, node.getTotalOffset());
        Position lfStart = Position.fromOneBased(oneBasedLfLineAndColumn.getLine(), oneBasedLfLineAndColumn.getColumn());
        return new Range(lfStart, lfStart.plus(node.getText()));
    }

    private SExpr sym(String name) {
        return new SAtom<>(new Sym(name));
    }

    private SExpr fingerprint(EObject eObject) {
        try {
            var md = MessageDigest.getInstance("SHA");
            var range = getLfRange(// No two distinct syntactic elements can have the exact same source code
            eObject);
            // range
            // 4 32-bit ints
            var locBuffer = ByteBuffer.allocate(16);
            locBuffer.putInt(range.getStartInclusive().getZeroBasedLine());
            locBuffer.putInt(range.getStartInclusive().getZeroBasedColumn());
            locBuffer.putInt(range.getEndExclusive().getZeroBasedLine());
            locBuffer.putInt(range.getEndExclusive().getZeroBasedColumn());
            md.update(locBuffer.array());
            md.update(eObject.eResource().getURI().toString().getBytes(StandardCharsets.UTF_8));
            md.update(NodeModelUtils.getNode(eObject).getText().getBytes(StandardCharsets.// FIXME: this is probably redundant, but I am leaving it in for
            UTF_8));
            // good measure until we validate this machinery more rigorously
            return new SAtom<>(new Fingerprint(md.digest()));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("should be impossible; SHA is a supported algorithm");
        }
    }

    private SExpr sList(String name, Object... parts) {
        var ret = new ArrayList<SExpr>();
        ret.add(sym(name));
        for (var part : parts) {
            if (part == null) {
                continue;
            }
            if (part instanceof List) {
                throw new IllegalArgumentException("List was not expected");
            }
            if (part instanceof EObject object) {
                ret.add(doSwitch(object));
            } else if (part instanceof SExpr sExpr) {
                ret.add(sExpr);
            } else {
                ret.add(new SAtom<>(part));
            }
        }
        return new SList(ret);
    }

    private <T extends EObject> SExpr sList(String name, List<T> parts) {
        var ret = new ArrayList<SExpr>();
        ret.add(sym(name));
        for (EObject part : parts) {
            ret.add(doSwitch(part));
        }
        if (ret.size() == 1) {
            return null;
        }
        return new SList(ret);
    }

    @Override
    public SExpr caseModel(Model object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseImport(Import object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseReactorDecl(ReactorDecl object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseImportedReactor(ImportedReactor object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseReactor(Reactor object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseTypeParm(TypeParm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseTargetDecl(TargetDecl object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseStateVar(StateVar object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseInitializer(Initializer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseMethod(Method object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseMethodArgument(MethodArgument object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseInput(Input object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseOutput(Output object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseTimer(Timer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseMode(Mode object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseAction(Action object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseReaction(Reaction object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseTriggerRef(TriggerRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseBuiltinTriggerRef(BuiltinTriggerRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseDeadline(Deadline object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseWatchdog(Watchdog object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseSTP(STP object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseTardy(Tardy object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr casePreamble(Preamble object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseInstantiation(Instantiation object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseConnection(Connection object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseSerializer(Serializer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseAttribute(Attribute object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseAttrParm(AttrParm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseKeyValuePairs(KeyValuePairs object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseKeyValuePair(KeyValuePair object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseArray(Array object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseElement(Element object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseTypedVariable(TypedVariable object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseVariable(Variable object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseVarRef(VarRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseAssignment(Assignment object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseParameter(Parameter object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseExpression(Expression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseBracedListExpression(BracedListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseBracketListExpression(BracketListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseParameterReference(ParameterReference object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseTime(Time object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr casePort(Port object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseType(Type object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseCStyleArraySpec(CStyleArraySpec object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseWidthSpec(WidthSpec object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseWidthTerm(WidthTerm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseIPV4Host(IPV4Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseIPV6Host(IPV6Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseNamedHost(NamedHost object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseHost(Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseCode(Code object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseLiteral(Literal object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr caseCodeExpr(CodeExpr object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SExpr defaultCase(EObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract static class SExpr {

        private Optional<Metadata> m = Optional.empty();

        protected abstract String display();

        public void setMetadata(Metadata m) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public class SList extends SExpr {

        private final List<SExpr> parts;

        public SList(List<SExpr> parts) {
            this.parts = parts;
        }

        protected String display() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static class SAtom<T> extends SExpr {

            private final T x;

            public SAtom(T x) {
                this.x = x;
            }

            public String display() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public record Sym(String s) {

            @Override
            public String toString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public record Fingerprint(byte[] digest) {

            @Override
            public String toString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public record Metadata(URI uri, int offset, int startLine, int startCol, int endLine, int endCol) {

            @Override
            public String toString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
