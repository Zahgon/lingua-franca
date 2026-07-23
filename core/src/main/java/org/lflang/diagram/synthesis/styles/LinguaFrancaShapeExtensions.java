package org.lflang.diagram.synthesis.styles;

import static de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceX.LEFT;
import static de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceX.RIGHT;
import static de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceY.BOTTOM;
import static de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceY.TOP;
import com.google.inject.Inject;
import de.cau.cs.kieler.klighd.KlighdConstants;
import de.cau.cs.kieler.klighd.kgraph.KEdge;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.kgraph.KPort;
import de.cau.cs.kieler.klighd.krendering.Arc;
import de.cau.cs.kieler.klighd.krendering.Colors;
import de.cau.cs.kieler.klighd.krendering.HorizontalAlignment;
import de.cau.cs.kieler.klighd.krendering.KArc;
import de.cau.cs.kieler.klighd.krendering.KAreaPlacementData;
import de.cau.cs.kieler.klighd.krendering.KContainerRendering;
import de.cau.cs.kieler.klighd.krendering.KEllipse;
import de.cau.cs.kieler.klighd.krendering.KGridPlacement;
import de.cau.cs.kieler.klighd.krendering.KPolygon;
import de.cau.cs.kieler.klighd.krendering.KPolyline;
import de.cau.cs.kieler.klighd.krendering.KPosition;
import de.cau.cs.kieler.klighd.krendering.KRectangle;
import de.cau.cs.kieler.klighd.krendering.KRendering;
import de.cau.cs.kieler.klighd.krendering.KRenderingFactory;
import de.cau.cs.kieler.klighd.krendering.KRoundedRectangle;
import de.cau.cs.kieler.klighd.krendering.KText;
import de.cau.cs.kieler.klighd.krendering.LineStyle;
import de.cau.cs.kieler.klighd.krendering.VerticalAlignment;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import de.cau.cs.kieler.klighd.krendering.extensions.KColorExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KContainerRenderingExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KEdgeExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KLabelExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KNodeExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KPolylineExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KPortExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KRenderingExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceX;
import de.cau.cs.kieler.klighd.krendering.extensions.PositionReferenceY;
import de.cau.cs.kieler.klighd.syntheses.DiagramSyntheses;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.elk.core.options.CoreOptions;
import org.eclipse.elk.core.options.PortSide;
import org.eclipse.elk.graph.properties.Property;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.Functions.Function1;
import org.eclipse.xtext.xbase.lib.Pair;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.lflang.AttributeUtils;
import org.lflang.ast.ASTUtils;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.diagram.synthesis.LinguaFrancaSynthesis;
import org.lflang.diagram.synthesis.util.UtilityExtensions;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.TimerInstance;
import org.lflang.lf.Parameter;
import org.lflang.lf.StateVar;

/**
 * Extension class that provides shapes and figures for the Lingua Franca diagram synthesis.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class LinguaFrancaShapeExtensions extends AbstractSynthesisExtensions {

    public static final Colors ENCLAVE_BORDER_COLOR = Colors.CORAL_3;

    // Formerly Colors.BROWN
    public static final Colors DEADLINE_COLOR = Colors.WHITE;

    public static final Colors CODE_COLOR = Colors.BLACK;

    // arrow point length
    public static final float REACTION_POINTINESS = 6;

    // Property for marking the KContainterRendering in Reactor figures that is supposed to hold the
    // content
    public static final Property<Boolean> REACTOR_CONTENT_CONTAINER = new Property<>("org.lflang.diagram.synthesis.shapes.reactor.content", false);

    @Inject
    @Extension
    private KNodeExtensions _kNodeExtensions;

    @Inject
    @Extension
    private KEdgeExtensions _kEdgeExtensions;

    @Inject
    @Extension
    private KPortExtensions _kPortExtensions;

    @Inject
    @Extension
    private KLabelExtensions _kLabelExtensions;

    @Inject
    @Extension
    private KRenderingExtensions _kRenderingExtensions;

    @Inject
    @Extension
    private KContainerRenderingExtensions _kContainerRenderingExtensions;

    @Inject
    @Extension
    private KPolylineExtensions _kPolylineExtensions;

    @Inject
    @Extension
    private KColorExtensions _kColorExtensions;

    @Inject
    @Extension
    private LinguaFrancaStyleExtensions _linguaFrancaStyleExtensions;

    @Inject
    @Extension
    private UtilityExtensions _utilityExtensions;

    @Extension
    private KRenderingFactory _kRenderingFactory = KRenderingFactory.eINSTANCE;

    public static final float BANK_FIGURE_X_OFFSET_SUM = 6.0f;

    public static final float BANK_FIGURE_Y_OFFSET_SUM = 9.0f;

    public KRoundedRectangle addMainReactorFigure(KNode node, ReactorInstance reactorInstance, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReactorFigureComponents addReactorFigure(KNode node, ReactorInstance reactorInstance, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KPolygon addReactionFigure(KNode node, ReactionInstance reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KRectangle addStopwatchFigure(KContainerRendering parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KEllipse addTimerFigure(KNode node, TimerInstance timer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<KPort, KPort> addWatchdogFigureAndPorts(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KEllipse addStartupFigure(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KPolygon addShutdownFigure(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KEllipse addResetFigure(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KPolygon addTrianglePort(KPort port, boolean multiport, boolean reverse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KPolygon addTrianglePort(KPort port, boolean multiport, boolean reverse, PortSide side) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KText addTextButton(KContainerRendering container, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<KPort, KPort> addActionFigureAndPorts(KNode node, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KRectangle addErrorMessage(KNode node, String title, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KRoundedRectangle addCommentFigure(KNode node, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private KRendering setGridPlacementDataFromPointToPoint(KRendering rendering, PositionReferenceX fPx, float fAbsoluteLR, float fRelativeLR, PositionReferenceY fPy, float fAbsoluteTB, float fRelativeTB, PositionReferenceX tPx, float tAbsoluteLR, float tRelativeLR, PositionReferenceY tPy, float tAbsoluteTB, float tRelativeTB) {
        KAreaPlacementData fromPoint = _kRenderingExtensions.from(_kRenderingExtensions.setGridPlacementData(rendering), fPx, fAbsoluteLR, fRelativeLR, fPy, fAbsoluteTB, fRelativeTB);
        return _kRenderingExtensions.to(fromPoint, tPx, tAbsoluteLR, tRelativeLR, tPy, tAbsoluteTB, tRelativeTB);
    }

    public KPolyline addCommentPolyline(KEdge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KContainerRendering addParameterEntry(KContainerRendering parent, Parameter associate, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KContainerRendering addStateEntry(KContainerRendering parent, StateVar associate, String text, boolean reset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
