package org.lflang.federated.extensions;

import java.io.IOException;
import org.lflang.InferredType;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.generator.FedConnectionInstance;
import org.lflang.federated.generator.FederateInstance;
import org.lflang.federated.generator.FederationFileConfig;
import org.lflang.federated.launcher.RtiConfig;
import org.lflang.federated.serialization.FedCustomPythonSerialization;
import org.lflang.federated.serialization.FedNativePythonSerialization;
import org.lflang.federated.serialization.FedSerialization;
import org.lflang.federated.serialization.SupportedSerializers;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.python.PyUtil;
import org.lflang.lf.Action;
import org.lflang.lf.Instantiation;
import org.lflang.lf.LfFactory;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.VarRef;
import org.lflang.target.property.type.CoordinationModeType.CoordinationMode;

/**
 * An extension class to the PythonGenerator that enables certain federated functionalities.
 *
 * @author Soroush Bateni
 * @ingroup Federated
 */
public class PythonExtension extends CExtension {

    @Override
    protected void generateCMakeInclude(FederateInstance federate, FederationFileConfig fileConfig) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String generateSerializationIncludes(FederateInstance federate, FederationFileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getNetworkBufferType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String outputInitializationBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addSenderIndexParameter(Reactor sender) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void supplySenderIndexParameter(Instantiation inst, int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generateNetworkSenderBody(VarRef sendingPort, VarRef receivingPort, FedConnectionInstance connection, InferredType type, CoordinationMode coordinationMode, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generateNetworkReceiverBody(Action action, VarRef sendingPort, VarRef receivingPort, FedConnectionInstance connection, InferredType type, CoordinationMode coordinationMode, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void deserialize(Action action, VarRef receivingPort, FedConnectionInstance connection, InferredType type, String receiveRef, CodeBuilder result, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void serializeAndSend(FedConnectionInstance connection, InferredType type, String sendRef, CodeBuilder result, String sendingFunction, String commonArgs, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void annotateReaction(Reaction reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generatePreamble(FederateInstance federate, FederationFileConfig fileConfig, RtiConfig rtiConfig, MessageReporter messageReporter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
