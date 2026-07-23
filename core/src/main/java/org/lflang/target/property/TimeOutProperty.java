package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.PrimitiveType;

/**
 * The timeout to be observed during execution of the program.
 */
public class TimeOutProperty extends TargetProperty<TimeValue, PrimitiveType> {

    /**
     * Singleton target property instance.
     */
    public static final TimeOutProperty INSTANCE = new TimeOutProperty();

    private TimeOutProperty() {
        super(PrimitiveType.TIME_VALUE);
    }

    @Override
    public TimeValue initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimeValue fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected TimeValue fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(TimeValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
