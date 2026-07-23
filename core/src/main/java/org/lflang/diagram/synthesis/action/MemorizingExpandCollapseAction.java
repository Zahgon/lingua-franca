package org.lflang.diagram.synthesis.action;

import com.google.common.base.Preconditions;
import de.cau.cs.kieler.klighd.IAction;
import de.cau.cs.kieler.klighd.IViewer;
import de.cau.cs.kieler.klighd.SynthesisOption;
import de.cau.cs.kieler.klighd.ViewContext;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import java.util.WeakHashMap;
import org.lflang.diagram.synthesis.util.InterfaceDependenciesVisualization;
import org.lflang.diagram.synthesis.util.NamedInstanceUtil;
import org.lflang.generator.NamedInstance;
import org.lflang.generator.ReactorInstance;

/**
 * Action for toggling collapse/expand state of reactors that memorizes the state and allows correct
 * initialization synthesis runs for the same model. Prevents automatic collapsing of manually
 * expanded nodes.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
public class MemorizingExpandCollapseAction extends AbstractAction {

    public static final String ID = "org.lflang.diagram.synthesis.action.MemorizingExpandCollapseAction";

    /**
     * The related synthesis option
     */
    public static final SynthesisOption MEMORIZE_EXPANSION_STATES = SynthesisOption.createCheckOption("Remember Collapsed/Expanded Reactors", true);

    /**
     * Memory-leak-free cache of expansion states
     */
    private static final WeakHashMap<Object, Boolean> EXPANSION_STATES = new WeakHashMap<>();

    public static void setExpansionState(final KNode node, final Object memorizableObj, final IViewer viewer, final boolean expand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean getExpansionState(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------------------------------------
    @Override
    public IAction.ActionResult execute(final IAction.ActionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
