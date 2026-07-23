package org.lflang.generator;

import java.util.*;
import java.util.stream.Collectors;
import org.lflang.AttributeUtils;
import org.lflang.generator.ReactionInstance.Runtime;
import org.lflang.generator.c.CUtil;
import org.lflang.graph.PrecedenceGraph;
import org.lflang.lf.Variable;

/**
 * Analyze dependencies between reaction runtime instances.
 *
 * <p>For each ReactionInstance, there may be more than one runtime instance because the
 * ReactionInstance may be nested within one or more banks. In the worst case, of these runtime
 * instances may have distinct dependencies, and hence distinct levels in the graph. Moreover, some
 * of these instances may be involved in cycles while others are not.
 *
 * <p>Upon construction of this class, the runtime instances are created if necessary, stored in
 * each ReactionInstance, and assigned levels (maximum number of upstream reaction instances),
 * deadlines, and single dominating reactions.
 *
 * <p>After creation, the resulting graph will be empty unless there are causality cycles, in which
 * case, the resulting graph is a graph of runtime reaction instances that form cycles.
 *
 * @author Marten Lohstroh
 * @author Edward A. Lee
 * @ingroup Instances
 */
public class ReactionInstanceGraph extends PrecedenceGraph<ReactionInstance.Runtime> {

    /**
     * Create a new graph by traversing the maps in the named instances embedded in the hierarchy of
     * the program.
     */
    public ReactionInstanceGraph(ReactorInstance main) {
        this.main = main;
        rebuild();
    }

    ///////////////////////////////////////////////////////////
    //// Public fields
    /**
     * The main reactor instance that this graph is associated with.
     */
    public final ReactorInstance main;

    /**
     * Rebuild this graph by clearing and repeating the traversal that adds all the nodes and edges.
     * Note that after this executes, the graph is empty unless it has causality cycles, in which case
     * it contains only those causality cycles.
     */
    private void rebuild() {
        this.clear();
        addNodesAndEdges(main);
        addEdgesForTpoLevels(main);
        assignInferredDeadlines();
        // Assign a level to each reaction.
        // If there are cycles present in the graph, it will be detected here.
        // This will destroy the graph, leaving only nodes in cycles.
        assignLevels();
        // Do not throw an exception when nodeCount != 0 so that cycle visualization can proceed.
    }

    public void rebuildAndAssignDeadlines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer[] getNumReactionsPerLevel(ReactorInstance enclave) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBreadth(ReactorInstance enclave) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////////////////////////////////////////////////////
    //// Protected methods
    protected void addDownstreamReactions(PortInstance port, ReactionInstance reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addNodesAndEdges(ReactorInstance reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add edges that encode the precedence relations induced by the TPO levels. TPO is total port
     * order. See
     * https://github.com/icyphy/lf-pubs/blob/54af48a97cc95058dbfb3333b427efb70294f66c/federated/TOMACS/paper.tex#L1353
     */
    private void addEdgesForTpoLevels(ReactorInstance main) {
        var constrainedReactions = getConstrainedReactions(main);
        for (var i : constrainedReactions.keySet()) {
            var nextKey = constrainedReactions.higherKey(i);
            if (nextKey == null)
                continue;
            for (var r : constrainedReactions.get(i)) {
                for (var rr : constrainedReactions.get(nextKey)) {
                    addEdge(rr, r);
                }
            }
        }
    }

    /**
     * Get those reactions contained directly or transitively by the children of `main` whose
     * TPO levels are specified.
     *
     * @return A map from TPO levels to reactions that are constrained to have the TPO levels.
     */
    private NavigableMap<Integer, List<Runtime>> getConstrainedReactions(ReactorInstance main) {
        NavigableMap<Integer, List<Runtime>> constrainedReactions = new TreeMap<>();
        for (var child : main.children) {
            if (child.tpoLevel != null) {
                if (!constrainedReactions.containsKey(child.tpoLevel)) {
                    constrainedReactions.put(child.tpoLevel, new ArrayList<>());
                }
                getAllContainedReactions(constrainedReactions.get(child.tpoLevel), child);
            }
        }
        return constrainedReactions;
    }

    /**
     * Add all reactions contained directly or transitively by `r`.
     */
    private void getAllContainedReactions(List<Runtime> runtimeReactions, ReactorInstance r) {
        for (var reaction : r.reactions) {
            runtimeReactions.addAll(reaction.getRuntimeInstances());
        }
        for (var child : r.children) getAllContainedReactions(runtimeReactions, child);
    }

    ///////////////////////////////////////////////////////////
    //// Private fields
    /**
     * Map from an enclave to a list of number of reactions per level, where the level is the list
     * index.
     */
    private Map<ReactorInstance, List<Integer>> numReactionsPerEnclavePerLevel = new LinkedHashMap<>();

    ///////////////////////////////////////////////////////////
    //// Private methods
    /**
     * A port and an index of a reaction relative to the port.
     */
    public record MriPortPair(MixedRadixInt index, PortInstance port) {
    }

    /**
     * For each port in `reactor`, add that port to its downstream reactions, together with the
     * `MixedRadixInt` that is the index of the downstream reaction relative to the port and the
     * intervening ports.
     */
    private void registerPortInstances(ReactorInstance reactor) {
        var allPorts = new ArrayList<PortInstance>();
        allPorts.addAll(reactor.inputs);
        allPorts.addAll(reactor.outputs);
        for (var port : allPorts) {
            List<SendRange> eventualDestinations = port.eventualDestinations();
            for (SendRange sendRange : eventualDestinations) {
                for (RuntimeRange<PortInstance> dstRange : sendRange.destinations) {
                    int dstDepth = (dstRange.instance.isOutput()) ? 2 : 1;
                    MixedRadixInt dstRangePosition = dstRange.startMR();
                    int dstRangeCount = 0;
                    MixedRadixInt sendRangePosition = sendRange.startMR();
                    int sendRangeCount = 0;
                    while (dstRangeCount++ < dstRange.width) {
                        int dstIndex = dstRangePosition.get(dstDepth);
                        for (ReactionInstance dstReaction : dstRange.instance.dependentReactions) {
                            List<Runtime> dstRuntimes = dstReaction.getRuntimeInstances();
                            Runtime dstRuntime = dstRuntimes.get(dstIndex);
                            dstRuntime.sourcePorts.add(new MriPortPair(sendRangePosition.copy(), port));
                        }
                        dstRangePosition.increment();
                        sendRangePosition.increment();
                        sendRangeCount++;
                        if (sendRangeCount >= sendRange.width) {
                            // Reset to multicast.
                            sendRangeCount = 0;
                            sendRangePosition = sendRange.startMR();
                        }
                    }
                }
            }
        }
    }

    /**
     * Analyze the dependencies between reactions and assign each reaction instance a level. This
     * method removes nodes from this graph as it assigns levels. Any remaining nodes are part of
     * causality cycles.
     *
     * <p>This procedure is based on Kahn's algorithm for topological sorting. Rather than
     * establishing a total order, we establish a partial order. In this order, the level of each
     * reaction is the least upper bound of the levels of the reactions it depends on.
     */
    private void assignLevels() {
        List<ReactionInstance.Runtime> start = new ArrayList<>(rootNodes());
        // All root nodes start with level 0.
        for (Runtime origin : start) {
            origin.level = 0;
        }
        // No need to do any of this if there are no root nodes;
        // the graph must be cyclic.
        while (!start.isEmpty()) {
            Runtime origin = start.remove(0);
            Set<Runtime> toRemove = new LinkedHashSet<>();
            Set<Runtime> downstreamAdjacentNodes = getDownstreamAdjacentNodes(origin);
            // Visit effect nodes.
            for (Runtime effect : downstreamAdjacentNodes) {
                // Stage edge between origin and effect for removal.
                toRemove.add(effect);
                // Update level of downstream node.
                if (effect.level <= origin.level) {
                    effect.level = origin.level + 1;
                }
            }
            // Remove visited edges.
            for (Runtime effect : toRemove) {
                removeEdge(effect, origin);
                // If the effect node has no more incoming edges,
                // then move it in the start set.
                if (getUpstreamAdjacentNodes(effect).isEmpty()) {
                    start.add(effect);
                }
            }
            // Remove visited origin.
            removeNode(origin);
            assignPortLevel(origin);
            // Update the number of reactions per level for the enclave that contains the origin reaction.
            ReactionInstance reaction = origin.getReaction();
            ReactorInstance enclaveTop = reaction.getContainingEnclaveReactor();
            // Update numReactionsPerLevel info
            adjustNumReactionsPerLevel(origin.level, enclaveTop);
        }
    }

    /**
     * Update the level of the source ports of `current` to be at most that of `current`.
     */
    private void assignPortLevel(Runtime current) {
        for (var sp : current.sourcePorts) {
            sp.port().recordIndexForPortChannel(sp.index(), current.level);
        }
    }

    /**
     * This function assigns inferred deadlines to all the reactions in the graph. It is modeled after
     * `assignLevels` but it starts at the leaf nodes, but it does not destroy the graph.
     */
    private void assignInferredDeadlines() {
        List<Runtime> start = new ArrayList<>(leafNodes());
        Set<Runtime> visited = new HashSet<>();
        // All leaf nodes have deadline initialized to their declared deadline or MAX_VALUE
        while (!start.isEmpty()) {
            Runtime origin = start.remove(0);
            visited.add(origin);
            Set<Runtime> upstreamAdjacentNodes = getUpstreamAdjacentNodes(origin);
            // Visit upstream nodes.
            for (Runtime upstream : upstreamAdjacentNodes) {
                // If the upstream node has been visited, then we have a cycle, which will be
                // an error condition. Skip it.
                if (visited.contains(upstream))
                    continue;
                // Update deadline of upstream node if origins deadline is earlier.
                if (origin.deadline.isEarlierThan(upstream.deadline)) {
                    upstream.deadline = origin.deadline;
                }
                // Determine whether the upstream node is now a leaf node.
                var isLeaf = true;
                for (Runtime downstream : getDownstreamAdjacentNodes(upstream)) {
                    if (!visited.contains(downstream))
                        isLeaf = false;
                }
                if (isLeaf)
                    start.add(upstream);
            }
        }
    }

    /**
     * Adjust {@link #numReactionsPerEnclavePerLevel} at index <code>level</code> by adding one to the
     * previously recorded number. If there is no previously recorded number for this level, then
     * create one with index <code>level</code> and value 1.
     *
     * @param level The level.
     * @param enclave The enclave with which to increment the level count.
     */
    private void adjustNumReactionsPerLevel(int level, ReactorInstance enclave) {
        List<Integer> numReactionsPerLevel = numReactionsPerEnclavePerLevel.get(enclave);
        if (numReactionsPerLevel == null) {
            numReactionsPerLevel = new ArrayList<>();
            numReactionsPerEnclavePerLevel.put(enclave, numReactionsPerLevel);
        }
        while (numReactionsPerLevel.size() <= level) {
            numReactionsPerLevel.add(0);
        }
        // numReactionsPerLevel is now assured of having an entry at index level.
        // Add one to that entry.
        numReactionsPerLevel.set(level, numReactionsPerLevel.get(level) + 1);
    }

    @Override
    public String toDOT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
