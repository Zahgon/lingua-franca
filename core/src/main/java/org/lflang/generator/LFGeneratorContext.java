package org.lflang.generator;

import java.nio.file.Path;
import java.util.Map;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.target.TargetConfig;

/**
 * The context of a Lingua Franca build process. It is the point of communication between a build
 * process and the environment in which it is executed.
 *
 * @author Peter Donovan
 * @ingroup Infrastructure
 */
public interface LFGeneratorContext extends IGeneratorContext {

    enum Mode {

        STANDALONE,
        EPOCH,
        LSP_FAST,
        LSP_MEDIUM,
        LSP_SLOW,
        UNDEFINED
    }

    /**
     * Return the mode of operation, which indicates how the compiler has been invoked (e.g., from
     * within Epoch, from the command line, or via a Language Server).
     */
    Mode getMode();

    /**
     * Return any arguments that will override target properties.
     */
    GeneratorArguments getArgs();

    /**
     * Get the error reporter for this context; construct one if it hasn't been constructed yet.
     */
    MessageReporter getErrorReporter();

    default boolean isCleanRequested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Mark the code generation process performed in this context as finished with the result `result`.
     *
     * @param result The result of the code generation process that was performed in this context.
     */
    void finish(GeneratorResult result);

    /**
     * Return the result of the code generation process that was performed in this context.
     *
     * @return the result of the code generation process that was performed in this context
     */
    GeneratorResult getResult();

    FileConfig getFileConfig();

    TargetConfig getTargetConfig();

    /**
     * Report the progress of a build.
     *
     * @param message A message for the LF programmer to read.
     * @param percentage The approximate percent completion of the build.
     */
    void reportProgress(String message, int percentage);

    default void finish(GeneratorResult.Status status, Map<Path, CodeMap> codeMaps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void unsuccessfulFinish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static LFGeneratorContext lfGeneratorContextOf(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
