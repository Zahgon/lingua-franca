package org.lflang.generator.c;

import java.util.HashSet;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.ParameterInstance;
import org.lflang.lf.Initializer;
import org.lflang.lf.Parameter;

/**
 * Generates C code to declare and initialize parameters.
 *
 * @author Edward A. Lee
 * @author Soroush Bateni
 * @author Hou Seng Wong
 * @ingroup Generator
 */
public class CParameterGenerator {

    public static String getInitializer(ParameterInstance p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateDeclarations(TypeParameterizedReactor reactor, CTypes types, boolean suppressLineDirectives) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
