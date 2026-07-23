package org.lflang.generator.c;

import java.nio.file.Path;
import java.util.HashMap;
import org.lflang.generator.CodeBuilder;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.CompileDefinitionsProperty;
import org.lflang.target.property.FedSetupProperty;
import org.lflang.target.property.LoggingProperty;
import org.lflang.target.property.PlatformProperty;
import org.lflang.target.property.SingleThreadedProperty;
import org.lflang.target.property.TracingProperty;
import org.lflang.target.property.type.PlatformType.Platform;
import org.lflang.util.StringUtil;

/**
 * Generates code for preambles for the C and CCpp target. This includes `#include` and `#define`
 * directives at the top of each generated ".c" file.
 *
 * @author Edward A. Lee
 * @author Marten Lohstroh
 * @author Mehrdad Niknami
 * @author Christian Menard
 * @author Matt Weber
 * @author Soroush Bateni
 * @author Alexander Schulz-Rosengarten
 * @author Hou Seng Wong
 * @author Peter Donovan
 * @author Anirudh Rengarajan
 * @ingroup Generator
 */
public class CPreambleGenerator {

    public static boolean arduinoBased(TargetConfig targetConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateIncludeStatements(TargetConfig targetConfig, boolean cppMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateDefineDirectives(TargetConfig targetConfig, Path srcGenPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
