package org.lflang.generator;

import java.util.LinkedList;
import java.util.List;
import org.lflang.lf.Mode;
import org.lflang.lf.ModeTransition;
import org.lflang.lf.VarRef;

/**
 * Representation of a runtime instance of a mode.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Instances
 */
public class ModeInstance extends NamedInstance<Mode> {

    /**
     * Create a new reaction instance from the specified definition within the specified parent. This
     * constructor should be called only by the ReactorInstance class after all other contents
     * (reactions, etc.) are registered because this constructor call will look them up.
     *
     * @param definition A mode definition.
     * @param parent The parent reactor instance, which cannot be null.
     */
    protected ModeInstance(Mode definition, ReactorInstance parent) {
        super(definition, parent);
        collectMembers();
    }

    ////////////////////////////////////////////////////
    // Member fields.
    /**
     * The action instances belonging to this mode instance.
     */
    public List<ActionInstance> actions = new LinkedList<ActionInstance>();

    /**
     * The reactor instances belonging to this mode instance, in order of declaration.
     */
    public List<ReactorInstance> instantiations = new LinkedList<ReactorInstance>();

    /**
     * List of reaction instances for this reactor instance.
     */
    public List<ReactionInstance> reactions = new LinkedList<ReactionInstance>();

    /**
     * The timer instances belonging to this reactor instance.
     */
    public List<TimerInstance> timers = new LinkedList<TimerInstance>();

    /**
     * The outgoing transitions of this mode.
     */
    public List<Transition> transitions = new LinkedList<Transition>();

    ////////////////////////////////////////////////////
    // Public methods.
    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReactorInstance root() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInitial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setupTranstions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(NamedInstance<?> instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////
    // Private methods.
    private void collectMembers() {
        // Collect timers
        for (var decl : definition.getTimers()) {
            var instance = parent.lookupTimerInstance(decl);
            if (instance != null) {
                this.timers.add(instance);
            }
        }
        // Collect actions
        for (var decl : definition.getActions()) {
            var instance = parent.lookupActionInstance(decl);
            if (instance != null) {
                this.actions.add(instance);
            }
        }
        // Collect reactor instantiation
        for (var decl : definition.getInstantiations()) {
            var instance = parent.lookupReactorInstance(decl);
            if (instance != null) {
                this.instantiations.add(instance);
            }
        }
        // Collect reactions
        for (var decl : definition.getReactions()) {
            var instance = parent.lookupReactionInstance(decl);
            if (instance != null) {
                this.reactions.add(instance);
            }
        }
    }

    ////////////////////////////////////////////////////
    // Data class.
    public static class Transition extends NamedInstance<VarRef> {

        public final ModeInstance source;

        public final ModeInstance target;

        public final ReactionInstance reaction;

        public final ModeTransition type;

        Transition(ModeInstance source, ModeInstance target, ReactionInstance reaction, VarRef definition) {
            super(definition, source.parent);
            this.source = source;
            this.target = target;
            this.reaction = reaction;
            this.type = definition.getTransition() == null ? ModeTransition.RESET : definition.getTransition();
        }

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ReactorInstance root() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ModeTransition getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
