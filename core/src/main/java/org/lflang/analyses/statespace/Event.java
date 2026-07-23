package org.lflang.analyses.statespace;

import org.lflang.generator.TriggerInstance;

/**
 * A node in the state space diagram representing a step in the execution of an LF program.
 */
public class Event implements Comparable<Event> {

    private final TriggerInstance<?> trigger;

    private Tag tag;

    public Event(TriggerInstance trigger, Tag tag) {
        this.trigger = trigger;
        this.tag = tag;
    }

    @Override
    public int compareTo(Event e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSameTriggers(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tag getTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TriggerInstance<?> getTrigger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
