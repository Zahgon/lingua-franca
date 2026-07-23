package org.lflang.federated.extensions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import org.lflang.InferredType;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.generator.FederateInstance;
import org.lflang.federated.generator.FederationFileConfig;
import org.lflang.federated.launcher.RtiConfig;
import org.lflang.federated.serialization.FedROS2CPPSerialization;
import org.lflang.federated.serialization.SupportedSerializers;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.c.CTypes;
import org.lflang.generator.c.CUtil;
import org.lflang.lf.Action;
import org.lflang.lf.Expression;
import org.lflang.lf.Input;
import org.lflang.lf.ParameterReference;
import org.lflang.target.property.AuthProperty;
import org.lflang.target.property.ClockSyncModeProperty;
import org.lflang.target.property.ClockSyncOptionsProperty;
import org.lflang.target.property.ClockSyncOptionsProperty.ClockSyncOptions;
import org.lflang.target.property.CmakeIncludeProperty;
import org.lflang.target.property.CommunicationModeProperty;
import org.lflang.target.property.CompileDefinitionsProperty;
import org.lflang.target.property.CoordinationOptionsProperty;
import org.lflang.target.property.CoordinationProperty;
import org.lflang.target.property.type.ClockSyncModeType.ClockSyncMode;

/**
 * Utility class for the C extension.
 *
 * @author Soroush Bateni
 * @ingroup Federated
 */
public class CExtensionUtils {

    // Regular expression pattern for shared_ptr types.
    static final Pattern sharedPointerVariable = Pattern.compile("^(/\\*.*?\\*/)?std::shared_ptr<(?<type>((/\\*.*?\\*/)?(\\S+))+)>$");

    public static String initializeTriggersForNetworkActions(FederateInstance federate, ReactorInstance main) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String stpStructs(FederateInstance federate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String createPortStatusFieldForInput(Input input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getNetworkDelayLiteral(Expression delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isSharedPtrType(InferredType type, CTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void handleCompileDefinitions(FederateInstance federate, List<String> federateNames, RtiConfig rtiConfig, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void handleAdvanceMessageInterval(FederateInstance federate) {
        var advanceMessageInterval = federate.targetConfig.get(CoordinationOptionsProperty.INSTANCE).advanceMessageInterval;
        if (advanceMessageInterval != null) {
            federate.targetConfig.get(CompileDefinitionsProperty.INSTANCE).put("ADVANCE_MESSAGE_INTERVAL", String.valueOf(advanceMessageInterval.toNanoSeconds()));
        }
    }

    static boolean clockSyncIsOn(FederateInstance federate, RtiConfig rtiConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void initializeClockSynchronization(FederateInstance federate, RtiConfig rtiConfig, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addClockSyncCompileDefinitions(FederateInstance federate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addDisableClockSyncCompileDefinitions(FederateInstance federate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateCMakeInclude(FederateInstance federate, FederationFileConfig fileConfig) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateFederateNeighborStructure(FederateInstance federate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String surroundWithIfElseFederated(String insideIf, String insideElse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String surroundWithIfFederated(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String surroundWithIfElseFederatedCentralized(String insideIf, String insideElse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String surroundWithIfFederatedCentralized(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String surroundWithIfFederatedDecentralized(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateSerializationIncludes(FederateInstance federate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateSerializationCMakeExtension(FederateInstance federate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
