package org.lflang.analyses.c;

import java.util.List;

/**
 * A base class that provides default implementations of the visit functions. Other C AST visitors
 * extend this class.
 */
public class CBaseAstVisitor<T> extends AbstractAstVisitor<T> implements CAstVisitor<T> {

    @Override
    public T visitAstNode(CAst.AstNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAstNodeUnary(CAst.AstNodeUnary node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAstNodeBinary(CAst.AstNodeBinary node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAstNodeDynamic(CAst.AstNodeDynamic node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAssignmentNode(CAst.AssignmentNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitIfBlockNode(CAst.IfBlockNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitIfBodyNode(CAst.IfBodyNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLiteralNode(CAst.LiteralNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLogicalNotNode(CAst.LogicalNotNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLogicalAndNode(CAst.LogicalAndNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLogicalOrNode(CAst.LogicalOrNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitOpaqueNode(CAst.OpaqueNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitStatementSequenceNode(CAst.StatementSequenceNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitVariableNode(CAst.VariableNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAdditionNode(CAst.AdditionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSubtractionNode(CAst.SubtractionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitMultiplicationNode(CAst.MultiplicationNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitDivisionNode(CAst.DivisionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitEqualNode(CAst.EqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitNotEqualNode(CAst.NotEqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitNegativeNode(CAst.NegativeNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLessThanNode(CAst.LessThanNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLessEqualNode(CAst.LessEqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitGreaterThanNode(CAst.GreaterThanNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitGreaterEqualNode(CAst.GreaterEqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSetPortNode(CAst.SetPortNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitScheduleActionNode(CAst.ScheduleActionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitScheduleActionIntNode(CAst.ScheduleActionIntNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitStateVarNode(CAst.StateVarNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTriggerValueNode(CAst.TriggerValueNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTriggerIsPresentNode(CAst.TriggerIsPresentNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //// With one more parameter.
    @Override
    public T visitAstNode(CAst.AstNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAstNodeUnary(CAst.AstNodeUnary node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAstNodeBinary(CAst.AstNodeBinary node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAstNodeDynamic(CAst.AstNodeDynamic node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAssignmentNode(CAst.AssignmentNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitIfBlockNode(CAst.IfBlockNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitIfBodyNode(CAst.IfBodyNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLiteralNode(CAst.LiteralNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLogicalNotNode(CAst.LogicalNotNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLogicalAndNode(CAst.LogicalAndNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLogicalOrNode(CAst.LogicalOrNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitOpaqueNode(CAst.OpaqueNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitStatementSequenceNode(CAst.StatementSequenceNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitVariableNode(CAst.VariableNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAdditionNode(CAst.AdditionNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSubtractionNode(CAst.SubtractionNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitMultiplicationNode(CAst.MultiplicationNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitDivisionNode(CAst.DivisionNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitEqualNode(CAst.EqualNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitNotEqualNode(CAst.NotEqualNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitNegativeNode(CAst.NegativeNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLessThanNode(CAst.LessThanNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitLessEqualNode(CAst.LessEqualNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitGreaterThanNode(CAst.GreaterThanNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitGreaterEqualNode(CAst.GreaterEqualNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSetPortNode(CAst.SetPortNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitScheduleActionNode(CAst.ScheduleActionNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitScheduleActionIntNode(CAst.ScheduleActionIntNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitStateVarNode(CAst.StateVarNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTriggerValueNode(CAst.TriggerValueNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTriggerIsPresentNode(CAst.TriggerIsPresentNode node, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
