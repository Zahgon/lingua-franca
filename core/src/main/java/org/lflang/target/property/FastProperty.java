package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Action;
import org.lflang.lf.ActionOrigin;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.lf.Reactor;
import org.lflang.target.Target;
import org.lflang.target.TargetConfig;

/**
 * If true, configure the execution environment such that it does not wait for physical time to
 * match logical time. The default is false.
 */
public final class FastProperty extends BooleanProperty {

    /**
     * Singleton target property instance.
     */
    public static final FastProperty INSTANCE = new FastProperty();

    private FastProperty() {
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
