package org.lflang.analyses.c;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.dsl.CBaseVisitor;
import org.lflang.dsl.CParser.*;

/**
 * This visitor class builds an AST from the parse tree of a C program
 */
public class BuildAstParseTreeVisitor extends CBaseVisitor<CAst.AstNode> {

    /**
     * Message reporter for reporting warnings and errors
     */
    MessageReporter messageReporter;

    /**
     * Constructor
     */
    public BuildAstParseTreeVisitor(MessageReporter messageReporter) {
        super();
        this.messageReporter = messageReporter;
    }

    @Override
    public CAst.AstNode visitBlockItemList(BlockItemListContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitBlockItem(BlockItemContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitDeclaration(DeclarationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitStatement(StatementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitExpression(ExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitPrimaryExpression(PrimaryExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // FIXME: More checks needed. This implementation currently silently omit
    // certain cases, such as arr[1].
    @Override
    public CAst.AstNode visitPostfixExpression(PostfixExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitUnaryExpression(UnaryExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitCastExpression(CastExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitMultiplicativeExpression(MultiplicativeExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitAdditiveExpression(AdditiveExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitShiftExpression(ShiftExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitRelationalExpression(RelationalExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitEqualityExpression(EqualityExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitAndExpression(AndExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitExclusiveOrExpression(ExclusiveOrExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitInclusiveOrExpression(InclusiveOrExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitLogicalAndExpression(LogicalAndExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitLogicalOrExpression(LogicalOrExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitConditionalExpression(ConditionalExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitAssignmentExpression(AssignmentExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CAst.AstNode visitSelectionStatement(SelectionStatementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
