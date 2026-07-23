package org.lflang.generator.c;

import static org.lflang.ast.ASTUtils.allMethods;
import org.lflang.InferredType;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.lf.Method;
import org.lflang.lf.Reactor;
import org.lflang.util.StringUtil;

/**
 * Collection of functions to generate C code to declare methods.
 *
 * @author Edward A. Lee
 * @ingroup Generator
 */
public class CMethodGenerator {

    public static void generateMacrosForMethods(TypeParameterizedReactor tpr, CodeBuilder body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateMacroUndefsForMethods(Reactor reactor, CodeBuilder body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateMethod(Method method, TypeParameterizedReactor tpr, CTypes types, boolean suppressLineDirectives) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateMethods(TypeParameterizedReactor tpr, CodeBuilder code, CTypes types, boolean suppressLineDirectives) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void signatures(TypeParameterizedReactor tpr, CodeBuilder body, CTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the function name for specified method of the specified reactor.
     *
     * @param tpr The reactor
     * @param method The method.
     * @return The function name for the method.
     */
    private static String methodFunctionName(TypeParameterizedReactor tpr, Method method) {
        return CUtil.getName(tpr) + "_method_" + method.getName();
    }

    public static String generateMethodSignature(Method method, TypeParameterizedReactor tpr, CTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
