package org.lflang.generator;

import java.nio.file.Path;
import java.util.Collections;
import java.util.Map;
import java.util.function.BiFunction;

/**
 * The result of a code generation task.
 *
 * @author Peter Donovan
 * @ingroup Generator
 */
public class GeneratorResult {

    public static GeneratorResult NOTHING = incompleteGeneratorResult(Status.NOTHING);

    public static GeneratorResult CANCELLED = incompleteGeneratorResult(Status.CANCELLED);

    public static GeneratorResult FAILED = incompleteGeneratorResult(Status.FAILED);

    public static BiFunction<LFGeneratorContext, Map<Path, CodeMap>, GeneratorResult> GENERATED_NO_EXECUTABLE = (context, codeMaps) -> new GeneratorResult(Status.GENERATED, context, codeMaps);

    /**
     * A `Status` is a level of completion of a code generation task.
     */
    public enum Status {

        // Code generation was not performed.
        NOTHING(result -> ""),
        CANCELLED(result -> "Code generation was cancelled."),
        FAILED(result -> ""),
        // have been
        // sent to the error reporter and handled there. This makes a message unnecessary.
        GENERATED(GetUserMessage.COMPLETED),
        COMPILED(GetUserMessage.COMPLETED);

        /**
         * A `GetUserMessage` is a function that translates a `GeneratorResult` into a
         * human-readable report for the end user.
         */
        public interface GetUserMessage {

            GetUserMessage COMPLETED = result -> {
                return String.format("Code generation complete. The executable is at \"%s\".", result.getContext().getFileConfig().getExecutable());
            };

            String apply(GeneratorResult result);
        }

        /**
         * The `GetUserMessage` associated with this `Status`.
         */
        private final GetUserMessage gum;

        /**
         * Initializes a `Status` whose `GetUserMessage` is `gum`.
         */
        Status(GetUserMessage gum) {
            this.gum = gum;
        }
    }

    private final Status status;

    private final LFGeneratorContext context;

    private final Map<Path, CodeMap> codeMaps;

    /**
     * Initialize a GeneratorResult.
     *
     * @param status The level of completion of a code generation task.
     * @param context The context within which the result was produced.
     * @param codeMaps A mapping from generated files to their CodeMaps.
     */
    public GeneratorResult(Status status, LFGeneratorContext context, Map<Path, CodeMap> codeMaps) {
        this.status = status != null ? status : Status.NOTHING;
        this.context = context;
        this.codeMaps = codeMaps != null ? codeMaps : Collections.emptyMap();
    }

    /**
     * Return the result of an incomplete generation task that terminated with status `status`.
     *
     * @return the result of an incomplete generation task that terminated with status `status`
     */
    private static GeneratorResult incompleteGeneratorResult(Status status) {
        return new GeneratorResult(status, null, Collections.emptyMap());
    }

    public Status getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUserMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Path, CodeMap> getCodeMaps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LFGeneratorContext getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
