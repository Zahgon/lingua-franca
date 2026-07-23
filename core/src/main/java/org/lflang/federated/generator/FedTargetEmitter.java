package org.lflang.federated.generator;

import java.io.IOException;
import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.ast.FormattingUtil;
import org.lflang.federated.extensions.FedTargetExtensionFactory;
import org.lflang.federated.launcher.RtiConfig;
import org.lflang.generator.LFGeneratorContext;

/**
 * Helper class to generate target code for a federate.
 *
 * @ingroup Federated
 */
public class FedTargetEmitter {

    String generateTarget(LFGeneratorContext context, List<String> federateNames, FederateInstance federate, FederationFileConfig fileConfig, MessageReporter messageReporter, RtiConfig rtiConfig) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
