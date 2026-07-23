package org.lflang.federated.extensions;

import static org.lflang.util.StringUtil.addDoubleQuotes;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.lflang.InferredType;
import org.lflang.MessageReporter;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.generator.FedASTUtils;
import org.lflang.federated.generator.FedConnectionInstance;
import org.lflang.federated.generator.FederateInstance;
import org.lflang.federated.generator.FederationFileConfig;
import org.lflang.federated.launcher.RtiConfig;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.ts.TSTypes;
import org.lflang.lf.Action;
import org.lflang.lf.Expression;
import org.lflang.lf.Instantiation;
import org.lflang.lf.LfFactory;
import org.lflang.lf.Output;
import org.lflang.lf.Reactor;
import org.lflang.lf.VarRef;
import org.lflang.lf.Variable;
import org.lflang.target.property.CoordinationOptionsProperty;
import org.lflang.target.property.CoordinationProperty;
import org.lflang.target.property.type.CoordinationModeType.CoordinationMode;

/**
 * An extension class to the TSGenerator that enables certain federated functionalities.
 *
 * @ingroup Federated
 */
public class TSExtension implements FedTargetExtension {

    @Override
    public void initializeTargetConfig(LFGeneratorContext context, List<String> federateNames, FederateInstance federate, FederationFileConfig fileConfig, MessageReporter messageReporter, RtiConfig rtiConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generateNetworkReceiverBody(Action action, VarRef sendingPort, VarRef receivingPort, FedConnectionInstance connection, InferredType type, CoordinationMode coordinationMode, MessageReporter messageReporter) {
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

    private String getNetworkDelayLiteral(Expression e) {
        var cLiteral = CExtensionUtils.getNetworkDelayLiteral(e);
        return cLiteral.equals("NEVER") ? "undefined" : "TimeValue.nsec(" + cLiteral + ")";
    }

    @Override
    public String generatePortAbsentReactionBody(VarRef srcOutputPort, FedConnectionInstance connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getNetworkBufferType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generatePreamble(FederateInstance federate, FederationFileConfig fileConfig, RtiConfig rtiConfig, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TimeValue getMinOutputDelay(FederateInstance federate, MessageReporter messageReporter) {
        if (federate.targetConfig.get(CoordinationProperty.INSTANCE) == CoordinationMode.CENTRALIZED) {
            // If this program uses centralized coordination then check
            // for outputs that depend on physical actions so that null messages can be
            // sent to the RTI.
            var federateClass = ASTUtils.toDefinition(federate.instantiation.getReactorClass());
            var main = new ReactorInstance(FedASTUtils.findFederatedReactor(federate.instantiation.eResource()), messageReporter, 1);
            var instance = new ReactorInstance(federateClass, main, messageReporter);
            var outputDelayMap = federate.findOutputsConnectedToPhysicalActions(instance);
            var minOutputDelay = TimeValue.MAX_VALUE;
            Output outputFound = null;
            for (Output output : outputDelayMap.keySet()) {
                var outputDelay = outputDelayMap.get(output);
                if (outputDelay.isEarlierThan(minOutputDelay)) {
                    minOutputDelay = outputDelay;
                    outputFound = output;
                }
            }
            if (minOutputDelay != TimeValue.MAX_VALUE) {
                // Unless silenced, issue a warning.
                if (federate.targetConfig.get(CoordinationOptionsProperty.INSTANCE).advanceMessageInterval == null) {
                    String message = String.join("\n", "Found a path from a physical action to output for reactor " + addDoubleQuotes(instance.getName()) + ". ", "The amount of delay is " + minOutputDelay + ".", "With centralized coordination, this can result in a large number of messages to" + " the RTI.", "Consider refactoring the code so that the output does not depend on the physical" + " action,", "or consider using decentralized coordination. To silence this warning, set the" + " target", "parameter coordination-options with a value like {advance-message-interval: 10" + " msec}");
                    messageReporter.at(outputFound).warning(message);
                }
                return minOutputDelay;
            }
        }
        return null;
    }

    private List<String> getUpstreamConnectionDelays(FederateInstance federate) {
        List<String> candidates = new ArrayList<>();
        if (!federate.dependsOn.keySet().isEmpty()) {
            for (FederateInstance upstreamFederate : federate.dependsOn.keySet()) {
                StringBuilder element = new StringBuilder("[");
                var delays = federate.dependsOn.get(upstreamFederate);
                int cnt = 0;
                if (delays != null) {
                    for (Expression delay : delays) {
                        if (delay == null) {
                            element.append("TimeValue.never()");
                        } else {
                            element.append(getNetworkDelayLiteral(delay));
                        }
                        cnt++;
                        if (cnt != delays.size()) {
                            element.append(", ");
                        }
                    }
                } else {
                    element.append("TimeValue.never()");
                }
                element.append("]");
                candidates.add(element.toString());
            }
        }
        return candidates;
    }
}
