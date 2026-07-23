package org.lflang.generator.c;

import static org.lflang.ast.ASTUtils.getInferredType;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.DelayBodyGenerator;
import org.lflang.lf.Action;
import org.lflang.lf.VarRef;

/**
 * Generate code for the bodies of the reactions involved in connections with the 'after' keyword.
 *
 * @ingroup Generator
 */
public class CDelayBodyGenerator implements DelayBodyGenerator {

    protected CTypes types;

    public CDelayBodyGenerator(CTypes types) {
        this.types = types;
    }

    @Override
    public String generateDelayBody(Action action, VarRef port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generateForwardBody(Action action, VarRef port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generateDelayGeneric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateAfterDelaysWithVariableWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
