package org.lflang.generator;

import java.nio.file.Path;
import java.util.Map;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.lflang.MessageReporter;

/**
 * Utilities for reporting validation output.
 *
 * @author Peter Donovan
 * @ingroup Validation
 */
public class DiagnosticReporting {

    private DiagnosticReporting() {
        // utility class
    }

    /**
     * A means of parsing the output of a validator.
     */
    @FunctionalInterface
    public interface Strategy {

        /**
         * Parse the validation output and report any errors that it contains.
         *
         * @param validationOutput any validation output
         * @param messageReporter any error reporter
         * @param map the map from generated files to CodeMaps
         */
        void report(String validationOutput, MessageReporter messageReporter, Map<Path, CodeMap> map);
    }

    public static String messageOf(String message, Path path, Position position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DiagnosticSeverity severityOf(String severity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
