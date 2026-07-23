package org.lflang.target.property;

import java.util.HashMap;
import java.util.Map;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.StringDictionaryType;

/**
 * Additional (preprocessor) definitions to add to the compile command if appropriate.
 *
 * <p>The first string is the definition itself, and the second string is the value to attribute to
 * that definition, if any. The second value could be left empty.
 */
public final class CompileDefinitionsProperty extends TargetProperty<Map<String, String>, StringDictionaryType> {

    /**
     * Singleton target property instance.
     */
    public static final CompileDefinitionsProperty INSTANCE = new CompileDefinitionsProperty();

    private CompileDefinitionsProperty() {
        super(StringDictionaryType.COMPILE_DEFINITION);
    }

    @Override
    public void update(TargetConfig config, Map<String, String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Map<String, String> fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Map<String, String> fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(Map<String, String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean loadFromImport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
