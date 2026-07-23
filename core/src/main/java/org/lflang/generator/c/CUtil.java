package org.lflang.generator.c;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.lflang.FileConfig;
import org.lflang.InferredType;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.ActionInstance;
import org.lflang.generator.GeneratorCommandFactory;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.generator.PortInstance;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.TriggerInstance;
import org.lflang.lf.Parameter;
import org.lflang.lf.Port;
import org.lflang.lf.Reactor;
import org.lflang.lf.VarRef;
import org.lflang.lf.Variable;
import org.lflang.lf.WidthTerm;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.BuildCommandsProperty;
import org.lflang.util.FileUtil;
import org.lflang.util.LFCommand;

/**
 * A collection of utilities for C code generation. This class codifies the coding conventions for
 * the C target code generator. I.e., it defines how variables are named and referenced.
 *
 * @author Edward A. Lee
 * @ingroup Generator
 */
public class CUtil {

    /**
     * Suffix that when appended to the name of a federated reactor yields the name of its
     * corresponding RTI executable.
     */
    public static final String RTI_BIN_SUFFIX = "_RTI";

    /**
     * Suffix that when appended to the name of a federated reactor yields the name of its
     * corresponding distribution script.
     */
    public static final String RTI_DISTRIBUTION_SCRIPT_SUFFIX = "_distribute.sh";

    public static final String ENVIRONMENT_VARIABLE_NAME = "environments";

    public static final String NUM_ENVIRONMENT_VARIABLE_NAME = "num_environments";

    //////////////////////////////////////////////////////
    //// Public methods.
    public static String actionRef(ActionInstance instance, String runtimeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String bankIndex(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String bankIndexName(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String channelIndex(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String channelIndexName(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getName(TypeParameterizedReactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String internalIncludeGuard(TypeParameterizedReactor tpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRef(PortInstance port, boolean isNested, boolean includeChannelIndex, String runtimeIndex, String bankIndex, String channelIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRef(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRef(PortInstance port, String runtimeIndex, String bankIndex, String channelIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRefName(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRefName(PortInstance port, String runtimeIndex, String bankIndex, String channelIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRefNested(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRefNested(PortInstance port, String runtimeIndex, String bankIndex, String channelIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRefNestedName(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRefNestedName(PortInstance port, String runtimeIndex, String bankIndex, String channelIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String portRefInReaction(VarRef reference, Integer bankIndex, Integer multiportIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactionRef(ReactionInstance reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactionRef(ReactionInstance reaction, String runtimeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactorRef(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactorRefName(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactorRef(ReactorInstance instance, String runtimeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactorRefNested(ReactorInstance reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactorRefNested(ReactorInstance reactor, String runtimeIndex, String bankIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String runtimeIndex(ReactorInstance reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String selfType(TypeParameterizedReactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String selfType(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String triggerRef(TriggerInstance<? extends Variable> instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String triggerRef(TriggerInstance<? extends Variable> instance, String runtimeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String triggerRefNested(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String triggerRefNested(PortInstance port, String runtimeIndex, String bankIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HashSet<String> allIncludes(TypeParameterizedReactor tpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////
    //// FIXME: Not clear what the strategy is with the following inner interface.
    // The `ReportCommandErrors` interface allows the
    // method runBuildCommand to call a protected
    // method from the CGenerator if that method is passed
    // using a method reference. The method that is passed
    // is then interpreted as a ReportCommandErrors instance.
    // This is a convenient way to factor out part of the
    // internals of the CGenerator while maintaining
    // encapsulation, even though the internals of the CGenerator
    // might seem to be tightly coupled. FIXME: Delete this comment
    /**
     * A `ReportCommandErrors` is a way to analyze command output and report any errors that it
     * describes. FIXME: If the VSCode branch passes code review without significant revision, this
     * mechanism will probably be replaced.
     */
    public interface ReportCommandErrors {

        void report(String errors);
    }

    public static void runBuildCommand(FileConfig fileConfig, TargetConfig targetConfig, GeneratorCommandFactory commandFactory, MessageReporter messageReporter, ReportCommandErrors reportCommandErrors, LFGeneratorContext.Mode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteBinFiles(FileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////
    //// Private functions.
    public static String multiportWidthExpression(Variable variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////
    //// Private methods.
    /**
     * Convert the given commands from strings to their LFCommand representation and return a list of
     * LFCommand.
     *
     * @param commands A list of commands as strings.
     * @param factory A command factory.
     * @param dir The directory in which the commands should be executed.
     * @return The LFCommand representations of the given commands, where `null` is a
     *     placeholder for commands that cannot be executed.
     */
    private static List<LFCommand> getCommands(List<String> commands, GeneratorCommandFactory factory, Path dir) {
        return commands.stream().map(cmd -> List.of(cmd.split("\\s+"))).filter(tokens -> tokens.size() > 0).map(tokens -> factory.createCommand(tokens.get(0), tokens.subList(1, tokens.size()), dir)).collect(Collectors.toList());
    }

    /**
     * Return target code for a parameter reference, which in this case is just the parameter name.
     *
     * @param param The parameter to generate code for.
     * @return Parameter reference in target code.
     */
    private static String getTargetReference(Parameter param) {
        return param.getName();
    }

    /**
     * If the argument is a multiport, return a list of strings describing the width of the port, and
     * otherwise, return null. If the list is empty, then the width is variable (specified as '[]').
     * Otherwise, it is a list of integers and/or parameter references.
     *
     * @param variable The port.
     * @return The width specification for a multiport or null if it is not a multiport.
     */
    private static List<String> multiportWidthTerms(Variable variable) {
        List<String> result = null;
        if (variable instanceof Port) {
            if (((Port) variable).getWidthSpec() != null) {
                result = new ArrayList<>();
                if (!((Port) variable).getWidthSpec().isOfVariableLength()) {
                    for (WidthTerm term : ((Port) variable).getWidthSpec().getTerms()) {
                        if (term.getParameter() != null) {
                            result.add("self->" + getTargetReference(term.getParameter()));
                        } else {
                            result.add(String.valueOf(term.getWidth()));
                        }
                    }
                }
            }
        }
        return result;
    }

    public static boolean isTokenType(InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFixedSizeArrayType(InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int fixedSizeArrayTypeLength(InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateWidthVariable(String var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String rootType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getShortenedName(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getEnvironmentStruct(CEnclaveInstance inst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getEnvironmentStructPtr(ReactorInstance inst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
