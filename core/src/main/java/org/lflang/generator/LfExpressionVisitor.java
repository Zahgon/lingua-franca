package org.lflang.generator;

import org.lflang.lf.BracedListExpression;
import org.lflang.lf.BracketListExpression;
import org.lflang.lf.Code;
import org.lflang.lf.CodeExpr;
import org.lflang.lf.Expression;
import org.lflang.lf.LfFactory;
import org.lflang.lf.Literal;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.Time;

/**
 * A visitor for expressions in LF.
 *
 * @author Clément Fournier &lt;clement.fournier@tu-dresden.de&gt;
 * @ingroup Generator
 */
public interface LfExpressionVisitor<P, R> {

    R visitLiteral(Literal expr, P param);

    R visitBracedListExpr(BracedListExpression expr, P param);

    R visitBracketListExpr(BracketListExpression expr, P param);

    R visitTimeLiteral(Time expr, P param);

    R visitCodeExpr(CodeExpr expr, P param);

    R visitParameterRef(ParameterReference expr, P param);

    static <P, R> R dispatch(Expression e, P arg, LfExpressionVisitor<? super P, ? extends R> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Base visitor class where methods are defaulted to a common one.
     */
    abstract class DefaultLfVisitor<P, R> implements LfExpressionVisitor<P, R> {

        abstract R visitExpression(Expression expr, P param);

        @Override
        public R visitLiteral(Literal expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R visitBracedListExpr(BracedListExpression expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R visitTimeLiteral(Time expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R visitCodeExpr(CodeExpr expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R visitParameterRef(ParameterReference expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R visitBracketListExpr(BracketListExpression expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A visitor that deep copies the expression. Can be extended to replace certain expressions
     * during the copy.
     *
     * @param <P> Parameter type
     */
    class LfExpressionDeepCopyVisitor<P> implements LfExpressionVisitor<P, Expression> {

        @Override
        public Expression visitLiteral(Literal expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression visitBracedListExpr(BracedListExpression expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression visitTimeLiteral(Time expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression visitParameterRef(ParameterReference expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression visitBracketListExpr(BracketListExpression expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression visitCodeExpr(CodeExpr expr, P param) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
