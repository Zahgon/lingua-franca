package org.lflang.util;

import java.io.IOException;
import java.util.List;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.generator.GeneratorCommandFactory;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.PlatformProperty;

/**
 * Utilities for Building using Arduino CLI.
 *
 * We take in a Generator Context, Command Factory, and Error Reporter and make subsequent calls
 * to arduino-cli given a FileConfig and TargetConfig.
 *
 * This should be used immediately after CodeGen to compile if the user provides a board type
 * within their LF file. If the user also provides a port with flash enabled, we will also attempt
 * to upload the compiled sketch directly to the board.
 *
 * @ingroup Utilities
 */
public class ArduinoUtil {

    private LFGeneratorContext context;

    private GeneratorCommandFactory commandFactory;

    private MessageReporter messageReporter;

    public ArduinoUtil(LFGeneratorContext context, GeneratorCommandFactory commandFactory, MessageReporter messageReporter) {
        this.context = context;
        this.commandFactory = commandFactory;
        this.messageReporter = messageReporter;
    }

    /**
     * Return true if arduino-cli exists, false otherwise.
     */
    private boolean checkArduinoCLIExists() {
        LFCommand checkCommand = LFCommand.get("arduino-cli", List.of("version"));
        return checkCommand != null && checkCommand.run() == 0;
    }

    /**
     * Generate an LF style command for Arduino compilation based on FQBN
     *
     * @param fileConfig
     * @param targetConfig
     * @return LFCommand to compile an Arduino program given an FQBN.
     * @throws IOException
     */
    private LFCommand arduinoCompileCommand(FileConfig fileConfig, TargetConfig targetConfig) throws IOException {
        if (!checkArduinoCLIExists()) {
            throw new IOException("Must have arduino-cli installed to auto-compile.");
        }
        var srcGenPath = fileConfig.getSrcGenPath();
        String board = targetConfig.get(PlatformProperty.INSTANCE).board().setByUser() ? targetConfig.get(PlatformProperty.INSTANCE).board().value() : "arduino:avr:leonardo";
        String compileDefs = (targetConfig.get(PlatformProperty.INSTANCE).board().value().contains("mbed") ? "" : "-DLF_SINGLE_THREADED") + " -DPLATFORM_ARDUINO" + " -DINITIAL_EVENT_QUEUE_SIZE=10" + " -DINITIAL_REACT_QUEUE_SIZE=10";
        return commandFactory.createCommand("arduino-cli", List.of("compile", "-b", board, "--build-property", "compiler.c.extra_flags=" + compileDefs, "--build-property", "compiler.cpp.extra_flags=" + compileDefs, srcGenPath.toString()), null);
    }

    public void buildArduino(FileConfig fileConfig, TargetConfig targetConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
