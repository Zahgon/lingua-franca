package org.lflang.generator.python;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.ParameterInstance;
import org.lflang.lf.Parameter;
import org.lflang.lf.ReactorDecl;

/**
 * Generate Python code for parameters.
 *
 * @ingroup Generator
 */
public class PythonParameterGenerator {

    public static String generatePythonInstantiations(ReactorDecl decl, PythonTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonGetters(ReactorDecl decl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a list of all parameters of reactor 'decl'.
     *
     * @param decl The reactor declaration
     * @return The list of all parameters of 'decl'
     */
    private static List<Parameter> getAllParameters(ReactorDecl decl) {
        // Deduplicate parameters by name, keeping the most-derived class's override.
        // ASTUtils.allParameters() returns base class parameters first, so later puts
        // (from derived classes) overwrite earlier ones.
        var unique = new LinkedHashMap<String, Parameter>();
        for (Parameter p : ASTUtils.allParameters(ASTUtils.toDefinition(decl))) {
            unique.put(p.getName(), p);
        }
        return new ArrayList<>(unique.values());
    }

    /**
     * Create a Python list for parameter initialization in target code.
     *
     * @param p The parameter to create initializers for
     * @return Initialization code
     */
    private static String generatePythonInitializer(Parameter p) {
        return PythonTypes.getInstance().getTargetInitializer(p.getInit(), p.getType());
    }

    public static String generatePythonInitializer(ParameterInstance p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
