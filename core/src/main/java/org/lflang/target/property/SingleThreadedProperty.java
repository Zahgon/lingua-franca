package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.TargetConfig;

/**
 * Directive to indicate whether the runtime should use multi-threading.
 */
public class SingleThreadedProperty extends BooleanProperty {

    /**
     * Singleton target property instance.
     */
    public static final SingleThreadedProperty INSTANCE = new SingleThreadedProperty();

    private SingleThreadedProperty() {
        super();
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
