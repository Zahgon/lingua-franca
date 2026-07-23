package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.property.type.PrimitiveType;
import org.lflang.util.StringUtil;

/**
 * Directs the C or Python target to include the associated C file used for setting up federated
 * execution before processing the first tag.
 */
public class FedSetupProperty extends TargetProperty<String, PrimitiveType> {

    /**
     * Singleton target property instance.
     */
    public static final FedSetupProperty INSTANCE = new FedSetupProperty();

    private FedSetupProperty() {
        super(PrimitiveType.FILE);
    }

    @Override
    public String initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
