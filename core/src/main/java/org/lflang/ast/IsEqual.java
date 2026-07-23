package org.lflang.ast;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.eclipse.emf.ecore.EObject;
import org.lflang.TimeUnit;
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
import org.lflang.lf.Watchdog;
import org.lflang.lf.WidthSpec;
import org.lflang.lf.WidthTerm;
import org.lflang.lf.util.LfSwitch;

/**
 * Switch class that checks if subtrees of the AST are semantically equivalent to each other. Return
 * `false` if they are not equivalent; return `true` or `false` (but preferably
 * `true`) if they are equivalent.
 *
 * @ingroup Utilities
 */
public class IsEqual extends LfSwitch<Boolean> {

    private final EObject otherObject;

    public IsEqual(EObject other) {
        this.otherObject = other;
    }

    @Override
    public Boolean doSwitch(EObject eObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseModel(Model object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseImport(Import object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseReactorDecl(ReactorDecl object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseImportedReactor(ImportedReactor object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseReactor(Reactor object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseTypeParm(TypeParm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseTargetDecl(TargetDecl object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseStateVar(StateVar object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseInitializer(Initializer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseMethod(Method object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseMethodArgument(MethodArgument object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseInput(Input object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseOutput(Output object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseTimer(Timer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseMode(Mode object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseAction(Action object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseAttribute(Attribute object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseAttrParm(AttrParm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseReaction(Reaction object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseTriggerRef(TriggerRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseBuiltinTriggerRef(BuiltinTriggerRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseDeadline(Deadline object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseSTP(STP object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseTardy(Tardy object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean casePreamble(Preamble object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseInstantiation(Instantiation object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseConnection(Connection object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseSerializer(Serializer object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseKeyValuePairs(KeyValuePairs object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseKeyValuePair(KeyValuePair object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseArray(Array object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseElement(Element object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseTypedVariable(TypedVariable object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseVariable(Variable object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseVarRef(VarRef object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseAssignment(Assignment object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseParameter(Parameter object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseExpression(Expression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseBracedListExpression(BracedListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseBracketListExpression(BracketListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseParenthesisListExpression(ParenthesisListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseParameterReference(ParameterReference object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseTime(Time object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean casePort(Port object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseType(Type object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseCStyleArraySpec(CStyleArraySpec object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseWatchdog(Watchdog object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseWidthSpec(WidthSpec object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseWidthTerm(WidthTerm object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseIPV4Host(IPV4Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseIPV6Host(IPV6Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseNamedHost(NamedHost object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseHost(Host object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseCodeExpr(CodeExpr object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseCode(Code object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean caseLiteral(Literal object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean defaultCase(EObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    private UnsupportedOperationException thereIsAMoreSpecificCase(Class<? extends EObject> thisCase, Class<? extends EObject>... moreSpecificCases) {
        return new UnsupportedOperationException(String.format("%ss are %s, so the methods " + "corresponding to those types should be invoked instead.", thisCase.getName(), Arrays.stream(moreSpecificCases).map(Class::getName).map(it -> it + (it.endsWith("s") ? "es" : "s")).collect(Collectors.joining(" or "))));
    }

    private static <T> boolean listsEqualish(List<T> list0, List<T> list1, BiPredicate<T, T> equalish) {
        // e.g., they are both null
        if (list0 == list1)
            return true;
        if (list0.size() != list1.size())
            return false;
        for (int i = 0; i < list0.size(); i++) {
            if (!equalish.test(list0.get(i), list1.get(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Fluently compare a pair of parse tree nodes for equivalence.
     */
    private class ComparisonMachine<E extends EObject> {

        private final E object;

        private final E other;

        private boolean conclusion;

        ComparisonMachine(E object, Class<E> clz) {
            this.object = object;
            this.conclusion = clz.isInstance(otherObject);
            this.other = conclusion ? clz.cast(otherObject) : null;
        }

        <T extends EObject> ComparisonMachine<E> listsEquivalent(Function<E, List<T>> listGetter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        <T> ComparisonMachine<E> listsEqualAsObjects(Function<E, List<T>> listGetter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        <T> boolean listsEqualish(Function<E, ? extends List<T>> listGetter, BiPredicate<T, T> equalish) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        <T> ComparisonMachine<E> equalAsObjects(Function<E, T> propertyGetter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        <T> ComparisonMachine<E> equalAsObjectsModulo(Function<E, T> propertyGetter, Function<T, T> projectionToClassRepresentatives) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        <T extends EObject> ComparisonMachine<E> equivalent(Function<E, T> propertyGetter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        <T extends EObject> ComparisonMachine<E> equivalentModulo(Function<E, T> propertyGetter, Function<T, T> projectionToClassRepresentatives) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
