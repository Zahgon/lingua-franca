package org.lflang.diagram.synthesis.action;

import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import de.cau.cs.kieler.klighd.IAction;
import de.cau.cs.kieler.klighd.ViewContext;
import de.cau.cs.kieler.klighd.kgraph.KEdge;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.krendering.KText;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import org.eclipse.elk.graph.properties.Property;
import org.eclipse.xtext.xbase.lib.Functions.Function1;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.IteratorExtensions;
import org.eclipse.xtext.xbase.lib.ListExtensions;
import org.lflang.diagram.synthesis.LinguaFrancaSynthesis;
import org.lflang.diagram.synthesis.util.CycleVisualization;

/**
 * Action that filters the diagram for only those elements included in a cycle.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
public class FilterCycleAction extends AbstractAction {

    public static final String ID = "org.lflang.diagram.synthesis.action.FilterCycleAction";

    /**
     * Memory-leak-free cache of filtered states
     */
    private static final WeakHashMap<Object, Boolean> FILTERING_STATES = new WeakHashMap<>();

    /**
     * INTERNAL property to mark filter button.
     */
    public static final Property<Boolean> FILTER_BUTTON = new Property<>("org.lflang.diagram.synthesis.action.cyclefilter.button", false);

    @Override
    public IAction.ActionResult execute(final IAction.ActionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterCycle(KNode root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markCycleFiltered(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetCycleFiltering(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCycleFiltered(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markCycleFilterText(KText text, KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
