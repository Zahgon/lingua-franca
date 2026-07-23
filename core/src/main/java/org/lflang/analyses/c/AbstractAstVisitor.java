package org.lflang.analyses.c;

import java.util.List;

/**
 * Modeled after AbstractParseTreeVisitor.
 */
public abstract class AbstractAstVisitor<T> implements AstVisitor<T> {

    @Override
    public T visit(CAst.AstNode tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visit(CAst.AstNode tree, List<CAst.AstNode> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
