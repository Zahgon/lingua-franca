package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.PrimitiveType;

public abstract class BooleanProperty extends TargetProperty<Boolean, PrimitiveType> {

    protected BooleanProperty() {
        super(PrimitiveType.BOOLEAN);
    }

    @Override
    public Boolean initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Boolean fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
