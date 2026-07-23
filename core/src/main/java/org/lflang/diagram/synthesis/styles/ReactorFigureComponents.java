package org.lflang.diagram.synthesis.styles;

import de.cau.cs.kieler.klighd.krendering.KContainerRendering;
import de.cau.cs.kieler.klighd.krendering.KRendering;
import java.util.List;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.util.ToStringBuilder;

/**
 * Components of a reactor figure.
 *
 * @ingroup Diagram
 */
public class ReactorFigureComponents {

    private final KContainerRendering outer;

    private final KContainerRendering reactor;

    private final List<KRendering> figures;

    public ReactorFigureComponents(KContainerRendering outer, KContainerRendering reactor, List<KRendering> figures) {
        super();
        this.outer = outer;
        this.reactor = reactor;
        this.figures = figures;
    }

    @Override
    @Pure
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Pure
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Pure
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Pure
    public KContainerRendering getOuter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Pure
    public KContainerRendering getReactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Pure
    public List<KRendering> getFigures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
