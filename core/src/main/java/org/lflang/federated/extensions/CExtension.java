package org.lflang.federated.extensions;

import static org.lflang.util.StringUtil.addDoubleQuotes;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.lflang.AttributeUtils;
import org.lflang.InferredType;
import org.lflang.MessageReporter;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.generator.FedASTUtils;
import org.lflang.federated.generator.FedConnectionInstance;
import org.lflang.federated.generator.FederateInstance;
import org.lflang.federated.generator.FederationFileConfig;
import org.lflang.federated.launcher.RtiConfig;
import org.lflang.federated.serialization.FedROS2CPPSerialization;
import org.lflang.generator.ActionInstance;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.c.CTypes;
import org.lflang.generator.c.CUtil;
import org.lflang.lf.Action;
import org.lflang.lf.Instantiation;
import org.lflang.lf.LfFactory;
import org.lflang.lf.Output;
import org.lflang.lf.Port;
import org.lflang.lf.Reactor;
import org.lflang.lf.VarRef;
import org.lflang.lf.impl.CodeExprImpl;
import org.lflang.target.Target;
import org.lflang.target.property.ClockSyncOptionsProperty;
import org.lflang.target.property.CoordinationOptionsProperty;
import org.lflang.target.property.CoordinationProperty;
import org.lflang.target.property.DNETProperty;
import org.lflang.target.property.FedSetupProperty;
import org.lflang.target.property.KeepaliveProperty;
import org.lflang.target.property.SingleThreadedProperty;
import org.lflang.target.property.type.CoordinationModeType.CoordinationMode;

/**
 * An extension class to the CGenerator that enables certain federated functionalities.
 *
 * @author Soroush Bateni
 * @author Hou Seng Wong
 * @author Billy Bao
 * @ingroup Federated
 */
public class CExtension implements FedTargetExtension {

    @Override
    public void initializeTargetConfig(LFGeneratorContext context, List<String> federateNames, FederateInstance federate, FederationFileConfig fileConfig, MessageReporter messageReporter, RtiConfig rtiConfig) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateCMakeInclude(FederateInstance federate, FederationFileConfig fileConfig) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String generateNetworkReceiverBody(Action action, VarRef sendingPort, VarRef receivingPort, FedConnectionInstance connection, InferredType type, CoordinationMode coordinationMode, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void deserialize(Action action, VarRef receivingPort, FedConnectionInstance connection, InferredType type, String receiveRef, CodeBuilder result, MessageReporter messageReporter) {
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

    public String generateNetworkSenderBody(VarRef sendingPort, VarRef receivingPort, FedConnectionInstance connection, InferredType type, CoordinationMode coordinationMode, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void serializeAndSend(FedConnectionInstance connection, InferredType type, String sendRef, CodeBuilder result, String sendingFunction, String commonArgs, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String generatePortAbsentReactionBody(VarRef srcOutputPort, FedConnectionInstance connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNetworkBufferType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writePreambleFile(FederateInstance federate, FederationFileConfig fileConfig, RtiConfig rtiConfig, MessageReporter messageReporter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generatePreamble(FederateInstance federate, FederationFileConfig fileConfig, RtiConfig rtiConfig, MessageReporter messageReporter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String makePreamble(FederateInstance federate, RtiConfig rtiConfig, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateSerializationIncludes(FederateInstance federate, FederationFileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a function that initializes necessary triggers for federated execution, which are the
     * triggers for control reactions and references to all network actions (which are triggered upon
     * receiving network messages).
     *
     * @param federate The federate to initialize triggers for.
     * @param messageReporter Used to report errors.
     * @return The generated code for the macro.
     */
    private String generateInitializeTriggers(FederateInstance federate, MessageReporter messageReporter) {
        CodeBuilder code = new CodeBuilder();
        // Temporarily change the original federate reactor's name in the AST to
        // the federate's name so that trigger references are accurate.
        var federatedReactor = FedASTUtils.findFederatedReactor(federate.instantiation.eResource());
        var oldFederatedReactorName = federatedReactor.getName();
        federatedReactor.setName(federate.name);
        var main = new ReactorInstance(federatedReactor, messageReporter, -1);
        var initializeTriggersForNetworkActions = CExtensionUtils.initializeTriggersForNetworkActions(federate, main);
        if (!initializeTriggersForNetworkActions.isBlank())
            code.pr(initializeTriggersForNetworkActions);
        code.pr("staa_initialization(); \\");
        federatedReactor.setName(oldFederatedReactorName);
        return """
            #define initialize_triggers_for_federate() \\
            do { \\
            %s
            } \\
            while (0)
            """.formatted((code.getCode().isBlank() ? "\\" : code.getCode()).indent(4).stripTrailing());
    }

    /**
     * Generate code for an executed preamble.
     */
    private String generateExecutablePreamble(FederateInstance federate, RtiConfig rtiConfig, MessageReporter messageReporter) {
        CodeBuilder code = new CodeBuilder();
        code.pr(generateCodeForPhysicalActions(federate, messageReporter));
        code.pr(generateCodeToInitializeFederate(federate, rtiConfig, messageReporter));
        return """
            void _lf_executable_preamble(environment_t* env) {
            %s
            }
            """.formatted(code.toString().indent(4).stripTrailing());
    }

    /**
     * Generate code for an executed preamble.
     */
    private String generateSTAAInitialization(FederateInstance federate) {
        CodeBuilder code = new CodeBuilder();
        code.pr(CExtensionUtils.surroundWithIfFederatedDecentralized(CExtensionUtils.stpStructs(federate)));
        return """
            void staa_initialization() {
            %s
            }
            """.formatted(code.toString().indent(4).stripTrailing());
    }

    /**
     * Generate code to initialize the `federate`.
     *
     * @param rtiConfig Information about the RTI's deployment.
     * @return The generated code
     */
    private String generateCodeToInitializeFederate(FederateInstance federate, RtiConfig rtiConfig, MessageReporter messageReporter) {
        CodeBuilder code = new CodeBuilder();
        code.pr("// ***** Start initializing the federated execution. */");
        code.pr(String.join("\n", "// Initialize the socket mutexes", "lf_mutex_init(&lf_outbound_net_mutex);", "init_shutdown_mutex();", "lf_cond_init(&lf_port_status_changed, &env->mutex);"));
        // Find the maxwait (A.K.A. STA, the global STP offset) for this federate.
        if (federate.targetConfig.get(CoordinationProperty.INSTANCE) == CoordinationMode.DECENTRALIZED) {
            var reactor = ASTUtils.toDefinition(federate.instantiation.getReactorClass());
            var stpParam = ASTUtils.allParameters(reactor).stream().filter(param -> (param.getName().equalsIgnoreCase("STP_offset") || param.getName().equalsIgnoreCase("STA")) && (param.getType() == null || param.getType().isTime())).findFirst();
            if (stpParam.isPresent()) {
                var globalSTP = ASTUtils.initialValue(stpParam.get(), List.of(federate.instantiation));
                var globalSTPTV = ASTUtils.getLiteralTimeValue(globalSTP);
                if (globalSTPTV != null)
                    code.pr("lf_set_stp_offset(" + CTypes.getInstance().getTargetTimeExpr(globalSTPTV) + ");");
                else if (globalSTP instanceof CodeExprImpl)
                    code.pr("lf_set_stp_offset(" + ((CodeExprImpl) globalSTP).getCode().getBody() + ");");
                else
                    messageReporter.at(stpParam.get().eContainer()).error("Invalid STA offset");
            } else {
                // Check for an annotation on the federate instantiation.
                var maxwait = AttributeUtils.getMaxWait(federate.instantiation);
                if (maxwait != TimeValue.ZERO) {
                    code.pr("lf_set_stp_offset(" + CTypes.getInstance().getTargetTimeExpr(maxwait) + ");");
                }
            }
        }
        // Set indicator variables that specify whether the federate has
        // upstream logical connections.
        if (!federate.dependsOn.isEmpty()) {
            code.pr("_fed.has_upstream  = true;");
        }
        if (!federate.sendsTo.isEmpty()) {
            code.pr("_fed.has_downstream = true;");
        }
        // Set global variable identifying the federate.
        code.pr("_lf_my_fed_id = " + federate.id + ";");
        // We keep separate record for incoming and outgoing p2p connections to allow incoming traffic
        // to be processed in a separate
        // thread without requiring a mutex lock.
        var numberOfInboundConnections = federate.inboundP2PConnections.size();
        var numberOfOutboundConnections = federate.outboundP2PConnections.size();
        code.pr(String.join("\n", "_fed.number_of_inbound_p2p_connections = " + numberOfInboundConnections + ";", "_fed.number_of_outbound_p2p_connections = " + numberOfOutboundConnections + ";"));
        code.pr(String.join("\n", "// Initialize the array of network abstractions for incoming connections to -1.", "for (int i = 0; i < NUMBER_OF_FEDERATES; i++) {", "    _fed.net_for_inbound_p2p_connections[i] = NULL;", "}"));
        code.pr(String.join("\n", "// Initialize the array of network abstractions for outgoing connections to -1.", "for (int i = 0; i < NUMBER_OF_FEDERATES; i++) {", "    _fed.net_for_outbound_p2p_connections[i] = NULL;", "}"));
        var clockSyncOptions = federate.targetConfig.getOrDefault(ClockSyncOptionsProperty.INSTANCE);
        // If a test clock offset has been specified, insert code to set it here.
        if (clockSyncOptions.testOffset != null) {
            code.pr("clock_sync_set_constant_bias((1 + " + federate.id + ") * " + clockSyncOptions.testOffset.toNanoSeconds() + "LL);");
        }
        code.pr(String.join("\n", "// Connect to the RTI. This sets _fed.net_to_RTI and _lf_rti_socket_UDP.", "lf_connect_to_rti(" + addDoubleQuotes(rtiConfig.getHost()) + ", " + rtiConfig.getPort() + ");"));
        // Disable clock synchronization for the federate if it resides on the same host as the RTI,
        // unless that is overridden with the clock-sync-options target property.
        if (CExtensionUtils.clockSyncIsOn(federate, rtiConfig)) {
            code.pr("synchronize_initial_physical_clock_with_rti(_fed.net_to_RTI);");
        }
        if (numberOfInboundConnections > 0) {
            code.pr(String.join("\n", "// Create a server to listen to other federates.", "// If a port is specified by the user, that will be used", "// as the only possibility for the server. If not, the port", "// will be selected by the OS (by specifying port 0).", "lf_create_server(" + federate.port + ");", "// Connect to remote federates for each physical connection or decentralized" + " connection.", "// This is done in a separate thread because this thread will call", "// lf_connect_to_federate for each outbound connection at the same", "// time that the new thread is listening for such connections for inbound", "// connections. The thread will live until all connections have been established.", "lf_thread_create(&_fed.inbound_p2p_handling_thread_id," + " lf_handle_p2p_connections_from_federates, env);"));
        }
        for (FederateInstance remoteFederate : federate.outboundP2PConnections) {
            code.pr("lf_connect_to_federate(" + remoteFederate.id + ");");
        }
        return code.getCode();
    }

    /**
     * Generate code to handle physical actions in the `federate`.
     *
     * @param messageReporter Used to report errors.
     * @return Generated code.
     */
    private String generateCodeForPhysicalActions(FederateInstance federate, MessageReporter messageReporter) {
        CodeBuilder code = new CodeBuilder();
        var coordinationMode = federate.targetConfig.get(CoordinationProperty.INSTANCE);
        var coordinationOptions = federate.targetConfig.get(CoordinationOptionsProperty.INSTANCE);
        if (coordinationMode.equals(CoordinationMode.CENTRALIZED)) {
            // If this program uses centralized coordination then check
            // for outputs that depend on physical actions so that null messages can be
            // sent to the RTI.
            var main = new ReactorInstance(FedASTUtils.findFederatedReactor(federate.instantiation.eResource()), messageReporter, 1);
            // Use the instantiation to create a new ReactorInstance so that it gets the parameters of the
            // original.
            var instance = new ReactorInstance(federate.instantiation, main, messageReporter, -1, List.of());
            var outputDelayMap = federate.findOutputsConnectedToPhysicalActions(instance);
            var minDelay = TimeValue.MAX_VALUE;
            Output outputFound = null;
            for (Output output : outputDelayMap.keySet()) {
                var outputDelay = outputDelayMap.get(output);
                if (outputDelay.isEarlierThan(minDelay)) {
                    minDelay = outputDelay;
                    outputFound = output;
                }
            }
            if (federate.targetConfig.getOrDefault(DNETProperty.INSTANCE)) {
                ActionInstance found = federate.findPhysicalAction(instance);
                if (found != null) {
                    String warning = String.join("\n", "Found a physical action inside the federate " + addDoubleQuotes(instance.getName()), "and a signal downstream next event tag (DNET) will be used.", "The signal DNET may increase the lag, the time difference between ", "the time this physical action is scheduled and the time it is executed, ", "specifically when this federate has multiple upstream reactors.", "Consider disabling the signal DNET with a property {DNET: false}.");
                    messageReporter.at(found.getDefinition()).warning(warning);
                }
            }
            if (minDelay != TimeValue.MAX_VALUE) {
                // Unless silenced, issue a warning.
                if (coordinationOptions.advanceMessageInterval == null) {
                    String message = String.join("\n", "Found a path from a physical action to output for reactor " + addDoubleQuotes(instance.getName()) + ". ", "The amount of delay is " + minDelay + ".", "With centralized coordination, this can result in a large number of messages to" + " the RTI.", "Consider refactoring the code so that the output does not depend on the physical" + " action,", "or consider using decentralized coordination. To silence this warning, set the" + " target", "parameter coordination-options with a value like {advance-message-interval: 10" + " msec}");
                    messageReporter.at(outputFound).warning(message);
                }
                code.pr("_fed.min_delay_from_physical_action_to_federate_output = " + CTypes.getInstance().getTargetTimeExpr(minDelay) + ";");
            }
        }
        return code.getCode();
    }

    private String getPreamblePath(FederateInstance f) {
        return "include" + File.separator + "_" + f.name + "_preamble.h";
    }
}
