package org.lflang.cli;

import com.google.inject.Inject;
import java.nio.file.Path;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.eclipse.xtext.diagnostics.Severity;
import org.lflang.MessageReporterBase;
import org.lflang.generator.Range;

/**
 * An error reporter that forwards all messages to an `IssueCollector`. They'll be sorted out
 * later.
 *
 * @ingroup CLI
 */
public class StandaloneMessageReporter extends MessageReporterBase {

    @Inject
    private StandaloneIssueAcceptor issueAcceptor;

    static Severity convertSeverity(DiagnosticSeverity severity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void reportOnNode(EObject node, EStructuralFeature feature, DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void report(Path path, Range range, DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void reportWithoutPosition(DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getErrorsOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
