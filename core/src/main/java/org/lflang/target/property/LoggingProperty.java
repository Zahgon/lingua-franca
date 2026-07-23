package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.LoggingType;
import org.lflang.target.property.type.LoggingType.LogLevel;

/**
 * Directive to specify the grain at which to report log messages during execution. The default is
 * INFO.
 */
public final class LoggingProperty extends TargetProperty<LogLevel, LoggingType> {

    /**
     * Singleton target property instance.
     */
    public static final LoggingProperty INSTANCE = new LoggingProperty();

    private LoggingProperty() {
        super(new LoggingType());
    }

    @Override
    public LogLevel initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LogLevel fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected LogLevel fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(LogLevel value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
