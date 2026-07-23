package org.lflang.generator.c;

import java.util.List;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.lf.Mode;
import org.lflang.lf.Reactor;

/**
 * Generates C code to support modal models.
 *
 * @author Edward A. Lee
 * @author Alexander Schulz-Rosengarten
 * @author Hou Seng Wong
 * @ingroup Generator
 */
public class CModesGenerator {

    public static void generateDeclarations(Reactor reactor, CodeBuilder body, CodeBuilder constructorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateModeStructure(ReactorInstance instance, CodeBuilder code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateStateResetStructure(ReactorInstance instance, String modeRef, String selfRef, String varName, String source, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
