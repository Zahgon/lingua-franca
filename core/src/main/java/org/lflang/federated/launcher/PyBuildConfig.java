package org.lflang.federated.launcher;

import org.lflang.MessageReporter;
import org.lflang.federated.generator.FederateInstance;
import org.lflang.federated.generator.FederationFileConfig;

/**
 * A build configuration for Python federates.
 *
 * @ingroup Federated
 */
public class PyBuildConfig extends BuildConfig {

    public PyBuildConfig(FederateInstance federate, FederationFileConfig fileConfig, MessageReporter messageReporter) {
        super(federate, fileConfig, messageReporter);
    }

    @Override
    public String localExecuteCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
