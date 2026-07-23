package org.lflang.diagram.synthesis.action;

import de.cau.cs.kieler.klighd.IAction;
import de.cau.cs.kieler.klighd.ViewContext;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.util.ModelingUtil;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import org.eclipse.xtext.xbase.lib.IteratorExtensions;
import org.lflang.diagram.synthesis.util.CycleVisualization;
import org.lflang.diagram.synthesis.util.NamedInstanceUtil;

/**
 * Action that expands all reactor nodes that are included in a cycle.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
public class ShowCycleAction extends AbstractAction {

    public static final String ID = "org.lflang.diagram.synthesis.action.ShowCycleAction";

    private static final CollapseAllReactorsAction collapseAll = new CollapseAllReactorsAction();

    @Override
    public IAction.ActionResult execute(final IAction.ActionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
