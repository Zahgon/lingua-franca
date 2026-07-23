package org.lflang.diagram.synthesis.styles;

import static de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceX.*;
import static de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceY.*;
import com.google.inject.Inject;
import de.cau.cs.kieler.klighd.SynthesisOption;
import de.cau.cs.kieler.klighd.internal.util.KlighdInternalProperties;
import de.cau.cs.kieler.klighd.kgraph.KEdge;
import de.cau.cs.kieler.klighd.kgraph.KLabel;
import de.cau.cs.kieler.klighd.kgraph.KPort;
import de.cau.cs.kieler.klighd.krendering.Colors;
import de.cau.cs.kieler.klighd.krendering.KContainerRendering;
import de.cau.cs.kieler.klighd.krendering.KDecoratorPlacementData;
import de.cau.cs.kieler.klighd.krendering.KEllipse;
import de.cau.cs.kieler.klighd.krendering.KPolygon;
import de.cau.cs.kieler.klighd.krendering.KPolyline;
import de.cau.cs.kieler.klighd.krendering.KRectangle;
import de.cau.cs.kieler.klighd.krendering.KRendering;
import de.cau.cs.kieler.klighd.krendering.KRenderingFactory;
import de.cau.cs.kieler.klighd.krendering.KRoundedRectangle;
import de.cau.cs.kieler.klighd.krendering.KSpline;
import de.cau.cs.kieler.klighd.krendering.KText;
import de.cau.cs.kieler.klighd.krendering.Underline;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import de.cau.cs.kieler.klighd.krendering.extensions.KContainerRenderingExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KPolylineExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KRenderingExtensions;
import de.cau.cs.kieler.klighd.labels.decoration.IDecoratorRenderingProvider;
import de.cau.cs.kieler.klighd.labels.decoration.LabelDecorationConfigurator;
import java.util.List;
import org.eclipse.elk.core.math.ElkPadding;
import org.eclipse.elk.graph.properties.Property;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.xtext.xbase.lib.Extension;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.diagram.synthesis.LinguaFrancaSynthesis;

/**
 * Extension class that provides styles and coloring for the Lingua Franca diagram synthesis.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class LinguaFrancaStyleExtensions extends AbstractSynthesisExtensions {

    /**
     * INTERNAL property to communicate a node's background color.
     */
    public static final Property<Colors> LABEL_PARENT_BACKGROUND = new Property<>("org.lflang.linguafranca.diagram.synthesis.styles.label.parent.background", Colors.WHITE);

    @Inject
    @Extension
    private KRenderingExtensions _kRenderingExtensions;

    @Inject
    @Extension
    private KContainerRenderingExtensions _kContainerRenderingExtensions;

    @Inject
    @Extension
    private KPolylineExtensions _kPolylineExtensions;

    @Extension
    private KRenderingFactory _kRenderingFactory = KRenderingFactory.eINSTANCE;

    public static final String SELECTION_HIGHLIGHTING_COLOR_LABEL = "Selection Coloring";

    public static final SynthesisOption SELECTION_HIGHLIGHTING_COLOR = SynthesisOption.createCheckOption(SELECTION_HIGHLIGHTING_COLOR_LABEL, false).setCategory(LinguaFrancaSynthesis.APPEARANCE);

    public KRendering noSelectionStyle(KRendering r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KRendering underlineSelectionStyle(KRendering r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KRendering boldLineSelectionStyle(KRendering r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KText boldTextSelectionStyle(KText t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void errorStyle(KRendering r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commentStyle(KRendering r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void maxWaitCommentStyle(KRendering r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int CLOUD_WIDTH = 20;

    public KContainerRendering addCloudIcon(final KContainerRendering parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KRendering addCloudUploadIcon(KContainerRendering parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LabelDecorationConfigurator // ONLY for use in applyOnEdgeStyle
    _onEdgeLabelConfigurator;

    public void applyOnEdgeStyle(KLabel label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LabelDecorationConfigurator // ONLY for use in applyOnEdgeDelayStyle
    _onEdgeDelayLabelConfigurator;

    public void applyOnEdgeDelayStyle(KLabel label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LabelDecorationConfigurator // ONLY for use in applyOnEdgePysicalDelayStyle
    _onEdgePysicalDelayLabelConfigurator;

    public void applyOnEdgePysicalDelayStyle(KLabel label, Colors parentBackgroundColor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LabelDecorationConfigurator // ONLY for use in applyOnEdgePysicalStyle
    _onEdgePysicalLabelConfigurator;

    public void applyOnEdgePysicalStyle(KLabel label, Colors parentBackgroundColor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LabelDecorationConfigurator // ONLY for use in applyOnEdgeLabelStyle
    _onEdgeLabelStyleConfigurator;

    public void applyOnEdgeLabelStyle(KLabel label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LabelDecorationConfigurator // ONLY for use in applyOnEdgeAbsentAfterStyle
    _onEdgeAbsentAfterStyleConfigurator;

    public void applyOnEdgeAbsentAfterStyle(KLabel label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KRendering addFixedTailArrowDecorator(KPolyline pl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addArrayDecorator(KEdge edge, Integer size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
