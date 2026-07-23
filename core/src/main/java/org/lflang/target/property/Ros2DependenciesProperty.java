package org.lflang.target.property;

import java.util.ArrayList;
import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.ArrayType;

/**
 * Directive to specify additional ROS2 packages that this LF program depends on.
 */
public final class Ros2DependenciesProperty extends TargetProperty<List<String>, ArrayType> {

    /**
     * Singleton target property instance.
     */
    public static final Ros2DependenciesProperty INSTANCE = new Ros2DependenciesProperty();

    private Ros2DependenciesProperty() {
        super(ArrayType.STRING_ARRAY);
    }

    @Override
    public List<String> initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(List<String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
