package org.lflang.diagram.synthesis.util;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.inject.Inject;
import de.cau.cs.kieler.klighd.SynthesisOption;
import de.cau.cs.kieler.klighd.kgraph.KEdge;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.kgraph.KPort;
import de.cau.cs.kieler.klighd.krendering.KContainerRendering;
import de.cau.cs.kieler.klighd.krendering.KInvisibility;
import de.cau.cs.kieler.klighd.krendering.KPolyline;
import de.cau.cs.kieler.klighd.krendering.KRectangle;
import de.cau.cs.kieler.klighd.krendering.KRendering;
import de.cau.cs.kieler.klighd.krendering.KRenderingFactory;
import de.cau.cs.kieler.klighd.krendering.LineStyle;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import de.cau.cs.kieler.klighd.krendering.extensions.KContainerRenderingExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KEdgeExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KRenderingExtensions;
import de.cau.cs.kieler.klighd.syntheses.DiagramSyntheses;
import de.cau.cs.kieler.klighd.util.KlighdProperties;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.eclipse.elk.core.math.ElkMargin;
import org.eclipse.elk.core.math.Spacing;
import org.eclipse.elk.core.options.CoreOptions;
import org.eclipse.elk.graph.properties.Property;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.IteratorExtensions;
import org.eclipse.xtext.xbase.lib.Pair;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.diagram.synthesis.LinguaFrancaSynthesis;
import org.lflang.diagram.synthesis.styles.LinguaFrancaShapeExtensions;
import org.lflang.diagram.synthesis.styles.LinguaFrancaStyleExtensions;

/**
 * Utility class to handle dependency edges for collapsed reactors in Lingua Franca diagrams.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class InterfaceDependenciesVisualization extends AbstractSynthesisExtensions {

    // Related synthesis option
    public static final SynthesisOption SHOW_INTERFACE_DEPENDENCIES = SynthesisOption.createCheckOption("Port Dependencies in Collapsed Reactors", false).setCategory(LinguaFrancaSynthesis.APPEARANCE);

    // Properties for marking diagram elements
    public static final Property<Boolean> INTERFACE_DEPENDENCY = new Property<>("org.lflang.linguafranca.diagram.synthesis.dependency.interface", false);

    @Inject
    @Extension
    private KEdgeExtensions _kEdgeExtensions;

    @Inject
    @Extension
    private KRenderingExtensions _kRenderingExtensions;

    @Inject
    @Extension
    private KContainerRenderingExtensions _kContainerRenderingExtensions;

    @Inject
    @Extension
    private LinguaFrancaStyleExtensions _linguaFrancaStyleExtensions;

    @Inject
    @Extension
    private UtilityExtensions _utilityExtensions;

    public static void updateInterfaceDependencyVisibility(KNode node, boolean expanded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Spacing addInterfaceDependencies(KNode node, boolean expanded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find dependencies between ports.
     */
    private List<Pair<KPort, KPort>> getPortDependencies(KNode node) {
        Set<KPort> inputPorts = IterableExtensions.toSet(IterableExtensions.filter(node.getPorts(), it -> {
            return it.getProperty(LinguaFrancaSynthesis.REACTOR_INPUT);
        }));
        Set<KPort> outputPorts = IterableExtensions.toSet(IterableExtensions.filter(node.getPorts(), it -> {
            return it.getProperty(LinguaFrancaSynthesis.REACTOR_OUTPUT);
        }));
        // FIXME Replace with real logic
        Random rand = new Random();
        return IterableExtensions.toList(IterableExtensions.map(IterableExtensions.filter(Sets.cartesianProduct(inputPorts, outputPorts), it -> {
            return rand.nextBoolean();
        }), it -> {
            return new Pair<KPort, KPort>(it.get(0), it.get(1));
        }));
    }

    /**
     * Create an edges for interface dependencies and adjust visibility based on the expansion state
     * of the node.
     */
    private KEdge createDependencyEdge(final Pair<KPort, KPort> connection, final boolean expanded) {
        KEdge depEdge = _kEdgeExtensions.createEdge();
        depEdge.setSource(connection.getKey().getNode());
        depEdge.setSourcePort(connection.getKey());
        depEdge.setTarget(connection.getValue().getNode());
        depEdge.setTargetPort(connection.getValue());
        depEdge.setProperty(InterfaceDependenciesVisualization.INTERFACE_DEPENDENCY, true);
        // no routing!
        depEdge.setProperty(CoreOptions.NO_LAYOUT, true);
        DiagramSyntheses.suppressSelectability(depEdge);
        KPolyline polyline = _kEdgeExtensions.addPolyline(depEdge);
        _kRenderingExtensions.setLineStyle(polyline, LineStyle.DOT);
        _linguaFrancaStyleExtensions.noSelectionStyle(polyline);
        // make sure there is a style to toggle!
        _kRenderingExtensions.setInvisible(polyline, expanded);
        return depEdge;
    }
}
