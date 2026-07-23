package org.lflang.diagram.synthesis.postprocessor;

import com.google.inject.Binder;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Scopes;
import com.google.inject.TypeLiteral;
import de.cau.cs.kieler.klighd.IStyleModifier;
import de.cau.cs.kieler.klighd.IViewer;
import de.cau.cs.kieler.klighd.internal.ILayoutRecorder;
import de.cau.cs.kieler.klighd.kgraph.KGraphElement;
import de.cau.cs.kieler.klighd.kgraph.KGraphFactory;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.krendering.KRendering;
import de.cau.cs.kieler.klighd.krendering.KRenderingFactory;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import de.cau.cs.kieler.klighd.syntheses.AbstractDiagramSynthesis;
import java.util.List;
import org.eclipse.elk.core.options.CoreOptions;
import org.eclipse.elk.graph.properties.Property;
import org.eclipse.xtext.xbase.lib.Extension;
import org.lflang.diagram.synthesis.LinguaFrancaSynthesis;
import org.lflang.diagram.synthesis.styles.LinguaFrancaShapeExtensions;

/**
 * Adjusts the port figures of reactors when fixed side are off to keep the input output indication
 * correct.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
public class ReactorPortAdjustment implements IStyleModifier {

    public static final String ID = "org.lflang.diagram.synthesis.postprocessor.ReactorPortAdjustment";

    /**
     * INTERNAL property to mark node as flipped.
     */
    public static final Property<Boolean> FLIPPED = new Property<>("org.lflang.diagram.synthesis.postprocessor.reactor.ports.flipped", false);

    @Inject
    @Extension
    private LinguaFrancaShapeExtensions _linguaFrancaShapeExtensions;

    @Extension
    private KGraphFactory _kGraphFactory = KGraphFactory.eINSTANCE;

    private static KRenderingFactory _kRenderingFactory = KRenderingFactory.eINSTANCE;

    public static void apply(KNode node, List<KRendering> renderings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReactorPortAdjustment() {
        // Inject extension
        if (_linguaFrancaShapeExtensions == null) {
            var injector = Guice.createInjector(new com.google.inject.Module() {

                // This Module is created to satisfy ViewSynthesisShared scope of used
                // synthesis-extensions
                public void configure(Binder binder) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
            _linguaFrancaShapeExtensions = injector.getInstance(LinguaFrancaShapeExtensions.class);
        }
    }

    @Override
    public boolean modify(IStyleModifier.StyleModificationContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
