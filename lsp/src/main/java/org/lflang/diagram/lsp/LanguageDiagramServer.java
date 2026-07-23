package org.lflang.diagram.lsp;

import com.google.inject.Module;
import com.google.inject.name.Names;
import com.google.inject.util.Modules;
import de.cau.cs.kieler.kgraph.text.services.KGraphGrammarAccess;
import de.cau.cs.kieler.klighd.lsp.KGraphLanguageClient;
import de.cau.cs.kieler.klighd.lsp.interactive.layered.LayeredInteractiveLanguageServerExtension;
import de.cau.cs.kieler.klighd.lsp.interactive.rectpacking.RectpackingInteractiveLanguageServerExtension;
import de.cau.cs.kieler.klighd.lsp.launch.AbstractLanguageServer;
import de.cau.cs.kieler.klighd.lsp.launch.AbstractLsCreator;
import de.cau.cs.kieler.klighd.lsp.launch.AbstractRegistrationLanguageServerExtension;
import de.cau.cs.kieler.klighd.lsp.launch.ILanguageRegistration;
import de.cau.cs.kieler.klighd.lsp.launch.Language;
import java.util.List;
import org.eclipse.xtext.Constants;
import org.eclipse.xtext.IGrammarAccess;
import org.eclipse.xtext.ide.server.ILanguageServerExtension;
import org.eclipse.xtext.ide.server.LanguageServerImpl;
import org.eclipse.xtext.service.AbstractGenericModule;
import org.eclipse.xtext.util.Modules2;
import org.lflang.generator.LanguageServerMessageReporter;
import org.lflang.ide.LFIdeSetup;

/**
 * Language server with extended diagram communication.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup LSP
 */
public class LanguageDiagramServer extends AbstractLanguageServer {

    private static class LFLsCreator extends AbstractLsCreator {

        @Override
        public Module createLSModules(boolean socket) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        LayeredInteractiveLanguageServerExtension constraints;

        RectpackingInteractiveLanguageServerExtension rectPack;

        LFLanguageServerExtension lfExtension;

        @Override
        public List<ILanguageServerExtension> getLanguageServerExtensions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<? extends KGraphLanguageClient> getRemoteInterface() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onConnect() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class LFLanguageRegistration implements ILanguageRegistration {

        @Override
        public void bindAndRegisterLanguages() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class LFRegistrationLanguageServerExtension extends AbstractRegistrationLanguageServerExtension {

        @Override
        public List<Language> getLanguageExtensions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
