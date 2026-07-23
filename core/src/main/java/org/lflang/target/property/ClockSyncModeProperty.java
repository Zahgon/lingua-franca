package org.lflang.target.property;

import java.util.Objects;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.ClockSyncModeType;
import org.lflang.target.property.type.ClockSyncModeType.ClockSyncMode;

/**
 * The mode of clock synchronization to be used in federated programs. The default is 'initial'.
 */
public final class ClockSyncModeProperty extends TargetProperty<ClockSyncMode, ClockSyncModeType> {

    /**
     * Singleton target property instance.
     */
    public static final ClockSyncModeProperty INSTANCE = new ClockSyncModeProperty();

    private ClockSyncModeProperty() {
        super(new ClockSyncModeType());
    }

    @Override
    public ClockSyncMode initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClockSyncMode fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ClockSyncMode fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(ClockSyncMode value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
