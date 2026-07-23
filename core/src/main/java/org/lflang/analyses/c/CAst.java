package org.lflang.analyses.c;

import java.util.ArrayList;
import java.util.List;

public class CAst {

    public static class AstNode implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class AstNodeUnary extends AstNode implements Visitable {

        public AstNode child;

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class AstNodeBinary extends AstNode implements Visitable {

        public AstNode left;

        public AstNode right;

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An AST node class that can have a list of child nodes with arbitrary length
     */
    public static class AstNodeDynamic extends AstNode implements Visitable {

        public ArrayList<AstNode> children = new ArrayList<>();

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class AssignmentNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * AST node for an IF block. The left node is the condition. The right node is the IF body.
     */
    public static class IfBlockNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * AST node for the body of an IF block. The left node is the THEN branch. The right node is the
     * ELSE branch.
     */
    public static class IfBodyNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LiteralNode extends AstNode implements Visitable {

        public String literal;

        public LiteralNode(String literal) {
            super();
            this.literal = literal;
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LogicalNotNode extends AstNodeUnary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LogicalAndNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LogicalOrNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An Ast node that indicates the code represented by this node is unanalyzable.
     */
    public static class OpaqueNode extends AstNode implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class StatementSequenceNode extends AstNodeDynamic implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class VariableNode extends AstNode implements Visitable {

        public enum Type {

            UNKNOWN, INT, BOOLEAN
        }

        public Type type;

        public String name;

        public VariableNode(String name) {
            super();
            this.type = Type.UNKNOWN;
            this.name = name;
        }

        public VariableNode(Type type, String name) {
            super();
            this.type = type;
            this.name = name;
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Arithmetic operations
     */
    public static class AdditionNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class SubtractionNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class MultiplicationNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class DivisionNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Comparison operators
     */
    public static class EqualNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class NotEqualNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class NegativeNode extends AstNodeUnary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LessThanNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LessEqualNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class GreaterThanNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class GreaterEqualNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * LF built-in operations
     */
    /**
     * AST node for an lf_set call. The left child is the port being set. The right node is the value
     * of the port.
     */
    public static class SetPortNode extends AstNodeBinary implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * AST node for a `lf_schedule(action, additional_delay)` call.
     */
    public static class ScheduleActionNode extends AstNodeDynamic implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * AST node for a `lf_schedule_int(action, additional_delay, integer)` call.
     */
    public static class ScheduleActionIntNode extends AstNodeDynamic implements Visitable {

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Handle state variables appearing as `self-><name>`. If the state variable appears on both sides
     * of an assignment, such as `self-><name> = self-><name> + 1`, then `self-><name>` on the RHS is
     * marked as a "previous state" with `prev` set to true.
     */
    public static class StateVarNode extends AstNode implements Visitable {

        public String name;

        // By default, this is not a previous state.
        public boolean prev = false;

        public StateVarNode(String name) {
            this.name = name;
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Handle trigger values appearing as `<name>->value`
     */
    public static class TriggerValueNode extends AstNode implements Visitable {

        public String name;

        public TriggerValueNode(String name) {
            this.name = name;
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Handle trigger presence appearing as `<name>->is_present`
     */
    public static class TriggerIsPresentNode extends AstNode implements Visitable {

        public String name;

        public TriggerIsPresentNode(String name) {
            this.name = name;
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> T accept(AstVisitor<? extends T> visitor, List<AstNode> nodeList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
