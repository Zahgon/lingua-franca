package org.lflang.diagram.synthesis.util;

import de.cau.cs.kieler.klighd.kgraph.KGraphElement;
import org.eclipse.elk.graph.properties.IPropertyHolder;
import org.eclipse.elk.graph.properties.Property;
import org.lflang.generator.NamedInstance;

/**
 * Utility class to link KGraphElements to NamedInstances.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
public class NamedInstanceUtil {

    public static final Property<NamedInstance<?>> LINKED_INSTANCE = new Property<>("org.lflang.linguafranca.diagram.synthesis.graph.instance");

    public static IPropertyHolder linkInstance(KGraphElement elem, NamedInstance<?> instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NamedInstance<?> getLinkedInstance(KGraphElement elem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
