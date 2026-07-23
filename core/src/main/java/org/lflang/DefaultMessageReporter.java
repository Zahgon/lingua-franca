package org.lflang;

import java.nio.file.Path;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.lflang.generator.Range;

/**
 * Simple implementation of the ErrorReport interface that simply prints to standard out.
 *
 * @ingroup Validation
 */
public class DefaultMessageReporter extends MessageReporterBase implements MessageReporter {

    private void println(String s) {
        System.out.println(s);
    }

    @Override
    protected void report(Path path, Range range, DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void reportOnNode(EObject node, EStructuralFeature feature, DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void reportWithoutPosition(DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
