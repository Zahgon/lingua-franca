package org.lflang.cli;

import com.google.inject.Inject;
import java.nio.file.Path;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.xtext.diagnostics.Severity;
import org.eclipse.xtext.validation.EObjectDiagnosticImpl;
import org.eclipse.xtext.validation.ValidationMessageAcceptor;
import org.lflang.util.FileUtil;

/**
 * Collects issues from the code generator and reports them to the user.
 *
 * @ingroup CLI
 */
public class StandaloneIssueAcceptor implements ValidationMessageAcceptor {

    @Inject
    private IssueCollector collector;

    @Inject
    private ReportingBackend backend;

    boolean getErrorsOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void accept(LfIssue lfIssue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void accept(Severity severity, String message, EObject object, EStructuralFeature feature, int index, String code, String... issueData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Best effort to get a fileName. May return null.
     */
    private Path getPath(EObjectDiagnosticImpl diagnostic) {
        Path file = null;
        try {
            file = FileUtil.toPath(diagnostic.getUriToProblem());
        } catch (IllegalArgumentException e) {
            // just continue with null
        }
        return file;
    }

    private void accept(Severity severity, String message, EObject object, int offset, int length, String code, String... issueData) {
        throw new UnsupportedOperationException("not implemented: range based diagnostics");
    }

    @Override
    public void acceptError(String message, EObject object, EStructuralFeature feature, int index, String code, String... issueData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptError(String message, EObject object, int offset, int length, String code, String... issueData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptWarning(String message, EObject object, EStructuralFeature feature, int index, String code, String... issueData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptWarning(String message, EObject object, int offset, int length, String code, String... issueData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptInfo(String message, EObject object, EStructuralFeature feature, int index, String code, String... issueData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptInfo(String message, EObject object, int offset, int length, String code, String... issueData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
