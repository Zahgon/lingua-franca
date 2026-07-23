package org.lflang.diagram.lsp;

import com.google.inject.Inject;
import com.google.inject.Injector;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.lsp4j.jsonrpc.services.JsonNotification;
import org.eclipse.lsp4j.jsonrpc.services.JsonRequest;
import org.eclipse.lsp4j.services.LanguageClient;
import org.eclipse.xtext.ide.server.ILanguageServerAccess;
import org.eclipse.xtext.ide.server.ILanguageServerExtension;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.resource.XtextResourceSet;
import org.lflang.ast.ToSExpr;
import org.lflang.generator.GeneratorResult;
import org.lflang.generator.GeneratorResult.Status;
import org.lflang.generator.IntegratedBuilder;
import org.lflang.ide.LFIdeSetup;
import org.lflang.lf.Model;
import org.lflang.lf.Reactor;
import org.lflang.lf.TargetDecl;
import org.lflang.util.LFCommand;

/**
 * Provide Lingua-Franca-specific extensions to the language server's behavior.
 *
 * @author Peter Donovan
 * @ingroup LSP
 */
class LFLanguageServerExtension implements ILanguageServerExtension {

    /**
     * The IntegratedBuilder instance that handles all build requests for the current session.
     */
    private static final IntegratedBuilder builder = new LFIdeSetup().createInjectorAndDoEMFRegistration().getInstance(IntegratedBuilder.class);

    /**
     * The access point for reading documents, communicating with the language client, etc.
     */
    private LFLanguageClient client;

    @Inject
    Injector injector;

    @Override
    public void initialize(ILanguageServerAccess access) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClient(LFLanguageClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XtextResourceSet getXtextResourceSet(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonRequest("parser/ast")
    public CompletableFuture<String> getAst(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonRequest("generator/build")
    public CompletableFuture<String> build(BuildArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonRequest("generator/getLibraryReactors")
    public CompletableFuture<LibraryFile> getLibraryReactors(String filePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonRequest("generator/getTargetPosition")
    public CompletableFuture<NodePosition> getTargetPosition(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LibraryFile parseLibraryReactors(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonNotification("generator/partialBuild")
    public void partialBuild(BuildArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonNotification("generator/buildAndRun")
    public CompletableFuture<String[]> buildAndRun(BuildArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Describes a build process that has a progress.
     */
    private GeneratorResult buildWithProgress(LanguageClient client, BuildArgs args, boolean mustComplete) {
        URI parsedUri;
        try {
            parsedUri = URI.createFileURI(new java.net.URI(args.getUri()).getPath());
        } catch (java.net.URISyntaxException e) {
            // This error will appear as a silent failure to most users, but that is acceptable because
            // this error
            // should be impossible. The URI is not the result of user input -- the language client
            // provides it --
            // so it should be valid.
            System.err.println(e);
            return GeneratorResult.NOTHING;
        }
        Progress progress = new Progress(client, "Build \"" + parsedUri.lastSegment() + "\"", mustComplete);
        progress.begin();
        GeneratorResult result = null;
        try {
            result = builder.run(parsedUri, args.getJson(), mustComplete, progress::report, progress.getCancelIndicator());
        } finally {
            progress.end(result == null ? "An internal error occurred." : result.getUserMessage());
        }
        return result;
    }
}
