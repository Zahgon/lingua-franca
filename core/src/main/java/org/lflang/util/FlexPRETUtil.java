package org.lflang.util;

import java.util.Collections;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.generator.GeneratorCommandFactory;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.target.TargetConfig;

/**
 * Utilities for FlexPRET.
 * @ingroup Utilities
 */
public class FlexPRETUtil {

    private LFGeneratorContext context;

    private GeneratorCommandFactory commandFactory;

    private MessageReporter messageReporter;

    public FlexPRETUtil(LFGeneratorContext context, GeneratorCommandFactory commandFactory, MessageReporter messageReporter) {
        this.context = context;
        this.commandFactory = commandFactory;
        this.messageReporter = messageReporter;
    }

    public void flashTarget(FileConfig fileConfig, TargetConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
