package org.lflang.target.property;

import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;

/**
 * Directive to specify cmake initialize files to be included at the very beginning of the generated
 * CMakeLists.txt. Here the user can override things like the toolchain file
 */
public final class CmakeInitIncludeProperty extends FileListProperty {

    /**
     * Singleton target property instance.
     */
    public static final CmakeInitIncludeProperty INSTANCE = new CmakeInitIncludeProperty();

    private CmakeInitIncludeProperty() {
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
