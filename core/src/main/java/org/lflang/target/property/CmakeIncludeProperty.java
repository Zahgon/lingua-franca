package org.lflang.target.property;

import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;

/**
 * Directive to specify a cmake to be included by the generated build systems.
 *
 * <p>This gives full control over the C/C++ build as any cmake parameters can be adjusted in the
 * included file.
 */
public final class CmakeIncludeProperty extends FileListProperty {

    /**
     * Singleton target property instance.
     */
    public static final CmakeIncludeProperty INSTANCE = new CmakeIncludeProperty();

    private CmakeIncludeProperty() {
        super();
    }

    @Override
    protected List<String> fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(List<String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean loadFromFederate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
