package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.PrimitiveType;

/**
 * The number of worker threads to deploy. The default is zero, which indicates that the runtime is
 * allowed to freely choose the number of workers.
 */
public final class WorkersProperty extends TargetProperty<Integer, PrimitiveType> {

    /**
     * Singleton target property instance.
     */
    public static final WorkersProperty INSTANCE = new WorkersProperty();

    private WorkersProperty() {
        super(PrimitiveType.NON_NEGATIVE_INTEGER);
    }

    @Override
    public Integer initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Integer fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Integer fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
