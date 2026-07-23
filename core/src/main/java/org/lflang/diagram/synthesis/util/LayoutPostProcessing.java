package org.lflang.diagram.synthesis.util;

import de.cau.cs.kieler.klighd.SynthesisOption;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import de.cau.cs.kieler.klighd.syntheses.DiagramSyntheses;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.eclipse.elk.alg.layered.components.ComponentOrderingStrategy;
import org.eclipse.elk.alg.layered.options.CrossingMinimizationStrategy;
import org.eclipse.elk.alg.layered.options.CycleBreakingStrategy;
import org.eclipse.elk.alg.layered.options.GreedySwitchType;
import org.eclipse.elk.alg.layered.options.LayeredOptions;
import org.eclipse.elk.alg.layered.options.OrderingStrategy;
import org.eclipse.elk.core.options.CoreOptions;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.diagram.synthesis.LinguaFrancaSynthesis;
import org.lflang.generator.TriggerInstance.BuiltinTriggerVariable;

/**
 * Set layout configuration options for the Lingua Franca diagram synthesis.
 *
 * @author Sören Domrös
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class LayoutPostProcessing extends AbstractSynthesisExtensions {

    /**
     * Synthesis option to control the order of nodes and edges by model order.
     */
    public static final String MODEL_ORDER_OPTION = "Model Order";

    /**
     * Uses semi-automatic layout.
     */
    public static final String LEGACY = "Legacy";

    /**
     * Only reactions are strictly ordered by their model order.
     */
    public static final String STRICT_REACTION_ONLY = "Reactions Only";

    /**
     * Reactions and reactor are strictly ordered by their model order.
     */
    public static final String STRICT = "Reactions and Reactors";

    /**
     * Reactions and reactors are ordered by their model order if no additional crossing are created.
     */
    public static final String TIE_BREAKER = "Optimize Crossings";

    /**
     * No crossing minimization is done at all. This requires that actions and timers are sorted based
     * on their model order.
     */
    public static final String FULL_CONTROL = "Full Control";

    public static final SynthesisOption MODEL_ORDER = SynthesisOption.createChoiceOption(MODEL_ORDER_OPTION, Arrays.asList(TIE_BREAKER, STRICT_REACTION_ONLY, STRICT, FULL_CONTROL), STRICT_REACTION_ONLY).setCategory(LinguaFrancaSynthesis.LAYOUT);

    /**
     * Comparator to sort KNodes based on the textual order of their linked instances.
     *
     * <p>Startup, reset and shutdown actions are not in the model and are handled separately: Startup
     * actions will always be first. Reset actions follow after the startup action. Shutdown is always
     * sorted last. However, shutdown actions will not have a model order set and are, therefore,
     * implicitly ordered by their connection.
     */
    public static final Comparator<KNode> TEXTUAL_ORDER = new Comparator<KNode>() {

        @Override
        public int compare(KNode node1, KNode node2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private int getTextPosition(KNode node) {
            var instance = NamedInstanceUtil.getLinkedInstance(node);
            if (instance != null) {
                var definition = instance.getDefinition();
                if (definition instanceof BuiltinTriggerVariable) {
                    // special handling for built-in triggers
                    switch(((BuiltinTriggerVariable) definition).type) {
                        case STARTUP:
                            // first
                            return 0;
                        case RESET:
                            // second
                            return 1;
                        case SHUTDOWN:
                            // last
                            return Integer.MAX_VALUE;
                    }
                } else if (definition instanceof EObject) {
                    var ast = NodeModelUtils.getNode((EObject) definition);
                    if (ast != null) {
                        return ast.getOffset();
                    }
                }
            }
            return -1;
        }
    };

    public void configureMainReactor(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureReactor(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureAction(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureTimer(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureStartUp(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureShutDown(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureReaction(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureDummy(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void orderChildren(List<KNode> nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
