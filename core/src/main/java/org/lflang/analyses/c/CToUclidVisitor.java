package org.lflang.analyses.c;

import java.util.ArrayList;
import java.util.List;
import org.lflang.analyses.c.CAst.*;
import org.lflang.analyses.uclid.UclidGenerator;
import org.lflang.generator.ActionInstance;
import org.lflang.generator.NamedInstance;
import org.lflang.generator.PortInstance;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.StateVariableInstance;
import org.lflang.generator.TriggerInstance;

public class CToUclidVisitor extends CBaseAstVisitor<String> {

    /**
     * The Uclid generator instance
     */
    private UclidGenerator generator;

    /**
     * The reaction instance for the generated axiom
     */
    private ReactionInstance.Runtime reaction;

    /**
     * The reactor that contains the reaction
     */
    private ReactorInstance reactor;

    /**
     * A list of all the named instances
     */
    private List<NamedInstance> instances = new ArrayList<NamedInstance>();

    /**
     * Quantified variable
     */
    private final String qv = "i";

    private final String qv2 = "j";

    /**
     * Unchanged variables and triggers
     */
    private List<StateVariableInstance> unchangedStates;

    private List<TriggerInstance> unchangedTriggers;

    // FIXME: Make this more flexible and infer value from program.
    /**
     * Default reset value
     */
    private final String defaultValue = "0";

    private final String defaultPresence = "false";

    /**
     * Constructor
     */
    public CToUclidVisitor(UclidGenerator generator, ReactionInstance.Runtime reaction) {
        this.generator = generator;
        this.reaction = reaction;
        this.reactor = reaction.getReaction().getParent();
        instances.addAll(this.reactor.inputs);
        instances.addAll(this.reactor.outputs);
        instances.addAll(this.reactor.actions);
        instances.addAll(this.reactor.states);
    }

    @Override
    public String visitAdditionNode(AdditionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitAssignmentNode(AssignmentNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitDivisionNode(DivisionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitEqualNode(EqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitGreaterEqualNode(GreaterEqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitGreaterThanNode(GreaterThanNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitIfBlockNode(IfBlockNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitLessEqualNode(LessEqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitLessThanNode(LessThanNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitLiteralNode(LiteralNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitLogicalAndNode(LogicalAndNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitLogicalNotNode(LogicalNotNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitLogicalOrNode(LogicalOrNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitMultiplicationNode(MultiplicationNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitNotEqualNode(NotEqualNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitNegativeNode(NegativeNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitScheduleActionNode(ScheduleActionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitScheduleActionIntNode(ScheduleActionIntNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitSetPortNode(SetPortNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitStateVarNode(StateVarNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitStatementSequenceNode(StatementSequenceNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitSubtractionNode(SubtractionNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitTriggerIsPresentNode(TriggerIsPresentNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitTriggerValueNode(TriggerValueNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitVariableNode(VariableNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /////////////////////////////
    //// Private functions
    /**
     * Look up an instance by name. This function throws an error if an instance is not found.
     */
    private NamedInstance getInstanceByName(String name) {
        for (NamedInstance i : this.instances) {
            if (i instanceof ActionInstance) {
                if (((ActionInstance) i).getDefinition().getName().equals(name)) {
                    return i;
                }
            } else if (i instanceof PortInstance) {
                if (((PortInstance) i).getDefinition().getName().equals(name)) {
                    return i;
                }
            } else if (i instanceof StateVariableInstance) {
                if (((StateVariableInstance) i).getDefinition().getName().equals(name)) {
                    return i;
                }
            }
        }
        throw new RuntimeException("NamedInstance not found!");
    }
}
