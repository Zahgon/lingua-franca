package org.lflang.diagram.synthesis.util;

import com.google.common.collect.HashMultimap;
import com.google.inject.Inject;
import de.cau.cs.kieler.klighd.kgraph.KEdge;
import de.cau.cs.kieler.klighd.kgraph.KGraphElement;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.kgraph.KPort;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import org.eclipse.elk.graph.properties.Property;
import org.eclipse.xtext.xbase.lib.Extension;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.generator.NamedInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.lf.Connection;

/**
 * Dependency cycle detection for Lingua Franca diagrams.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class CycleVisualization extends AbstractSynthesisExtensions {

    // Properties for marking diagram elements
    public static final Property<Boolean> DEPENDENCY_CYCLE = new Property<>("org.lflang.diagram.synthesis.dependency.cycle", false);

    @Inject
    @Extension
    private UtilityExtensions _utilityExtensions;

    public boolean detectAndHighlightCycles(ReactorInstance rootReactorInstance, Map<ReactorInstance, KNode> allReactorNodes, Consumer<KGraphElement> highlighter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether an edge connects two elements that are part of the cycle. Assumes that the
     * source node is always part of the cycle!
     */
    private boolean connectsCycleElements(KEdge edge, Set<NamedInstance<?>> cycle) {
        return (// if source is not a reactor, there is nothing to check
        !_utilityExtensions.sourceIsReactor(edge.getSource()) || // otherwise, the source port must be on the cycle
        cycle.contains(NamedInstanceUtil.getLinkedInstance(edge.getSourcePort()))) && (// leads to reactor port in cycle
        _utilityExtensions.sourceIsReactor(edge.getTarget()) && cycle.contains(NamedInstanceUtil.getLinkedInstance(edge.getTargetPort())) || // leads to reaction in cycle
        !_utilityExtensions.sourceIsReactor(edge.getTarget()) && cycle.contains(NamedInstanceUtil.getLinkedInstance(edge.getTarget()))) && (// Special case only for connections
        !(_utilityExtensions.sourceElement(edge) instanceof Connection) || (// If the edge represents a connections between two ports in the cycle (checked before),
        // then it is only included in the actual cycle, if it is neither delayed nor physical.
        ((Connection) _utilityExtensions.sourceElement(edge)).getDelay() == null && !((Connection) _utilityExtensions.sourceElement(edge)).isPhysical()));
    }
}
