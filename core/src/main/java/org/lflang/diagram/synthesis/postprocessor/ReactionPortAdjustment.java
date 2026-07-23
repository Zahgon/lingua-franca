package org.lflang.diagram.synthesis.postprocessor;

import de.cau.cs.kieler.klighd.IStyleModifier;
import de.cau.cs.kieler.klighd.IViewer;
import de.cau.cs.kieler.klighd.internal.ILayoutRecorder;
import de.cau.cs.kieler.klighd.kgraph.KEdge;
import de.cau.cs.kieler.klighd.kgraph.KGraphElement;
import de.cau.cs.kieler.klighd.kgraph.KGraphFactory;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.kgraph.KPoint;
import de.cau.cs.kieler.klighd.kgraph.KPort;
import de.cau.cs.kieler.klighd.krendering.KRendering;
import de.cau.cs.kieler.klighd.krendering.KRenderingFactory;
import java.util.stream.Collectors;
import org.eclipse.elk.core.options.CoreOptions;
import org.eclipse.elk.core.options.PortSide;
import org.eclipse.elk.graph.properties.Property;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.Pair;
import org.lflang.diagram.synthesis.styles.LinguaFrancaShapeExtensions;

/**
 * Adjusts the port position of reactions node AFTER layout, to allow free port order but also adapt
 * (snuggle) to pointy shape of reaction node.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
public class ReactionPortAdjustment implements IStyleModifier {

    public static final String ID = "org.lflang.diagram.synthesis.postprocessor.ReactionPortAdjustment";

    /**
     * INTERNAL property to mark node as processed.
     */
    public static final Property<Boolean> PROCESSED = new Property<>("org.lflang.diagram.synthesis.postprocessor.reaction.ports.processed", false);

    @Extension
    private KGraphFactory _kGraphFactory = KGraphFactory.eINSTANCE;

    private static KRenderingFactory _kRenderingFactory = KRenderingFactory.eINSTANCE;

    public static void apply(KNode node, KRendering rendering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean modify(IStyleModifier.StyleModificationContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void adjustPositions(Iterable<Pair<Integer, KPort>> indexedPorts, int count, boolean input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KPoint adjustedKPoint(KPoint point, float xOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
