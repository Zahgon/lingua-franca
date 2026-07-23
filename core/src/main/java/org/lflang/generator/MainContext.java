package org.lflang.generator;

import java.io.IOException;
import java.util.Objects;
import java.util.function.Function;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.util.CancelIndicator;
import org.eclipse.xtext.util.RuntimeIOException;
import org.lflang.DefaultMessageReporter;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.generator.IntegratedBuilder.ReportProgress;
import org.lflang.target.TargetConfig;

/**
 * An `LFGeneratorContext` that is not nested in any other generator context. There is one
 * `MainContext` for every build process.
 *
 * @author Peter Donovan
 * @ingroup Infrastructure
 */
public class MainContext implements LFGeneratorContext {

    /**
     * This constructor will be set by the LF plugin, if the generator is running in Epoch.
     */
    public static Function<FileConfig, MessageReporter> EPOCH_ERROR_REPORTER_CONSTRUCTOR = null;

    /**
     * The indicator that shows whether this build process is canceled.
     */
    private final CancelIndicator cancelIndicator;

    /**
     * The `ReportProgress` function of `this`.
     */
    private final ReportProgress reportProgress;

    private final FileConfig fileConfig;

    /**
     * Whether the requested build is required to be complete.
     */
    private final Mode mode;

    private TargetConfig targetConfig;

    /**
     * The result of the code generation process.
     */
    private GeneratorResult result = null;

    private final GeneratorArguments args;

    private final MessageReporter messageReporter;

    /**
     * Initialize the context of a build process whose cancellation is indicated by `cancelIndicator`
     *
     * @param mode The mode of this build process.
     * @param resource The resource being processed.
     * @param fsa The file system access.
     * @param cancelIndicator The cancel indicator of the code generation process to which this
     *     corresponds.
     */
    public MainContext(Mode mode, Resource resource, IFileSystemAccess2 fsa, CancelIndicator cancelIndicator) {
        this(mode, cancelIndicator, (message, completion) -> {
        }, GeneratorArguments.none(), resource, fsa, (mode == Mode.EPOCH && EPOCH_ERROR_REPORTER_CONSTRUCTOR != null) ? EPOCH_ERROR_REPORTER_CONSTRUCTOR : fileConfig -> new DefaultMessageReporter());
    }

    /**
     * Initialize the context of a build process whose cancellation is indicated by `cancelIndicator`
     *
     * @param mode The mode of this build process.
     * @param cancelIndicator The cancel indicator of the code generation process to which this
     *     corresponds.
     * @param reportProgress The `ReportProgress` function of `this`.
     * @param args Any arguments that may be used to affect the product of the build.
     * @param resource ...
     * @param fsa ...
     * @param constructErrorReporter A function that constructs the appropriate error reporter for the
     *     given FileConfig.
     */
    public MainContext(Mode mode, CancelIndicator cancelIndicator, ReportProgress reportProgress, GeneratorArguments args, Resource resource, IFileSystemAccess2 fsa, Function<FileConfig, MessageReporter> constructErrorReporter) {
        this.mode = mode;
        this.cancelIndicator = cancelIndicator == null ? () -> false : cancelIndicator;
        this.reportProgress = reportProgress;
        this.args = args;
        try {
            fileConfig = Objects.requireNonNull(LFGenerator.createFileConfig(resource, FileConfig.getSrcGenRoot(fsa), args.hierarchicalBin()));
        } catch (IOException e) {
            throw new RuntimeIOException("Error during FileConfig instantiation", e);
        }
        this.messageReporter = constructErrorReporter.apply(this.fileConfig);
        loadTargetConfig();
    }

    @Override
    public CancelIndicator getCancelIndicator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mode getMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GeneratorArguments getArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MessageReporter getErrorReporter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finish(GeneratorResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GeneratorResult getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FileConfig getFileConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TargetConfig getTargetConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reportProgress(String message, int percentage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadTargetConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
