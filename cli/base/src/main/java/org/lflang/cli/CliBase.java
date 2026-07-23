package org.lflang.cli;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Provider;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.xtext.util.CancelIndicator;
import org.eclipse.xtext.validation.CheckMode;
import org.eclipse.xtext.validation.IResourceValidator;
import org.eclipse.xtext.validation.Issue;
import org.lflang.MessageReporter;
import org.lflang.util.FileUtil;
import picocli.CommandLine;
import picocli.CommandLine.ArgGroup;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Spec;

/**
 * Base class for standalone CLI applications.
 *
 * @author Marten Lohstroh
 * @author Christian Menard
 * @author Billy Bao
 * @author Atharva Patil
 * @ingroup CLI
 */
public abstract class CliBase implements Runnable {

    /**
     * Models a command specification, including the options, positional parameters and subcommands
     * supported by the command.
     */
    @Spec
    CommandSpec spec;

    /**
     * Options and parameters present in both Lfc and Lff.
     */
    static class MutuallyExclusive {

        @Parameters(arity = "1..", paramLabel = "FILES", description = "Paths to one or more Lingua Franca programs.")
        protected List<Path> files;

        @Option(names = "--json", description = "JSON object containing CLI arguments.")
        String jsonString;

        @Option(names = "--json-file", description = "JSON file containing CLI arguments.")
        Path jsonFile;

        @Option(names = "--stdin", description = "Read paths to Lingua Franca programs from stdin.")
        private boolean stdin;
    }

    @ArgGroup(multiplicity = "1")
    MutuallyExclusive topLevelArg;

    @Option(names = { "-o", "--output-path" }, defaultValue = "", description = "Specify the root output directory.")
    private Path outputPath;

    /**
     * Used to collect all errors that happen during validation/generation.
     */
    @Inject
    protected IssueCollector issueCollector;

    /**
     * Used to report error messages at the end.
     */
    @Inject
    protected ReportingBackend reporter;

    /**
     * Used to report error messages at the end.
     */
    @Inject
    protected MessageReporter messageReporter;

    /**
     * IO context of this run.
     */
    @Inject
    protected Io io;

    /**
     * Injected resource provider.
     */
    @Inject
    private Provider<ResourceSet> resourceSetProvider;

    /**
     * Injected resource validator.
     */
    @Inject
    private IResourceValidator validator;

    private JsonObject jsonObject;

    protected static void cliMain(String toolName, Class<? extends CliBase> toolClass, Io io, String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doExecute(Io io, String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
   * The entrypoint of tool-specific logic.
   * Lfc and Lff have their own specific implementations for this method.
   */
    public abstract void doRun();

    public static Injector getInjector(String toolName, Io io) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Path toAbsolutePath(Path other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Path> getInputPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final JsonObject getJsonObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean stdinMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Path getOutputRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void exitIfCollectedErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<LfIssue> printWarningsIfAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<LfIssue> printErrorsIfAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateResource(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Resource getResource(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
