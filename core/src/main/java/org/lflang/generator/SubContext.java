package org.lflang.generator;

import org.eclipse.xtext.util.CancelIndicator;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.target.TargetConfig;

/**
 * A `SubContext` is the context of a process within a build process. For example, compilation
 * of generated code may optionally be given a `SubContext` because compilation is part of a
 * complete build.
 *
 * @author Peter Donovan
 * @ingroup Infrastructure
 */
public class SubContext implements LFGeneratorContext {

    private final LFGeneratorContext containingContext;

    private final int startPercentProgress;

    private final int endPercentProgress;

    private GeneratorResult result = null;

    protected MessageReporter messageReporter;

    /**
     * Initializes the context within `containingContext` of the process that extends from
     * `startPercentProgress` to `endPercentProgress`.
     *
     * @param containingContext The context of the containing build process.
     * @param startPercentProgress The percent progress of the containing build process when this
     *     nested process starts.
     * @param endPercentProgress The percent progress of the containing build process when this nested
     *     process ends.
     */
    public SubContext(LFGeneratorContext containingContext, int startPercentProgress, int endPercentProgress) {
        this.containingContext = containingContext;
        this.startPercentProgress = startPercentProgress;
        this.endPercentProgress = endPercentProgress;
    }

    @Override
    public boolean isCleanRequested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /// never clean in a sub context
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
}
