package org.lflang.federated.generator;

import java.nio.file.Path;
import java.util.Map;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.lflang.MessageReporter;
import org.lflang.generator.CodeMap;
import org.lflang.generator.Position;
import org.lflang.generator.Range;

/**
 * A message reporter that adjusts line numbers to account for the fact that the code has been
 * generated.
 *
 * @ingroup Federated
 */
public class LineAdjustingMessageReporter implements MessageReporter {

    private final MessageReporter parent;

    private final Map<Path, CodeMap> codeMapMap;

    public LineAdjustingMessageReporter(MessageReporter parent, Map<Path, CodeMap> codeMapMap) {
        this.parent = parent;
        this.codeMapMap = codeMapMap;
    }

    @Override
    public Stage2 at(EObject node, EStructuralFeature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 at(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 nowhere() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 at(Path file, int line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stage2 at(Path file, Range range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getErrorsOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
