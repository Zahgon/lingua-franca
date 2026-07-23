package org.lflang.analyses.c;

import org.lflang.analyses.c.CAst.*;

/**
 * This visitor marks certain variable node as "previous."
 */
public class VariablePrecedenceVisitor extends CBaseAstVisitor<Void> {

    // This is a temporary solution and cannot handle,
    // e.g., self->s = (self->s + 1) - (2 * 2).
    @Override
    public Void visitAssignmentNode(AssignmentNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitIfBlockNode(IfBlockNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitStatementSequenceNode(StatementSequenceNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
