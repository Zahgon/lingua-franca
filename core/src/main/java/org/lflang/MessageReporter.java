package org.lflang;

import java.nio.file.Path;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.lflang.generator.Position;
import org.lflang.generator.Range;

/**
 * Interface for reporting messages like errors or info. This interface is a staged builder: first
 * call one of the `at` methods to specify the position of the message, then use one of the
 * report methods on the returned {@link Stage2} instance.
 *
 * Examples:
 *
 * ```
 * errorReporter.at(file, line).error("an error")
 * errorReporter.at(node).warning("a warning reported on a node")
 * errorReporter.nowhere().error("Some error that has no specific position")
 * ```
 *
 * @see MessageReporterBase
 * @author Edward A. Lee
 * @author Marten Lohstroh
 * @author Christian Menard
 * @author Clément Fournier
 */
public interface MessageReporter {

    /**
     * Position the message on the given range in a given file (both must be non-null).
     */
    Stage2 at(Path file, Range range);

    /**
     * Position the message on the given node (must be non-null).
     */
    Stage2 at(EObject node);

    /**
     * Position the message on the given node and structural feature (both must be non-null).
     */
    Stage2 at(EObject node, EStructuralFeature feature);

    default Stage2 at(Path file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Stage2 at(Path file, int line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Stage2 at(Path file, Position pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specify that the message has no relevant position, ie it does not belong to a particular file.
     */
    Stage2 nowhere();

    default Stage2 atNullableLine(Path file, Integer line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Interface to report a message with a specific severity. This is returned by one of the
     * positioning functions like {@link #at(Path)}. This instance holds an implicit position.
     */
    interface Stage2 {

        default void error(String message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void warning(String message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void info(String message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Report a message with the given severity. This is the only member that needs to be
         * implemented.
         *
         * @param severity The severity
         * @param message The message to report
         */
        void report(DiagnosticSeverity severity, String message);
    }

    /**
     * Check if errors where reported.
     *
     * @return true if errors where reported
     */
    boolean getErrorsOccurred();

    default void clearHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
