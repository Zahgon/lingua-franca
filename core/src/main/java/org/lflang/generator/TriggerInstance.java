package org.lflang.generator;

import java.util.LinkedHashSet;
import java.util.Set;
import org.lflang.lf.BuiltinTrigger;
import org.lflang.lf.BuiltinTriggerRef;
import org.lflang.lf.TriggerRef;
import org.lflang.lf.Variable;
import org.lflang.lf.impl.VariableImpl;

/**
 * Instance of a trigger (port, action, or timer).
 *
 * @author Marten Lohstroh
 * @author Edward A. Lee
 * @author Alexander Schulz-Rosengarten
 * @ingroup Instances
 */
public class TriggerInstance<T extends Variable> extends NamedInstance<T> {

    /**
     * Construct a new instance with the specified definition and parent. E.g., for a action instance,
     * the definition is Action, and for a port instance, it is Port. These are nodes in the AST. This
     * is protected because only subclasses should be constructed.
     *
     * @param definition The definition in the AST for this instance.
     * @param parent The reactor instance that creates this instance.
     */
    protected TriggerInstance(T definition, ReactorInstance parent) {
        super(definition, parent);
    }

    static TriggerInstance<BuiltinTriggerVariable> builtinTrigger(BuiltinTriggerRef trigger, ReactorInstance parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /////////////////////////////////////////////
    //// Public Methods
    public Set<ReactionInstance> getDependentReactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<ReactionInstance> getDependsOnReactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStartup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /////////////////////////////////////////////
    //// Private Methods
    private boolean isBuiltInType(BuiltinTrigger type) {
        return this.definition instanceof BuiltinTriggerVariable && ((BuiltinTriggerRef) ((BuiltinTriggerVariable) this.definition).definition).getType().equals(type);
    }

    /////////////////////////////////////////////
    //// Protected Fields
    /**
     * Reaction instances that are triggered or read by this trigger. If this port is an output, then
     * the reaction instances belong to the parent of the port's parent. If the port is an input, then
     * the reaction instances belong to the port's parent.
     */
    Set<ReactionInstance> dependentReactions = new LinkedHashSet<>();

    /**
     * Reaction instances that may send data via this port or action. If this is an input port, then
     * the reaction instance belongs to parent of the port's parent. If it is an output port, the
     * reaction instance belongs to the port's parent. If it is an action, then the reaction belongs
     * belongs to the same parent as this action.
     */
    Set<ReactionInstance> dependsOnReactions = new LinkedHashSet<>();

    /////////////////////////////////////////////
    //// Special class for builtin triggers
    /**
     * This class allows to have BuiltinTriggers represented by a Variable type.
     */
    public static class BuiltinTriggerVariable extends VariableImpl {

        /**
         * The builtin trigger type represented by this variable.
         */
        public final BuiltinTrigger type;

        /**
         * The actual TriggerRef definition in the AST.
         */
        public final TriggerRef definition;

        public BuiltinTriggerVariable(BuiltinTriggerRef trigger) {
            this.type = trigger.getType();
            this.definition = trigger;
        }

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setName(String newName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
