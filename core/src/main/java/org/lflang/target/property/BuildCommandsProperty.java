package org.lflang.target.property;

import java.util.ArrayList;
import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.UnionType;

/**
 * A list of custom build commands that replace the default build process of directly invoking a
 * designated compiler. A common usage of this target property is to set the command to build on the
 * basis of a Makefile.
 */
public final class BuildCommandsProperty extends TargetProperty<List<String>, UnionType> {

    /**
     * Singleton target property instance.
     */
    public static final BuildCommandsProperty INSTANCE = new BuildCommandsProperty();

    private BuildCommandsProperty() {
        super(UnionType.STRING_OR_STRING_ARRAY);
    }

    @Override
    public List<String> initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> fromAst(Element node, MessageReporter reporter) {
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
}
