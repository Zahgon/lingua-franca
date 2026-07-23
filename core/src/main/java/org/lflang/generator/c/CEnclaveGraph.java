package org.lflang.generator.c;

import static org.lflang.AttributeUtils.isEnclave;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import org.lflang.TimeValue;
import org.lflang.generator.ReactorInstance;
import org.lflang.graph.ConnectionGraph;
import org.lflang.lf.Instantiation;

/**
 * This class contains the enclave connection graph. This graph is needed to code-generate the
 * topology information in the generated sources. To simplify things we use the AST transformation
 * object. It stores information about the topology as it is doing the AST transformation.
 *
 * @ingroup Generator
 */
public class CEnclaveGraph {

    /**
     * The graph. Public to expose its API to the code generator also.
     */
    public ConnectionGraph<CEnclaveInstance, EnclaveConnection> graph = new ConnectionGraph<>();

    /**
     * The AST transformation. It will store topology information.
     */
    private final CEnclavedReactorTransformation ast;

    private Stack<CEnclaveInstance> zeroDelayCycle = new Stack<>();

    public CEnclaveGraph(CEnclavedReactorTransformation ast) {
        this.ast = ast;
    }

    /**
     * @brief A record to store the information about an enclave connection.
     * @param delay The delay of the connection.
     * @param hasAfterDelay Whether the connection has an after delay.
     * @param isPhysical Whether the connection is physical.
     */
    public record EnclaveConnection(TimeValue delay, boolean hasAfterDelay, boolean isPhysical) {
    }

    public void build(ReactorInstance main, Set<CEnclaveInstance> enclaves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasZeroDelayCycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Perform the DFS
     *
     * @param current The node to search from.
     * @param visited The set of already visited nodes.
     * @param path The path till the current node.
     * @return If a cylce was found.
     */
    private boolean _hasZeroDelayCycle(CEnclaveInstance current, Set<CEnclaveInstance> visited, Stack<CEnclaveInstance> path) {
        visited.add(current);
        path.push(current);
        var downstreams = graph.getDownstreamOf(current);
        for (CEnclaveInstance downstream : downstreams.keySet()) {
            if (downstreams.get(downstream).stream().anyMatch(c -> !c.hasAfterDelay())) {
                if (!visited.contains(downstream)) {
                    if (_hasZeroDelayCycle(downstream, visited, path)) {
                        return true;
                    }
                } else if (path.contains(downstream)) {
                    zeroDelayCycle = path;
                    return true;
                }
            }
        }
        path.pop();
        visited.remove(current);
        return false;
    }

    public String buildCycleString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
