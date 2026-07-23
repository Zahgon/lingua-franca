/**
 * **********
 *  Copyright (c) 2019, The University of California at Berkeley.
 *
 *  Redistribution and use in source and binary forms, with or without modification,
 *  are permitted provided that the following conditions are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice,
 *  this list of conditions and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice,
 *  this list of conditions and the following disclaimer in the documentation
 *  and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND ANY
 *  EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF
 *  MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL
 *  THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 *  SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 *  PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 *  INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT,
 *  STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF
 *  THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 * *************
 */
package org.lflang.graph;

import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.lflang.util.CollectionUtil;

/**
 * Directed graph that maps nodes to its upstream and downstream neighbors.
 *
 * @author Marten Lohstroh
 * @author Clément Fournier
 */
public class DirectedGraph<T> implements Graph<T> {

    // Note that while both those maps are mutable, the sets
    // they use as values may not be. They should only be
    // manipulated through CollectionUtil
    // If a node has no neighbors, it is still in the map with an empty set as a value.
    /**
     * Adjacency map from vertices to their downstream immediate neighbors.
     */
    private final Map<T, Set<T>> downstreamAdjacentNodes = new LinkedHashMap<>();

    /**
     * Adjacency map from vertices to their upstream immediate neighbors.
     */
    private final Map<T, Set<T>> upstreamAdjacentNodes = new LinkedHashMap<>();

    protected void graphChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNode(T node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<T> getUpstreamAdjacentNodes(T node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<T> getDownstreamAdjacentNodes(T node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addNode(T node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeNode(T node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addEdge(T sink, T source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addEdges(T sink, List<T> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeEdge(T sink, T source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DirectedGraph<T> copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For a given a two adjacency maps, copy missing edges from the first map to the second.
     *
     * @param srcMap The adjacency map to copy edges from.
     * @param dstMap The adjacency map to copy edges to.
     */
    private void mirror(Map<T, Set<T>> srcMap, Map<T, Set<T>> dstMap) {
        if (srcMap != null && dstMap != null) {
            for (Entry<T, Set<T>> entry : srcMap.entrySet()) {
                var node = entry.getKey();
                var srcEdges = entry.getValue();
                dstMap.compute(node, (_node, dstEdges) -> {
                    // Node does not exist; add it.
                    if (dstEdges == null) {
                        return CollectionUtil.copy(srcEdges);
                    }
                    // Node does exist; add the missing edges.
                    var set = dstEdges;
                    for (T edge : srcEdges) {
                        set = CollectionUtil.plus(set, edge);
                    }
                    return set;
                });
            }
        }
    }

    public void merge(DirectedGraph<T> another) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the set of nodes that have no neighbors listed in the given adjacency map.
     */
    private Set<T> independentNodes(Map<T, Set<T>> adjacencyMap) {
        var independent = new LinkedHashSet<T>();
        for (T node : nodes()) {
            var neighbors = adjacencyMap.get(node);
            if (neighbors == null || neighbors.size() == 0) {
                independent.add(node);
            }
        }
        return independent;
    }

    public Set<T> rootNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<T> leafNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int edgeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<T> nodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toDOT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
