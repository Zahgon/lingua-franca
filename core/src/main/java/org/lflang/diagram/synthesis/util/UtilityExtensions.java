package org.lflang.diagram.synthesis.util;

import de.cau.cs.kieler.klighd.internal.util.KlighdInternalProperties;
import de.cau.cs.kieler.klighd.kgraph.KGraphElement;
import de.cau.cs.kieler.klighd.kgraph.KGraphFactory;
import de.cau.cs.kieler.klighd.kgraph.KIdentifier;
import de.cau.cs.kieler.klighd.kgraph.KNode;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.eclipse.elk.core.math.ElkMargin;
import org.eclipse.elk.core.options.CoreOptions;
import org.eclipse.elk.core.util.IndividualSpacings;
import org.eclipse.xtext.nodemodel.ICompositeNode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.generator.ReactorInstance;
import org.lflang.lf.Code;
import org.lflang.lf.Reactor;

/**
 * Extension class that provides various utility methods for the synthesis.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class UtilityExtensions extends AbstractSynthesisExtensions {

    @Extension
    private KGraphFactory _kGraphFactory = KGraphFactory.eINSTANCE;

    public boolean isMainOrFederated(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the instance is a bank of reactors
     */
    //    def boolean isBank(Instantiation ins) {
    //        return ins?.widthSpec !== null ? ins.widthSpec.width !== 1 : false
    //    }
    public boolean hasContent(final ReactorInstance reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRoot(final ReactorInstance ri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String trimCode(final Code tokenizedCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean setID(KGraphElement kge, String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object sourceElement(KGraphElement elem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean sourceIsReactor(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElkMargin getPortMarginsInitIfAbsent(KNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
