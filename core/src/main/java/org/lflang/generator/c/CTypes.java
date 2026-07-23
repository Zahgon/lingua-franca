package org.lflang.generator.c;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.lflang.InferredType;
import org.lflang.TimeUnit;
import org.lflang.TimeValue;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.TargetTypes;
import org.lflang.lf.ParameterReference;

/**
 * C-specific type information.
 *
 * @ingroup Generator
 */
public class CTypes implements TargetTypes {

    // Regular expression pattern for array types.
    // For example, for "foo[10]", the first match will be "foo" and the second "[10]".
    // For "foo[]", the first match will be "foo" and the second "".
    static final Pattern arrayPattern = Pattern.compile("^\\s*(?:/\\*.*?\\*/)?\\s*(\\w+)\\s*\\[([0-9]*)]\\s*$");

    private static final CTypes INSTANCE = new CTypes();

    public CTypes() {
    }

    @Override
    public boolean supportsGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetTimeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetTagType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetUndefinedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetType(InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetParamRef(ParameterReference expr, InferredType typeOrNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetTimeExpr(TimeValue time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVariableDeclaration(TypeParameterizedReactor tpr, InferredType type, String variableName, boolean initializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // note that this is moved out by #544
    public static String cMacroName(TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CTypes getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CTypes generateParametersIn(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
