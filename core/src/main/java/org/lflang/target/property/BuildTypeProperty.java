package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.BuildTypeType;
import org.lflang.target.property.type.BuildTypeType.BuildType;

/**
 * Directive to specify the target build type such as 'Release' or 'Debug'. This is also used in the
 * Rust target to select a Cargo profile.
 */
public final class BuildTypeProperty extends TargetProperty<BuildType, BuildTypeType> {

    /**
     * Singleton target property instance.
     */
    public static final BuildTypeProperty INSTANCE = new BuildTypeProperty();

    private BuildTypeProperty() {
        super(new BuildTypeType());
    }

    @Override
    public Element toAstElement(BuildType value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BuildType initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BuildType fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected BuildType fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
