package org.lflang.generator.c;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.lflang.FileConfig;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.target.property.AuthProperty;
import org.lflang.target.property.BuildTypeProperty;
import org.lflang.target.property.CmakeIncludeProperty;
import org.lflang.target.property.CmakeInitIncludeProperty;
import org.lflang.target.property.CommunicationModeProperty;
import org.lflang.target.property.CompileDefinitionsProperty;
import org.lflang.target.property.CompilerProperty;
import org.lflang.target.property.PlatformProperty;
import org.lflang.target.property.PlatformProperty.Option;
import org.lflang.target.property.ProtobufsProperty;
import org.lflang.target.property.SingleThreadedProperty;
import org.lflang.target.property.TracePluginProperty;
import org.lflang.target.property.WorkersProperty;
import org.lflang.target.property.type.PlatformType.Platform;
import org.lflang.util.FileUtil;

/**
 * A helper class that generates a CMakefile that can be used to compile the generated C code.
 *
 * <p>Adapted from @see org.lflang.generator.CppCmakeGenerator.kt
 *
 * @author Soroush Bateni
 * @author Peter Donovan
 * @ingroup Generator
 */
public class CCmakeGenerator {

    private static final String DEFAULT_INSTALL_CODE = """
            install(
                TARGETS ${LF_MAIN_TARGET}
                RUNTIME DESTINATION ${CMAKE_INSTALL_BINDIR}
            )
        """;

    public static final String MIN_CMAKE_VERSION = "3.19";

    private final FileConfig fileConfig;

    private final List<String> additionalSources;

    private SetUpMainTarget setUpMainTarget;

    private final String installCode;

    public CCmakeGenerator(FileConfig fileConfig, List<String> additionalSources) {
        this.fileConfig = fileConfig;
        this.additionalSources = additionalSources;
        this.setUpMainTarget = CCmakeGenerator::setUpMainTarget;
        this.installCode = DEFAULT_INSTALL_CODE;
    }

    public CCmakeGenerator(FileConfig fileConfig, List<String> additionalSources, SetUpMainTarget setUpMainTarget, String installCode) {
        this.fileConfig = fileConfig;
        this.additionalSources = additionalSources;
        this.setUpMainTarget = setUpMainTarget;
        this.installCode = installCode;
    }

    public void setCmakeGenerator(SetUpMainTarget setUpMainTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CodeBuilder generateCMakeCode(List<String> sources, boolean CppMode, boolean hasMain, String cMakeExtras, LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert a CMake list of paths (semicolon-separated) into an absolute-path list.
     *
     * <p>Relative paths are resolved against the directory of the top-level LF file.
     */
    private String absolutizeCmakePathList(String cmakePathList) {
        var parts = cmakePathList.split(";");
        var out = new ArrayList<String>(parts.length);
        for (var part : parts) {
            var p = part.trim();
            if (p.isEmpty())
                continue;
            // Leave CMake-style variables and "~" untouched.
            if (p.contains("$") || p.startsWith("~")) {
                out.add(p);
                continue;
            }
            try {
                var path = Paths.get(p);
                if (!path.isAbsolute()) {
                    path = fileConfig.srcPath.resolve(path).normalize().toAbsolutePath();
                }
                out.add(FileUtil.toUnixString(path));
            } catch (Exception e) {
                // If it's not a valid OS path, don't rewrite it.
                out.add(p);
            }
        }
        return String.join(";", out);
    }

    /**
     * Provide a strategy for configuring the main target of the CMake build.
     */
    public interface SetUpMainTarget {

        // Implementation note: This indirection is necessary because the Python
        // target produces a shared object file, not an executable.
        String getCmakeCode(boolean hasMain, String executableName, Stream<String> cSources);
    }

    /**
     * Generate the C-target-specific code for configuring the executable produced by the build.
     */
    private static String setUpMainTarget(boolean hasMain, String executableName, Stream<String> cSources) {
        var code = new CodeBuilder();
        code.pr("add_subdirectory(core)");
        code.newLine();
        code.pr("set(LF_MAIN_TARGET " + executableName + ")");
        code.newLine();
        if (hasMain) {
            code.pr("# Declare a new executable target and list all its sources");
            code.pr("add_executable(");
        } else {
            code.pr("# Declare a new library target and list all its sources");
            code.pr("add_library(");
        }
        code.indent();
        code.pr("${LF_MAIN_TARGET}");
        cSources.forEach(code::pr);
        code.unindent();
        code.pr(")");
        code.newLine();
        return code.toString();
    }

    private static String setUpMainTargetZephyr(boolean hasMain, String executableName, Stream<String> cSources) {
        var code = new CodeBuilder();
        code.pr("add_subdirectory(core)");
        code.newLine();
        if (hasMain) {
            code.pr("# Declare a new executable target and list all its sources");
            code.pr("set(LF_MAIN_TARGET app)");
            code.pr("target_sources(");
        } else {
            code.pr("# Declare a new library target and list all its sources");
            code.pr("set(LF_MAIN_TARGET" + executableName + ")");
            code.pr("add_library(");
        }
        code.indent();
        code.pr("${LF_MAIN_TARGET}");
        if (hasMain) {
            code.pr("PRIVATE");
        }
        cSources.forEach(code::pr);
        code.unindent();
        code.pr(")");
        code.newLine();
        return code.toString();
    }

    private static String setUpMainTargetRp2040(boolean hasMain, String executableName, Stream<String> cSources) {
        var code = new CodeBuilder();
        // initialize sdk
        code.pr("pico_sdk_init()");
        code.newLine();
        code.pr("add_subdirectory(core)");
        code.pr("target_link_libraries(reactor-c PUBLIC pico_stdlib)");
        code.pr("target_link_libraries(reactor-c PUBLIC pico_multicore)");
        code.pr("target_link_libraries(reactor-c PUBLIC pico_sync)");
        code.newLine();
        code.pr("set(LF_MAIN_TARGET " + executableName + ")");
        if (hasMain) {
            code.pr("# Declare a new executable target and list all its sources");
            code.pr("add_executable(");
        } else {
            code.pr("# Declare a new library target and list all its sources");
            code.pr("add_library(");
        }
        code.indent();
        code.pr("${LF_MAIN_TARGET}");
        cSources.forEach(code::pr);
        code.unindent();
        code.pr(")");
        code.newLine();
        code.pr("pico_add_extra_outputs(${LF_MAIN_TARGET})");
        code.newLine();
        return code.toString();
    }

    private static String setUpMainTargetFlexPRET(boolean hasMain, String executableName, Stream<String> cSources) {
        var code = new CodeBuilder();
        code.pr("add_subdirectory(core)");
        code.newLine();
        code.pr("# Add FlexPRET's out-of-tree SDK");
        code.pr("add_subdirectory($ENV{FP_SDK_PATH} BINARY_DIR)");
        code.newLine();
        code.pr("set(LF_MAIN_TARGET " + executableName + ")");
        code.newLine();
        if (hasMain) {
            code.pr("# Declare a new executable target and list all its sources");
            code.pr("add_executable(");
        } else {
            code.pr("# Declare a new library target and list all its sources");
            code.pr("add_library(");
        }
        code.indent();
        code.pr("${LF_MAIN_TARGET}");
        cSources.forEach(code::pr);
        code.unindent();
        code.pr(")");
        code.newLine();
        code.pr("target_link_libraries(${LF_MAIN_TARGET} PRIVATE fp-sdk)");
        code.newLine();
        return code.toString();
    }

    private static String setUpMainTargetPatmos(boolean hasMain, String executableName, Stream<String> cSources) {
        var code = new CodeBuilder();
        code.pr("add_subdirectory(core)");
        code.newLine();
        code.pr("set(LF_MAIN_TARGET " + executableName + ")");
        code.newLine();
        if (hasMain) {
            code.pr("# Declare a new executable target and list all its sources");
            code.pr("add_executable(");
        } else {
            code.pr("# Declare a new library target and list all its sources");
            code.pr("add_library(");
        }
        code.indent();
        code.pr("${LF_MAIN_TARGET}");
        cSources.forEach(code::pr);
        code.unindent();
        code.pr(")");
        code.newLine();
        return code.toString();
    }
}
