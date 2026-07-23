package org.lflang.ast;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.nodemodel.ICompositeNode;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.lflang.ast.MalleableString.Builder;
import org.lflang.ast.MalleableString.Joiner;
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
import org.lflang.lf.ParenthesisListExpression;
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
import org.lflang.lf.Visibility;
import org.lflang.lf.Watchdog;
import org.lflang.lf.WidthSpec;
import org.lflang.lf.WidthTerm;
import org.lflang.lf.util.LfSwitch;
import org.lflang.util.StringUtil;

/**
 * Switch class for converting AST nodes to their textual representation as it would appear in LF
 * code.
 *
 * @ingroup Utilities
 */
public class ToLf extends LfSwitch<MalleableString> {

    private static final Pattern KEEP_FORMAT_COMMENT = Pattern.compile("\\s*(//|#)\\s*keep-format\\s*");

    /**
     * The eObjects in the syntax tree on the path from the root up to and including the current
     * eObject.
     */
    private final ArrayDeque<EObject> callStack = new ArrayDeque<>();

    @Override
    public MalleableString caseCStyleArraySpec(CStyleArraySpec spec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString doSwitch(EObject eObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MalleableString doSwitchHelper(EObject eObject) {
        ICompositeNode node = NodeModelUtils.findActualNodeFor(eObject);
        if (node == null)
            return super.doSwitch(eObject);
        var ancestorComments = getAncestorComments(node);
        Predicate<INode> doesNotBelongToAncestor = n -> !ancestorComments.contains(n);
        List<String> followingComments = getFollowingComments(node, ASTUtils.sameLine(node).and(doesNotBelongToAncestor), doesNotBelongToAncestor).toList();
        var previous = getNextCompositeSibling(node, INode::getPreviousSibling);
        Predicate<INode> doesNotBelongToPrevious = doesNotBelongToAncestor.and(previous == null ? n -> true : ASTUtils.sameLine(previous).negate());
        var allComments = new ArrayList<String>();
        if (eObject.eContents().isEmpty() && !(eObject instanceof Code)) {
            getContainedComments(node).stream().filter(doesNotBelongToAncestor).filter(doesNotBelongToPrevious).map(INode::getText).forEach(allComments::add);
        } else {
            Stream<String> precedingComments = ASTUtils.getPrecedingComments(node, doesNotBelongToPrevious.and(doesNotBelongToAncestor)).map(String::strip);
            precedingComments.forEachOrdered(allComments::add);
            getContainedCodeComments(node).stream().filter(doesNotBelongToAncestor).map(INode::getText).forEach(allComments::add);
        }
        allComments.addAll(followingComments);
        if (allComments.stream().anyMatch(s -> KEEP_FORMAT_COMMENT.matcher(s).matches())) {
            return MalleableString.anyOf(StringUtil.trimCodeBlock(node.getText(), 0)).addComments(followingComments.stream()).setSourceEObject(eObject);
        }
        return super.doSwitch(eObject).addComments(allComments.stream()).setSourceEObject(eObject);
    }

    static Set<INode> getAncestorComments(INode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ICompositeNode getNextCompositeSibling(INode node, Function<INode, INode> getNextSibling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the siblings following `node` up to (and not including) the next non-leaf sibling.
     */
    private static Stream<INode> getFollowingNonCompositeSiblings(ICompositeNode node) {
        INode sibling = node;
        List<INode> ret = new ArrayList<>();
        while ((sibling = sibling.getNextSibling()) != null && !(sibling instanceof ICompositeNode)) {
            ret.add(sibling);
        }
        return ret.stream();
    }

    /**
     * Return comments that follow `node` in the source code and that either satisfy `filter`
     * or that cannot belong to any following sibling of `node`.
     */
    private static Stream<String> getFollowingComments(ICompositeNode node, Predicate<INode> precedingFilter, Predicate<INode> followingFilter) {
        ICompositeNode sibling = getNextCompositeSibling(node, INode::getNextSibling);
        Stream<String> followingSiblingComments = getFollowingNonCompositeSiblings(node).filter(ASTUtils::isComment).filter(followingFilter).map(INode::getText);
        if (sibling == null)
            return followingSiblingComments;
        return Stream.concat(followingSiblingComments, ASTUtils.getPrecedingComments(sibling, precedingFilter));
    }

    /**
     * Return comments contained by `node` that logically belong to this node (and not to any of
     * its children).
     */
    private static List<INode> getContainedCodeComments(INode node) {
        ArrayList<INode> ret = new ArrayList<>();
        boolean inSemanticallyInsignificantLeadingRubbish = true;
        for (INode child : node.getAsTreeIterable()) {
            if (!inSemanticallyInsignificantLeadingRubbish && ASTUtils.isComment(child)) {
                if (!(ASTUtils.isMultilineComment(child) && ASTUtils.isInCode(child)))
                    ret.add(child);
            } else if (!(child instanceof ICompositeNode) && !child.getText().isBlank()) {
                inSemanticallyInsignificantLeadingRubbish = false;
            }
            if (!(child instanceof ICompositeNode) && (child.getText().contains("\n") || child.getText().contains("\r")) && !inSemanticallyInsignificantLeadingRubbish) {
                break;
            } else if (ASTUtils.isInCode(node) && !child.getText().isBlank()) {
                break;
            }
        }
        return ret;
    }

    /**
     * Return all comments that are part of `node`, regardless of where they appear relative to
     * the main content of the node.
     */
    private static List<INode> getContainedComments(INode node) {
        var ret = new ArrayList<INode>();
        for (INode child : node.getAsTreeIterable()) {
            if (ASTUtils.isComment(child))
                ret.add(child);
        }
        return ret;
    }

    @Override
    public MalleableString caseCodeExpr(CodeExpr object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseCode(Code code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseHost(Host host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseLiteral(Literal l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseParameterReference(ParameterReference p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseAttribute(Attribute object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseAttrParm(AttrParm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseTime(Time t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseTypeParm(TypeParm t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseVarRef(VarRef v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseModel(Model object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseImport(Import object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseReactorDecl(ReactorDecl object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseImportedReactor(ImportedReactor object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseReactor(Reactor object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the signature of the given reactor.
     */
    private MalleableString reactorHeader(Reactor object) {
        Builder msb = new Builder();
        if (object.isFederated())
            msb.append("federated ");
        if (object.isMain())
            msb.append("main ");
        if (object.isRealtime())
            msb.append("realtime ");
        msb.append("reactor");
        if (object.getName() != null)
            msb.append(" ").append(object.getName());
        msb.append(list(", ", "<", ">", true, false, true, object.getTypeParms()));
        msb.append(list(true, object.getParameters()));
        if (object.getHost() != null)
            msb.append(" at ").append(doSwitch(object.getHost()));
        if (object.getSuperClasses() != null && !object.getSuperClasses().isEmpty()) {
            msb.append(MalleableString.anyOf(" extends "), new Builder().append("\n").append(MalleableString.anyOf("extends ").indent().indent()).get()).append(object.getSuperClasses().stream().map(ReactorDecl::getName).collect(Collectors.joining(", ")));
        }
        msb.append(String.format(" {%n"));
        return msb.get();
    }

    @Override
    public MalleableString caseTargetDecl(TargetDecl object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseStateVar(StateVar object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseMethod(Method object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseMethodArgument(MethodArgument object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseInput(Input object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseOutput(Output object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseTimer(Timer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseMode(Mode object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseAction(Action object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseReaction(Reaction object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseTriggerRef(TriggerRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseBuiltinTriggerRef(BuiltinTriggerRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseDeadline(Deadline object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseWatchdog(Watchdog object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseSTP(STP object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends EObject> MalleableString handler(T object, String name, Function<T, Expression> getTrigger, Function<T, Code> getCode) {
        return new Builder().append(name).append(list(false, getTrigger.apply(object))).append(" ").append(doSwitch(getCode.apply(object))).get();
    }

    @Override
    public MalleableString caseTardy(Tardy object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString casePreamble(Preamble object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseInstantiation(Instantiation object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseConnection(Connection object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MalleableString minimallyDelimitedList(List<? extends EObject> items) {
        return MalleableString.anyOf(list(", ", " ", "", true, true, true, items), new Builder().append(String.format("%n")).append(list(String.format(",%n"), "", "", true, true, true, items).indent()).get());
    }

    @Override
    public MalleableString caseSerializer(Serializer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseKeyValuePairs(KeyValuePairs object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseBracedListExpression(BracedListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseBracketListExpression(BracketListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseParenthesisListExpression(ParenthesisListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represent a braced list expression. Do not invoke on expressions that may have comments
     * attached.
     */
    private MalleableString bracedListExpression(List<Expression> items) {
        // Note that this strips the trailing comma. There is no way
        // to implement trailing commas with the current set of list() methods AFAIU.
        return list(", ", "{", "}", false, false, true, items);
    }

    @Override
    public MalleableString caseKeyValuePair(KeyValuePair object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseArray(Array object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseElement(Element object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseTypedVariable(TypedVariable object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseVariable(Variable object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseAssignment(Assignment object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseInitializer(Initializer init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseParameter(Parameter object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ensure that equals signs are surrounded by spaces if neither the text before nor the text after
     * has spaces and is not a string.
     */
    private static Predicate<String> conditionalWhitespaceInitializer(MalleableString before, MalleableString after) {
        return it -> (before.isEmpty() && !(after.toString().contains(" ") || after.toString().startsWith("\""))) != it.contains(" = ");
    }

    @Override
    public MalleableString caseExpression(Expression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString casePort(Port object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseWidthSpec(WidthSpec object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseWidthTerm(WidthTerm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseIPV4Host(IPV4Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseIPV6Host(IPV6Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString caseNamedHost(NamedHost object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MalleableString defaultCase(EObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represent the given EList as a string.
     *
     * @param suffix The token marking the end of the list.
     * @param separator The separator separating elements of the list.
     * @param prefix The token marking the start of the list.
     * @param nothingIfEmpty Whether the result should be simplified to the empty string as opposed to
     *     just the prefix and suffix.
     * @param whitespaceRigid Whether any whitespace appearing in the
     * @param suffixSameLine Whether the suffix should be on the same line as the last element.
     * @param items The list of elements to convert to a string.
     */
    private <E extends EObject> MalleableString list(String separator, String prefix, String suffix, boolean nothingIfEmpty, boolean whitespaceRigid, boolean suffixSameLine, List<E> items) {
        return list(separator, prefix, suffix, nothingIfEmpty, whitespaceRigid, suffixSameLine, (Object[]) items.toArray(EObject[]::new));
    }

    private MalleableString list(String separator, String prefix, String suffix, boolean nothingIfEmpty, boolean whitespaceRigid, boolean suffixSameLine, Object... items) {
        if (Arrays.stream(items).allMatch(Objects::isNull)) {
            return MalleableString.anyOf(nothingIfEmpty ? "" : prefix + suffix);
        }
        MalleableString rigid = Arrays.stream(items).sequential().filter(Objects::nonNull).map(it -> {
            if (it instanceof MalleableString ms)
                return ms;
            if (it instanceof EObject eObject)
                return doSwitch(eObject);
            return MalleableString.anyOf(Objects.toString(it));
        }).collect(new Joiner(separator, prefix, suffix));
        if (whitespaceRigid)
            return rigid;
        var rigidList = list(separator.strip() + "\n", "", suffixSameLine ? "" : "\n", nothingIfEmpty, true, suffixSameLine, items);
        return MalleableString.anyOf(rigid, new Builder().append(prefix.stripTrailing() + "\n").append(suffixSameLine ? rigidList.indent().indent() : rigidList.indent()).append(suffix.stripLeading()).get());
    }

    private <E extends EObject> MalleableString list(boolean nothingIfEmpty, EList<E> items) {
        return list(", ", "(", ")", nothingIfEmpty, false, true, items);
    }

    private MalleableString list(boolean nothingIfEmpty, Object... items) {
        return list(", ", "(", ")", nothingIfEmpty, false, true, items);
    }

    private MalleableString typeAnnotationFor(Type type) {
        if (type == null)
            return MalleableString.anyOf("");
        return new Builder().append(": ").append(doSwitch(type)).get();
    }

    private void addAttributes(Builder builder, Supplier<EList<? extends EObject>> getAttributes) {
        if (getAttributes.get() == null)
            return;
        for (var attribute : getAttributes.get()) {
            builder.append(doSwitch(attribute)).append("\n");
        }
    }

    /**
     * Represent a list of groups of statements.
     *
     * @param statementListList A list of groups of statements.
     * @param forceWhitespace Whether to force a line of vertical whitespace regardless of textual
     *     input
     * @return A string representation of `statementListList`.
     */
    private MalleableString indentedStatements(List<EList<? extends EObject>> statementListList, boolean forceWhitespace) {
        var sorted = statementListList.stream().flatMap(List::stream).sequential().sorted(Comparator.comparing(object -> {
            INode node = NodeModelUtils.getNode(object);
            return node == null ? 0 : node.getStartLine();
        })).toList();
        if (sorted.isEmpty())
            return MalleableString.anyOf("");
        var ret = new Builder();
        var first = true;
        for (var object : sorted) {
            if (!first) {
                ret.append("\n".repeat(shouldAddWhitespaceBefore(object, forceWhitespace) ? 2 : 1));
            }
            ret.append(doSwitch(object));
            first = false;
        }
        return ret.append("\n").get().indent();
    }

    private static boolean shouldAddWhitespaceBefore(EObject object, boolean forceWhitespace) {
        INode node = NodeModelUtils.getNode(object);
        if (node == null)
            return true;
        StringBuilder leadingText = new StringBuilder();
        if (!forceWhitespace) {
            for (INode n : node.getAsTreeIterable()) {
                if (n instanceof ICompositeNode)
                    continue;
                if (!ASTUtils.isComment(n) && !n.getText().isBlank())
                    break;
                leadingText.append(n.getText());
            }
        }
        boolean hasLeadingBlankLines = leadingText.toString().lines().skip(1).filter(String::isBlank).count() > 1;
        return forceWhitespace || hasLeadingBlankLines;
    }
}
