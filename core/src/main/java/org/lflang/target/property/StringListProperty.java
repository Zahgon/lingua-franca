package org.lflang.target.property;

import java.util.ArrayList;
import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.UnionType;

/**
 * Note: `set` implements an "append" semantics.
 */
public abstract class StringListProperty extends TargetProperty<List<String>, UnionType> {

    public StringListProperty() {
        super(UnionType.STRING_OR_STRING_ARRAY);
    }

    @Override
    public List<String> initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(TargetConfig config, List<String> value) {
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
}
