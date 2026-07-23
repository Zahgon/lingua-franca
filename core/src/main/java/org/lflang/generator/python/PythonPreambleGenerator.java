package org.lflang.generator.python;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.c.CPreambleGenerator;
import org.lflang.lf.Preamble;
import org.lflang.target.TargetConfig;

/**
 * Generate user-defined preambles and `#define` and `#include` directives for the Python target.
 *
 * @author Edward A. Lee
 * @author Soroush Bateni
 * @author Hou Seng Wong
 * @ingroup Generator
 */
public class PythonPreambleGenerator {

    public static String generatePythonPreambles(List<Preamble> preambles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCDefineDirectives(TargetConfig targetConfig, Path srcGenPath, boolean hasModalReactors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCIncludeStatements(TargetConfig targetConfig, boolean CCppMode, boolean hasModalReactors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
