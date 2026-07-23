package org.lflang.generator;

import java.util.List;
import java.util.stream.Collectors;
import org.lflang.InferredType;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Action;
import org.lflang.lf.BracedListExpression;
import org.lflang.lf.BracketListExpression;
import org.lflang.lf.CodeExpr;
import org.lflang.lf.Expression;
import org.lflang.lf.Initializer;
import org.lflang.lf.Literal;
import org.lflang.lf.Parameter;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.ParenthesisListExpression;
import org.lflang.lf.Port;
import org.lflang.lf.StateVar;
import org.lflang.lf.Time;
import org.lflang.lf.Type;

/**
 * Information about the types of a target language. Contains utilities to convert LF expressions
 * and types to the target language. Each code generator is expected to use at least one
 * language-specific instance of this interface.
 *
 * @author Clément Fournier - TU Dresden, INSA Rennes
 * @ingroup Generator
 */
public interface TargetTypes {

    /**
     * Return true if the target supports generics (i.e., parametric polymorphism), false otherwise.
     */
    boolean supportsGenerics();

    /**
     * Return the type of time durations.
     */
    String getTargetTimeType();

    /**
     * Return the type of tags.
     */
    String getTargetTagType();

    default String getTargetParamRef(ParameterReference expr, InferredType typeOrNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetBracedListExpr(BracedListExpression expr, InferredType typeOrNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetBracketListExpr(BracketListExpression expr, InferredType typeOrNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetParenthesistListExpr(ParenthesisListExpression expr, InferredType typeOrNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return an "unknown" type which is used as a default when a type cannot be inferred.
     */
    String getTargetUndefinedType();

    default String escapeIdentifier(String ident) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an expression in the target language that corresponds to the given time value ({@link
     * #getTargetTimeType()}).
     */
    String getTargetTimeExpr(TimeValue timeValue);

    default String getMissingExpr(InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetType(Type type, Initializer init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetType(InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getGenericType(String base, List<String> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetType(Parameter p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetType(StateVar s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetType(Action a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetType(Port p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetInitializer(Initializer init, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetExpr(Expression expr, InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getTargetTimeExpr(Time t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
