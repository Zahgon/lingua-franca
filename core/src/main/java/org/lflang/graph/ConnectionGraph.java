package org.lflang.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * This implements a special graph that I call a ConnectionGraph. It differs from the other graphs
 * in that both nodes and edges are parameterizable. So we can annotate nodes and edges. This is
 * needed for the connection graphs because we need to annotate an edge with the delay and whether
 * it is physical or not.
 */
public class ConnectionGraph<V extends Object, E extends Object> {

    private final Map<V, Map<V, Set<E>>> graph = new HashMap<>();

    public void addEdge(V source, V destination, E edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEdges(V source, V destination, Set<E> edges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<V, Set<E>> getUpstreamOf(V node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<V, Set<E>> getDownstreamOf(V node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<V> getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionGraph() {
    }
}
