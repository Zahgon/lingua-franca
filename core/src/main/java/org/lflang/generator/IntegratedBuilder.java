package org.lflang.generator;

import com.google.gson.JsonParser;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.nio.file.Path;
import java.util.List;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.eclipse.xtext.diagnostics.Severity;
import org.eclipse.xtext.generator.GeneratorDelegate;
import org.eclipse.xtext.generator.JavaIoFileSystemAccess;
import org.eclipse.xtext.util.CancelIndicator;
import org.eclipse.xtext.validation.CheckMode;
import org.eclipse.xtext.validation.IResourceValidator;
import org.eclipse.xtext.validation.Issue;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.generator.LFGeneratorContext.Mode;

/**
 * Manage Lingua Franca build processes that are requested from the language server.
 *
 * @author Peter Donovan
 * @ingroup Infrastructure
 */
public class IntegratedBuilder {

    public static final int START_PERCENT_PROGRESS = 0;

    public static final int VALIDATED_PERCENT_PROGRESS = 33;

    public static final int GENERATED_PERCENT_PROGRESS = 67;

    public static final int COMPILED_PERCENT_PROGRESS = 100;

    /**
     * A `ProgressReporter` reports the progress of a build.
     */
    public interface ReportProgress {

        void apply(String message, Integer percentage);
    }

    /* ---------------------- INJECTED DEPENDENCIES ---------------------- */
    @Inject
    private IResourceValidator validator;

    @Inject
    private GeneratorDelegate generator;

    @Inject
    private JavaIoFileSystemAccess fileAccess;

    @Inject
    private Provider<ResourceSet> resourceSetProvider;

    /* ------------------------- PUBLIC METHODS -------------------------- */
    public GeneratorResult run(URI uri, String json, boolean mustComplete, ReportProgress reportProgress, CancelIndicator cancelIndicator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ------------------------- PRIVATE METHODS ------------------------- */
    /**
     * Validates the Lingua Franca file `f`.
     *
     * @param uri The URI of a Lingua Franca file.
     * @param messageReporter The error reporter.
     */
    private void validate(URI uri, MessageReporter messageReporter) {
        for (Issue issue : validator.validate(getResource(uri), CheckMode.ALL, CancelIndicator.NullImpl)) {
            messageReporter.atNullableLine(Path.of(uri.path()), issue.getLineNumber()).report(convertSeverity(issue.getSeverity()), issue.getMessage());
        }
    }

    /**
     * Generates code from the contents of `f`.
     *
     * @param uri The URI of a Lingua Franca file.
     * @param mustComplete Whether the build must be taken to completion.
     * @param cancelIndicator An indicator that returns true when the build is cancelled.
     * @return The result of the build.
     */
    private GeneratorResult doGenerate(URI uri, String json, boolean mustComplete, ReportProgress reportProgress, CancelIndicator cancelIndicator) {
        var resource = getResource(uri);
        LFGeneratorContext context = new MainContext(mustComplete ? Mode.LSP_SLOW : LFGeneratorContext.Mode.LSP_MEDIUM, cancelIndicator, reportProgress, getArgs(json), resource, fileAccess, fileConfig -> new LanguageServerMessageReporter(resource.getContents().get(0)));
        generator.generate(getResource(uri), fileAccess, context);
        return context.getResult();
    }

    public Resource getResource(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static DiagnosticSeverity convertSeverity(Severity severity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GeneratorArguments getArgs(String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
