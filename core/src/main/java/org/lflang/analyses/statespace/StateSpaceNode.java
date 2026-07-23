package org.lflang.analyses.statespace;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.lflang.TimeValue;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.TriggerInstance;

/**
 * A node in the state space diagram representing a step in the execution of an LF program.
 */
public class StateSpaceNode {

    // Set in StateSpaceDiagram.java
    private int index;

    private Tag tag;

    // Readable representation of tag.timestamp
    private TimeValue time;

    private Set<ReactionInstance> reactionsInvoked;

    // A snapshot of the eventQ represented as an ArrayList
    private ArrayList<Event> eventQcopy;

    public StateSpaceNode(Tag tag, Set<ReactionInstance> reactionsInvoked, ArrayList<Event> eventQcopy) {
        this.tag = tag;
        this.eventQcopy = eventQcopy;
        this.reactionsInvoked = reactionsInvoked;
        this.time = TimeValue.fromNanoSeconds(tag.timestamp);
    }

    public void display() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int hash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIndex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tag getTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<ReactionInstance> getReactionsInvoked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayList<Event> getEventQcopy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventQcopy(ArrayList<Event> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
