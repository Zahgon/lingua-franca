package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.CommunicationModeType;
import org.lflang.target.property.type.CommunicationModeType.CommunicationMode;

public final class CommunicationModeProperty extends TargetProperty<CommunicationMode, CommunicationModeType> {

    /**
     * Singleton target property instance.
     */
    public static final CommunicationModeProperty INSTANCE = new CommunicationModeProperty();

    private CommunicationModeProperty() {
        super(new CommunicationModeType());
    }

    @Override
    public Element toAstElement(CommunicationMode value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommunicationMode initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommunicationMode fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected CommunicationMode fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
