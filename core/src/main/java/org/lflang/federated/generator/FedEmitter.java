package org.lflang.federated.generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.lflang.MessageReporter;
import org.lflang.federated.launcher.RtiConfig;
import org.lflang.generator.CodeMap;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.lf.Reactor;

/**
 * Helper class to generate code for federates.
 *
 * @ingroup Federated
 */
public class FedEmitter {

    private final FederationFileConfig fileConfig;

    private final Reactor originalMainReactor;

    private final MessageReporter messageReporter;

    private final RtiConfig rtiConfig;

    public FedEmitter(FederationFileConfig fileConfig, Reactor originalMainReactor, MessageReporter messageReporter, RtiConfig rtiConfig) {
        this.fileConfig = fileConfig;
        this.originalMainReactor = originalMainReactor;
        this.messageReporter = messageReporter;
        this.rtiConfig = rtiConfig;
    }

    Map<Path, CodeMap> generateFederate(LFGeneratorContext context, FederateInstance federate, List<String> federateNames) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path lfFilePath(FederationFileConfig fileConfig, FederateInstance federate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
