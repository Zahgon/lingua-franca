package org.lflang.generator.python;

import java.util.stream.Collectors;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Method;
import org.lflang.lf.MethodArgument;
import org.lflang.lf.Reactor;

/**
 * Collection of functions to generate Python code to declare methods.
 *
 * @author Soroush Bateni
 * @ingroup Generator
 */
public class PythonMethodGenerator {

    public static String generateMethod(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateMethods(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate a list of arguments for `method` delimited with ', '.
     */
    private static String generateMethodArgumentList(Method method) {
        return String.join(", ", method.getArguments().stream().map(MethodArgument::getName).collect(Collectors.toList()));
    }
}
