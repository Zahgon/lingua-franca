package org.lflang.generator;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.lsp4j.Diagnostic;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.eclipse.lsp4j.PublishDiagnosticsParams;
import org.eclipse.lsp4j.Range;
import org.eclipse.lsp4j.services.LanguageClient;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.lflang.MessageReporterBase;
import org.lflang.util.FileUtil;

/**
 * Report diagnostics to the language client.
 *
 * @author Peter Donovan
 * @ingroup Validation
 */
public class LanguageServerMessageReporter extends MessageReporterBase {

    /**
     * The language client to which errors should be reported, if such a client is available. FIXME:
     * This is a de facto global, and it is a hack.
     */
    private static LanguageClient client;

    /**
     * The document for which this is a diagnostic acceptor.
     */
    private final EObject parseRoot;

    /**
     * The list of all diagnostics since the last reset.
     */
    private final Map<Path, List<Diagnostic>> diagnostics;

    /**
     * Initialize a `DiagnosticAcceptor` for the document whose parse tree root node is `parseRoot`.
     *
     * @param parseRoot the root of the AST of the document for which this is an error reporter
     */
    public LanguageServerMessageReporter(EObject parseRoot) {
        this.parseRoot = parseRoot;
        this.diagnostics = new HashMap<>();
    }

    @Override
    protected void reportOnNode(EObject node, EStructuralFeature feature, DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void reportWithoutPosition(DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 at(Path file, int line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void report(Path path, org.lflang.generator.Range range, DiagnosticSeverity severity, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getErrorsOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setClient(LanguageClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void publishDiagnostics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* -----------------------  PRIVATE METHODS  ------------------------ */
    /**
     * Return the file on which the current validation process was triggered.
     */
    private Path getMainFile() {
        return FileUtil.toPath(parseRoot.eResource().getURI());
    }

    /**
     * Return the text of the document for which this is an error reporter.
     *
     * @return the text of the document for which this is an error reporter
     */
    private String getText() {
        return NodeModelUtils.getNode(parseRoot).getText();
    }

    /**
     * Return the line at index `line` in the document for which this is an error reporter.
     *
     * @param line the zero-based line index
     * @return the line located at the given index
     */
    private Optional<String> getLine(int line) {
        if (line < 0) {
            line = 0;
        }
        return getText().lines().skip(line).findFirst();
    }

    /**
     * Return the Range that starts at `p0` and ends at `p1`.
     *
     * @param p0 an arbitrary Position
     * @param p1 a Position that is greater than `p0`
     * @return the Range that starts at `p0` and ends at `p1`
     */
    private Range toRange(Position p0, Position p1) {
        return new Range(new org.eclipse.lsp4j.Position(p0.getZeroBasedLine(), p0.getZeroBasedColumn()), new org.eclipse.lsp4j.Position(p1.getZeroBasedLine(), p1.getZeroBasedColumn()));
    }
}
