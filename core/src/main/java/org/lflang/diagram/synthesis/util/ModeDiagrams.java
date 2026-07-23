package org.lflang.diagram.synthesis.util;

import com.google.common.collect.LinkedHashMultimap;
import com.google.inject.Inject;
import de.cau.cs.kieler.klighd.SynthesisOption;
import de.cau.cs.kieler.klighd.kgraph.KEdge;
import de.cau.cs.kieler.klighd.kgraph.KIdentifier;
import de.cau.cs.kieler.klighd.kgraph.KLabel;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.kgraph.KPort;
import de.cau.cs.kieler.klighd.krendering.Colors;
import de.cau.cs.kieler.klighd.krendering.HorizontalAlignment;
import de.cau.cs.kieler.klighd.krendering.KContainerRendering;
import de.cau.cs.kieler.klighd.krendering.KDecoratorPlacementData;
import de.cau.cs.kieler.klighd.krendering.KEllipse;
import de.cau.cs.kieler.klighd.krendering.KPolyline;
import de.cau.cs.kieler.klighd.krendering.KRectangle;
import de.cau.cs.kieler.klighd.krendering.KRendering;
import de.cau.cs.kieler.klighd.krendering.KRenderingFactory;
import de.cau.cs.kieler.klighd.krendering.KText;
import de.cau.cs.kieler.klighd.krendering.LineStyle;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import de.cau.cs.kieler.klighd.krendering.extensions.KContainerRenderingExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KEdgeExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KLabelExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KNodeExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KPolylineExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KPortExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KRenderingExtensions;
import de.cau.cs.kieler.klighd.labels.decoration.ITextRenderingProvider;
import de.cau.cs.kieler.klighd.labels.decoration.LabelDecorationConfigurator;
import de.cau.cs.kieler.klighd.labels.decoration.LinesDecorator;
import de.cau.cs.kieler.klighd.labels.decoration.RectangleDecorator;
import de.cau.cs.kieler.klighd.syntheses.DiagramSyntheses;
import de.cau.cs.kieler.klighd.util.KlighdProperties;
import java.awt.Color;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;
import org.eclipse.elk.alg.layered.options.CenterEdgeLabelPlacementStrategy;
import org.eclipse.elk.alg.layered.options.EdgeStraighteningStrategy;
import org.eclipse.elk.alg.layered.options.FixedAlignment;
import org.eclipse.elk.alg.layered.options.LayerConstraint;
import org.eclipse.elk.alg.layered.options.LayeredOptions;
import org.eclipse.elk.alg.layered.options.NodePlacementStrategy;
import org.eclipse.elk.core.math.ElkPadding;
import org.eclipse.elk.core.options.CoreOptions;
import org.eclipse.elk.core.options.Direction;
import org.eclipse.elk.core.options.EdgeRouting;
import org.eclipse.elk.core.options.PortConstraints;
import org.eclipse.elk.core.options.PortLabelPlacement;
import org.eclipse.elk.core.options.PortSide;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.Pair;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.diagram.synthesis.LinguaFrancaSynthesis;
import org.lflang.diagram.synthesis.action.MemorizingExpandCollapseAction;
import org.lflang.diagram.synthesis.styles.LinguaFrancaShapeExtensions;
import org.lflang.diagram.synthesis.styles.LinguaFrancaStyleExtensions;
import org.lflang.generator.ModeInstance;
import org.lflang.generator.ModeInstance.Transition;
import org.lflang.generator.NamedInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.lf.Action;
import org.lflang.lf.Mode;
import org.lflang.lf.ModeTransition;
import org.lflang.lf.Reactor;
import org.lflang.lf.Timer;

/**
 * Transformations to support modes in the Lingua Franca diagram synthesis.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class ModeDiagrams extends AbstractSynthesisExtensions {

    // Related synthesis option
    public static final SynthesisOption MODES_CATEGORY = SynthesisOption.createCategory("Modes", false).setCategory(LinguaFrancaSynthesis.APPEARANCE);

    public static final SynthesisOption SHOW_TRANSITION_LABELS = SynthesisOption.createCheckOption("Transition Labels", true).setCategory(MODES_CATEGORY);

    public static final SynthesisOption INITIALLY_COLLAPSE_MODES = SynthesisOption.createCheckOption("Initially Collapse Modes", true).setCategory(MODES_CATEGORY);

    private static final Colors MODE_FG = Colors.SLATE_GRAY;

    private static final Colors MODE_BG = Colors.SLATE_GRAY_3;

    private static final int MODE_BG_ALPHA = 50;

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
    private KPolylineExtensions _kPolylineExtensions;

    @Inject
    @Extension
    private KRenderingExtensions _kRenderingExtensions;

    @Inject
    @Extension
    private KContainerRenderingExtensions _kContainerRenderingExtensions;

    @Inject
    @Extension
    private LinguaFrancaShapeExtensions _linguaFrancaShapeExtensions;

    @Inject
    @Extension
    private LinguaFrancaStyleExtensions _linguaFrancaStyleExtensions;

    @Inject
    @Extension
    private UtilityExtensions _utilityExtensions;

    @Inject
    @Extension
    private LayoutPostProcessing _layoutPostProcessing;

    @Extension
    private KRenderingFactory _kRenderingFactory = KRenderingFactory.eINSTANCE;

    public void handleModes(List<KNode> nodes, ReactorInstance reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasContent(ModeInstance mode) {
        return !mode.reactions.isEmpty() || !mode.instantiations.isEmpty();
    }

    private KContainerRendering addModeFigure(KNode node, ModeInstance mode, boolean expanded) {
        int padding = getBooleanValue(LinguaFrancaSynthesis.SHOW_HYPERLINKS) ? 8 : 6;
        var figure = _kRenderingExtensions.addRoundedRectangle(node, 13, 13, 1);
        _kContainerRenderingExtensions.setGridPlacement(figure, 1);
        _kRenderingExtensions.setLineWidth(figure, mode.isInitial() ? 3f : 1.5f);
        _kRenderingExtensions.setForeground(figure, MODE_FG);
        _kRenderingExtensions.setBackground(figure, MODE_BG);
        var background = _kRenderingExtensions.getBackground(figure);
        background.setAlpha(MODE_BG_ALPHA);
        _linguaFrancaStyleExtensions.boldLineSelectionStyle(figure);
        // Invisible container
        KRectangle container = _kContainerRenderingExtensions.addRectangle(figure);
        _kRenderingExtensions.setInvisible(container, true);
        int bottomPadding = this.hasContent(mode) && expanded ? 4 : padding;
        var from = _kRenderingExtensions.from(_kRenderingExtensions.setGridPlacementData(container), _kRenderingExtensions.LEFT, padding, 0, _kRenderingExtensions.TOP, padding, 0);
        _kRenderingExtensions.to(from, _kRenderingExtensions.RIGHT, padding, 0, _kRenderingExtensions.BOTTOM, bottomPadding, 0);
        // Centered child container
        KRectangle childContainer = _kContainerRenderingExtensions.addRectangle(container);
        this._kRenderingExtensions.setInvisible(childContainer, true);
        this._kRenderingExtensions.setPointPlacementData(childContainer, _kRenderingExtensions.LEFT, 0, 0.5f, _kRenderingExtensions.TOP, 0, 0.5f, _kRenderingExtensions.H_CENTRAL, _kRenderingExtensions.V_CENTRAL, 0, 0, 0, 0);
        this._kContainerRenderingExtensions.setGridPlacement(childContainer, 1);
        KText text = _kContainerRenderingExtensions.addText(childContainer, mode.getName());
        DiagramSyntheses.suppressSelectability(text);
        _linguaFrancaStyleExtensions.underlineSelectionStyle(text);
        return figure;
    }

    private KContainerRendering addModeContainerFigure(KNode node) {
        var rect = _kRenderingExtensions.addRectangle(node);
        _kRenderingExtensions.setLineWidth(rect, 1);
        _kRenderingExtensions.setLineStyle(rect, LineStyle.DOT);
        _kRenderingExtensions.setForeground(rect, MODE_FG);
        _linguaFrancaStyleExtensions.boldLineSelectionStyle(rect);
        return rect;
    }

    private void addTransitionFigure(KEdge edge, Transition transition) {
        var spline = _kEdgeExtensions.addSpline(edge);
        _kRenderingExtensions.setLineWidth(spline, 1.5f);
        _kRenderingExtensions.setForeground(spline, MODE_FG);
        _linguaFrancaStyleExtensions.boldLineSelectionStyle(spline);
        if (transition.type == ModeTransition.HISTORY) {
            addHistoryDecorator(spline);
        } else {
            KRendering arrowDecorator = _kPolylineExtensions.addHeadArrowDecorator(spline);
            this._kRenderingExtensions.setForeground(arrowDecorator, MODE_FG);
            this._kRenderingExtensions.setBackground(arrowDecorator, MODE_FG);
        }
        if (getBooleanValue(SHOW_TRANSITION_LABELS)) {
            associateWith(spline, transition.getDefinition());
            KLabel centerEdgeLabel = _kLabelExtensions.addCenterEdgeLabel(edge, this.toTransitionLabel(transition));
            associateWith(centerEdgeLabel, transition.getDefinition());
            applyTransitionOnEdgeStyle(centerEdgeLabel);
        }
    }

    private String toTransitionLabel(Transition transition) {
        var text = new StringBuilder();
        text.append(transition.reaction.triggers.stream().map(t -> t.getDefinition().getName()).collect(Collectors.joining(", ")));
        return text.toString();
    }

    private static LabelDecorationConfigurator // ONLY for use in applyTransitionOnEdgeStyle
    _onEdgeTransitionLabelConfigurator;

    private void applyTransitionOnEdgeStyle(KLabel label) {
        if (_onEdgeTransitionLabelConfigurator == null) {
            var foreground = new Color(MODE_FG.getRed(), MODE_FG.getGreen(), MODE_FG.getBlue());
            var background = new Color(Colors.GRAY_95.getRed(), Colors.GRAY_95.getGreen(), Colors.GRAY_95.getBlue());
            _onEdgeTransitionLabelConfigurator = LabelDecorationConfigurator.create().withInlineLabels(true).withLabelTextRenderingProvider(new ITextRenderingProvider() {

                @Override
                public KRendering createTextRendering(KContainerRendering container, KLabel llabel) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            }).addDecoratorRenderingProvider(RectangleDecorator.create().withBackground(background)).addDecoratorRenderingProvider(LinesDecorator.create().withColor(foreground));
        }
        _onEdgeTransitionLabelConfigurator.applyTo(label);
    }

    private void addHistoryDecorator(KPolyline line) {
        var decorator = _kPolylineExtensions.addHeadArrowDecorator(line);
        ((KDecoratorPlacementData) decorator.getPlacementData()).setAbsolute((-15.0f));
        var ellipse = _kContainerRenderingExtensions.addEllipse(line);
        _kRenderingExtensions.<KEllipse>setDecoratorPlacementData(ellipse, 16, 16, (-6), 1, false);
        _kRenderingExtensions.setLineWidth(ellipse, 0.8f);
        _kRenderingExtensions.setForeground(ellipse, MODE_FG);
        _kRenderingExtensions.setBackground(ellipse, Colors.WHITE);
        var innerLine = _kContainerRenderingExtensions.addPolyline(ellipse);
        _kRenderingExtensions.setLineWidth(innerLine, 2);
        var points = innerLine.getPoints();
        points.add(_kRenderingExtensions.createKPosition(_kRenderingExtensions.LEFT, 5, 0, _kRenderingExtensions.TOP, 4, 0));
        points.add(_kRenderingExtensions.createKPosition(_kRenderingExtensions.LEFT, 5, 0, _kRenderingExtensions.BOTTOM, 4, 0));
        points.add(_kRenderingExtensions.createKPosition(_kRenderingExtensions.LEFT, 5, 0, _kRenderingExtensions.TOP, 0, 0.5f));
        points.add(_kRenderingExtensions.createKPosition(_kRenderingExtensions.RIGHT, 5, 0, _kRenderingExtensions.TOP, 0, 0.5f));
        points.add(_kRenderingExtensions.createKPosition(_kRenderingExtensions.RIGHT, 5, 0, _kRenderingExtensions.BOTTOM, 4, 0));
        points.add(_kRenderingExtensions.createKPosition(_kRenderingExtensions.RIGHT, 5, 0, _kRenderingExtensions.TOP, 4, 0));
        _kRenderingExtensions.setForeground(innerLine, MODE_FG);
    }
}
