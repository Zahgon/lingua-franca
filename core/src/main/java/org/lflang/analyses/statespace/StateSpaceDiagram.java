package org.lflang.analyses.statespace;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.lflang.TimeValue;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.ReactionInstance;
import org.lflang.graph.DirectedGraph;

/**
 * A directed graph representing the state space of an LF program.
 */
public class StateSpaceDiagram extends DirectedGraph<StateSpaceNode> {

    /**
     * The first node of the state space diagram.
     */
    public StateSpaceNode head;

    /**
     * The last node of the state space diagram.
     */
    public StateSpaceNode tail;

    /**
     * The previously encountered node which the tail node goes back to, i.e. the location where the
     * back loop happens.
     */
    public StateSpaceNode loopNode;

    /**
     * Store the state when the loop node is reached for the 2nd time. This is used to calculate the
     * elapsed logical time on the back loop edge.
     */
    public StateSpaceNode loopNodeNext;

    /**
     * The logical time elapsed for each loop iteration.
     */
    public long loopPeriod;

    /**
     * A dot file that represents the diagram
     */
    private CodeBuilder dot;

    /**
     */
    private final boolean compactDot = false;

    @Override
    public void addNode(StateSpaceNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StateSpaceNode getDownstreamNode(StateSpaceNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void display() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CodeBuilder generateDot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
