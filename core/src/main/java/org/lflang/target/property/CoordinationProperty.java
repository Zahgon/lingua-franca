package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.CoordinationModeType;
import org.lflang.target.property.type.CoordinationModeType.CoordinationMode;

/**
 * The type of coordination used during the execution of a federated program. The default is
 * 'centralized'.
 */
public final class CoordinationProperty extends TargetProperty<CoordinationMode, CoordinationModeType> {

    /**
     * Singleton target property instance.
     */
    public static final CoordinationProperty INSTANCE = new CoordinationProperty();

    private CoordinationProperty() {
        super(new CoordinationModeType());
    }

    @Override
    public CoordinationMode initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CoordinationMode fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected CoordinationMode fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(CoordinationMode value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
