package org.lflang.generator.python;

import java.util.regex.Pattern;
import org.lflang.InferredType;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.c.CTypes;
import org.lflang.lf.ParameterReference;

/**
 * Python-specific type information.
 *
 * @ingroup Generator
 */
public class PythonTypes extends CTypes {

    // Regular expression pattern for pointer types. The star at the end has to be visible.
    static final Pattern pointerPatternVariable = Pattern.compile("^\\s*+(\\w+)\\s*\\*\\s*$");

    private static final PythonTypes INSTANCE = new PythonTypes();

    @Override
    public String getTargetUndefinedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPythonType(InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetParamRef(ParameterReference expr, InferredType typeOrNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PythonTypes getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PythonTypes generateParametersIn(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
