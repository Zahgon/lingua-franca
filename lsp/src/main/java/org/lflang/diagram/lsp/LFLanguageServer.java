package org.lflang.diagram.lsp;

import de.cau.cs.kieler.klighd.lsp.KGraphLanguageServerExtension;
import org.eclipse.lsp4j.Hover;
import org.eclipse.lsp4j.HoverParams;
import org.eclipse.lsp4j.WorkDoneProgressCancelParams;
import org.eclipse.xtext.ide.server.hover.IHoverService;
import org.eclipse.xtext.util.CancelIndicator;

/**
 * The Lingua Franca language and diagram server.
 *
 * @author Peter Donovan
 * @ingroup LSP
 */
public class LFLanguageServer extends KGraphLanguageServerExtension {

    @Override
    public void cancelProgress(WorkDoneProgressCancelParams params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Hover hover(HoverParams params, CancelIndicator cancelIndicator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
