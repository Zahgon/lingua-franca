package org.lflang.generator.python;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.ParameterInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.ReactorDecl;

/**
 * Generate Python code for reactors.
 *
 * @ingroup Generator
 */
public class PythonReactorGenerator {

    public static String generatePythonClass(ReactorInstance instance, ReactorInstance main, PythonTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonClass(ReactorInstance instance, List<String> instantiatedClasses, ReactorInstance main, PythonTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String generatePythonClassHeader(String className) {
        return String.join("\n", "# Python class for reactor " + className + "", "class _" + className + "(ReactorBase):");
    }

    /**
     * Generate code that instantiates and initializes parameters and state variables for a reactor
     * 'decl'.
     *
     * @param decl The reactor declaration
     * @return The generated code as a StringBuilder
     */
    private static String generatePythonConstructor(ReactorDecl decl, PythonTypes types) {
        CodeBuilder code = new CodeBuilder();
        code.pr("# Constructor");
        code.pr("def __init__(self, **kwargs):");
        code.indent();
        code.pr(PythonParameterGenerator.generatePythonInstantiations(decl, types));
        code.pr(PythonStateGenerator.generatePythonInstantiations(decl));
        return code.toString();
    }

    public static String generateListsToHoldClassInstances(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonClassInstantiations(ReactorInstance instance, ReactorInstance main) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Instantiate a class with className in instance.
     *
     * @param instance The reactor instance to be instantiated
     * @param className The name of the class to instantiate
     */
    private static String generatePythonClassInstantiation(ReactorInstance instance, String className) {
        CodeBuilder code = new CodeBuilder();
        code.pr(PyUtil.reactorRef(instance) + " = _" + className + "(");
        code.indent();
        // Deduplicate parameters by name, keeping the most-derived class's override.
        var deduped = new LinkedHashMap<String, ParameterInstance>();
        for (ParameterInstance param : instance.parameters) {
            deduped.put(param.getName(), param);
        }
        boolean hasBankIndexParameter = false;
        for (ParameterInstance param : deduped.values()) {
            if (param.getName().equals("bank_index")) {
                if (param.getOverride() != null)
                    hasBankIndexParameter = true;
                else
                    // Skip bank_index if it is not explicitly set
                    continue;
            }
            code.pr("_" + param.getName() + "=" + PythonParameterGenerator.generatePythonInitializer(param) + ",");
        }
        if (!hasBankIndexParameter) {
            // Only add bank_index if not explicitly set
            code.pr("_bank_index = " + PyUtil.bankIndex(instance) + ",");
        }
        code.unindent();
        code.pr(")");
        return code.toString();
    }
}
