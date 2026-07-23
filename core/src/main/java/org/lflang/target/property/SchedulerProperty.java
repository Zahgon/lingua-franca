package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.SchedulerType;
import org.lflang.target.property.type.SchedulerType.Scheduler;

/**
 * Directive for specifying the use of a specific runtime scheduler.
 */
public final class SchedulerProperty extends TargetProperty<Scheduler, SchedulerType> {

    /**
     * Singleton target property instance.
     */
    public static final SchedulerProperty INSTANCE = new SchedulerProperty();

    private SchedulerProperty() {
        super(new SchedulerType());
    }

    @Override
    public Scheduler initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Scheduler fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Scheduler fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(Scheduler value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
