package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.PrimitiveType;

public abstract class StringProperty extends TargetProperty<String, PrimitiveType> {

    public StringProperty() {
        super(PrimitiveType.STRING);
    }

    @Override
    public String initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
