package org.lflang;

import java.nio.file.Path;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.lflang.generator.Range;

/**
 * Base implementation of the {@link MessageReporter} interface.
 */
public abstract class MessageReporterBase implements MessageReporter {

    private boolean errorsOccurred = false;

    protected MessageReporterBase() {
    }

    @Override
    public boolean getErrorsOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Stage2 wrap(Stage2 e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 at(Path file, Range range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 at(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 at(EObject node, EStructuralFeature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 nowhere() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // These methods are the terminal ones that are called when a call to
    // Stage2#report is issued by a caller.
    /**
     * Implementation of the reporting methods that use a path and range as position.
     */
    protected abstract void report(Path path, Range range, DiagnosticSeverity severity, String message);

    protected void reportOnNode(EObject node, DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void reportOnNode(EObject node, EStructuralFeature feature, DiagnosticSeverity severity, String message);

    /**
     * Implementation of the reporting methods for {@link #nowhere()}.
     */
    protected abstract void reportWithoutPosition(DiagnosticSeverity severity, String message);
}
