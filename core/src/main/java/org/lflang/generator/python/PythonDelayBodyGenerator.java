package org.lflang.generator.python;

import org.lflang.ast.ASTUtils;
import org.lflang.generator.c.CDelayBodyGenerator;
import org.lflang.generator.c.CUtil;
import org.lflang.lf.Action;
import org.lflang.lf.Reaction;
import org.lflang.lf.VarRef;

/**
 * Generate code for the bodies of reactions that handle connections with logical delays specified
 * with the `after` keyword.
 *
 * @ingroup Generator
 */
public class PythonDelayBodyGenerator extends CDelayBodyGenerator {

    public PythonDelayBodyGenerator(PythonTypes types) {
        super(types);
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
    public void finalizeReactions(Reaction delayReaction, Reaction forwardReaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
