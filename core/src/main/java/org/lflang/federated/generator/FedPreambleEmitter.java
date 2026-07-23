package org.lflang.federated.generator;

import static org.lflang.ast.ASTUtils.toText;
import java.io.IOException;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.extensions.FedTargetExtensionFactory;
import org.lflang.federated.launcher.RtiConfig;
import org.lflang.generator.CodeBuilder;
import org.lflang.lf.Model;
import org.lflang.lf.Preamble;

/**
 * Helper class to generate preamble code for a federate.
 *
 * @ingroup Federated
 */
public class FedPreambleEmitter {

    public FedPreambleEmitter() {
    }

    String generatePreamble(FederateInstance federate, FederationFileConfig fileConfig, RtiConfig rtiConfig, MessageReporter messageReporter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
