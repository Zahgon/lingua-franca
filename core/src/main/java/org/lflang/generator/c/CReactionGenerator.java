package org.lflang.generator.c;

import static org.lflang.generator.c.CUtil.generateWidthVariable;
import static org.lflang.util.StringUtil.addDoubleQuotes;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.lflang.AttributeUtils;
import org.lflang.InferredType;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.extensions.CExtensionUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.lf.Action;
import org.lflang.lf.ActionOrigin;
import org.lflang.lf.BuiltinTriggerRef;
import org.lflang.lf.Code;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.LfFactory;
import org.lflang.lf.Mode;
import org.lflang.lf.ModeTransition;
import org.lflang.lf.Output;
import org.lflang.lf.Port;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.Timer;
import org.lflang.lf.TriggerRef;
import org.lflang.lf.VarRef;
import org.lflang.lf.Variable;
import org.lflang.lf.Watchdog;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.NoSourceMappingProperty;
import org.lflang.util.StringUtil;

/**
 * Generate code for reactions.
 *
 * @ingroup Generator
 */
public class CReactionGenerator {

    protected static String DISABLE_REACTION_INITIALIZATION_MARKER = // FIXME: Such markers should
    "// **** Do not include initialization code in this reaction.";

    // not exist (#1687)
    public static String generateInitializationForReaction(String body, Reaction reaction, TypeParameterizedReactor tpr, int reactionIndex, CTypes types, MessageReporter messageReporter, Instantiation mainDef, boolean requiresTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int maxContainedReactorBankWidth(Instantiation containedReactor, LinkedList<Instantiation> breadcrumbs, int max, Instantiation mainDef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateDelayBody(String ref, String actionName, InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateForwardBody(String outputName, String targetType, String actionName, InferredType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate into the specified string builder the code to initialize local variables for sending
     * data to an input of a contained reactor. This will also, if necessary, generate entries for
     * local struct definitions into the struct argument. These entries point to where the data is
     * stored.
     *
     * @param builder The string builder.
     * @param structs A map from reactor instantiations to a place to write struct fields.
     * @param definition AST node defining the reactor within which this occurs
     * @param input Input of the contained reactor.
     */
    private static void generateVariablesForSendingToContainedReactors(CodeBuilder builder, Map<Instantiation, CodeBuilder> structs, Instantiation definition, Input input, TypeParameterizedReactor container) {
        CodeBuilder structBuilder = structs.get(definition);
        if (structBuilder == null) {
            structBuilder = new CodeBuilder();
            structs.put(definition, structBuilder);
        }
        String inputStructType = CGenerator.variableStructType(input, new TypeParameterizedReactor(definition, container), false);
        String defName = definition.getName();
        String defWidth = generateWidthVariable(defName);
        String inputName = input.getName();
        String inputWidth = generateWidthVariable(inputName);
        if (!ASTUtils.isMultiport(input)) {
            // Contained reactor's input is not a multiport.
            structBuilder.pr(inputStructType + "* " + inputName + ";");
            if (definition.getWidthSpec() != null) {
                // Contained reactor is a bank.
                builder.pr(String.join("\n", "for (int bankIndex = 0; bankIndex < self->_lf_" + defWidth + "; bankIndex++) {", "    " + defName + "[bankIndex]." + inputName + " = &(self->_lf_" + defName + "[bankIndex]." + inputName + ");", "}"));
            } else {
                // Contained reactor is not a bank.
                builder.pr(defName + "." + inputName + " = &(self->_lf_" + defName + "." + inputName + ");");
            }
        } else {
            // Contained reactor's input is a multiport.
            structBuilder.pr(String.join("\n", inputStructType + "** " + inputName + ";", "int " + inputWidth + ";"));
            // If the contained reactor is a bank, then we have to set the
            // pointer for each element of the bank.
            if (definition.getWidthSpec() != null) {
                builder.pr(String.join("\n", "for (int _i = 0; _i < self->_lf_" + defWidth + "; _i++) {", "    " + defName + "[_i]." + inputName + " = self->_lf_" + defName + "[_i]." + inputName + ";", "    " + defName + "[_i]." + inputWidth + " = self->_lf_" + defName + "[_i]." + inputWidth + ";", "}"));
            } else {
                builder.pr(String.join("\n", defName + "." + inputName + " = self->_lf_" + defName + "." + inputName + ";", defName + "." + inputWidth + " = self->_lf_" + defName + "." + inputWidth + ";"));
            }
        }
    }

    /**
     * Generate into the specified string builder the code to initialize local variables for ports in
     * a reaction function from the "self" struct. The port may be an input of the reactor or an
     * output of a contained reactor. The second argument provides, for each contained reactor, a
     * place to write the declaration of the output of that reactor that is triggering reactions.
     *
     * @param builder The place into which to write the code.
     * @param structs A map from reactor instantiations to a place to write struct fields.
     */
    private static void generatePortVariablesInReaction(CodeBuilder builder, Map<Instantiation, CodeBuilder> structs, VarRef port, TypeParameterizedReactor tpr, CTypes types) {
        if (port.getVariable() instanceof Input) {
            builder.pr(generateInputVariablesInReaction((Input) port.getVariable(), tpr, types));
        } else {
            // port is an output of a contained reactor.
            Output output = (Output) port.getVariable();
            String portStructType = CGenerator.variableStructType(output, new TypeParameterizedReactor(port.getContainer(), tpr), false);
            CodeBuilder structBuilder = structs.get(port.getContainer());
            if (structBuilder == null) {
                structBuilder = new CodeBuilder();
                structs.put(port.getContainer(), structBuilder);
            }
            String subName = port.getContainer().getName();
            String reactorWidth = generateWidthVariable(subName);
            String outputName = output.getName();
            String outputWidth = generateWidthVariable(outputName);
            // First define the struct containing the output value and indicator
            // of its presence.
            if (!ASTUtils.isMultiport(output)) {
                // Output is not a multiport.
                structBuilder.pr(portStructType + "* " + outputName + ";");
            } else {
                // Output is a multiport.
                structBuilder.pr(String.join("\n", portStructType + "** " + outputName + ";", "int " + outputWidth + ";"));
            }
            // Next, initialize the struct with the current values.
            if (port.getContainer().getWidthSpec() != null) {
                // Output is in a bank.
                builder.pr(String.join("\n", "for (int i = 0; i < " + reactorWidth + "; i++) {", "    " + subName + "[i]." + outputName + " = self->_lf_" + subName + "[i]." + outputName + ";", "}"));
                if (ASTUtils.isMultiport(output)) {
                    builder.pr(String.join("\n", "for (int i = 0; i < " + reactorWidth + "; i++) {", "    " + subName + "[i]." + outputWidth + " = self->_lf_" + subName + "[i]." + outputWidth + ";", "}"));
                }
            } else {
                // Output is not in a bank.
                builder.pr(subName + "." + outputName + " = self->_lf_" + subName + "." + outputName + ";");
                if (ASTUtils.isMultiport(output)) {
                    builder.pr(subName + "." + outputWidth + " = self->_lf_" + subName + "." + outputWidth + ";");
                }
            }
        }
    }

    /**
     * Generate action variables for a reaction.
     *
     * @param action The action.
     */
    private static String generateActionVariablesInReaction(Action action, TypeParameterizedReactor tpr, CTypes types) {
        String structType = CGenerator.variableStructType(action, tpr, false);
        // If the action has a type, create variables for accessing the value.
        InferredType type = ASTUtils.getInferredType(action);
        // Pointer to the lf_token_t sent as the payload in the trigger.
        String tokenPointer = "(self->_lf__" + action.getName() + ".tmplt.token)";
        CodeBuilder builder = new CodeBuilder();
        builder.pr(String.join("\n", "lf_critical_section_enter(self->base.environment);", "// Expose the action struct as a local variable whose name matches the action name.", structType + "* " + action.getName() + " = &self->_lf_" + action.getName() + ";", "// Set the fields of the action struct to match the current trigger.", action.getName() + "->is_present = (bool)self->_lf__" + action.getName() + ".status;", action.getName() + "->has_value = (" + tokenPointer + " != NULL && " + tokenPointer + "->value != NULL);", "_lf_replace_template_token((token_template_t*)" + action.getName() + ", " + tokenPointer + ");"));
        // Set the value field only if there is a type.
        if (!type.isUndefined()) {
            // The value field will either be a copy (for primitive types)
            // or a pointer (for types ending in *).
            builder.pr("if (" + action.getName() + "->has_value) {");
            builder.indent();
            if (CUtil.isTokenType(type)) {
                builder.pr(action.getName() + "->value = (" + types.getTargetType(type) + ")" + tokenPointer + "->value;");
                builder.pr(action.getName() + "->length = " + tokenPointer + "->length;");
            } else {
                builder.pr(action.getName() + "->value = *(" + types.getTargetType(type) + "*)" + tokenPointer + "->value;");
            }
            builder.unindent();
            builder.pr("}");
        }
        builder.pr("lf_critical_section_exit(self->base.environment);");
        return builder.toString();
    }

    /**
     * Generate into the specified string builder the code to initialize local variables for the
     * specified input port in a reaction function from the "self" struct.
     *
     * @param input The input statement from the AST.
     * @param tpr The reactor.
     */
    private static String generateInputVariablesInReaction(Input input, TypeParameterizedReactor tpr, CTypes types) {
        String structType = CGenerator.variableStructType(input, tpr, false);
        InferredType inputType = ASTUtils.getInferredType(input);
        CodeBuilder builder = new CodeBuilder();
        String inputName = input.getName();
        String inputWidth = generateWidthVariable(inputName);
        // Create the local variable whose name matches the input name.
        // If the input has not been declared mutable, then this is a pointer
        // to the upstream output. Otherwise, it is a copy of the upstream output,
        // which nevertheless points to the same token and value (hence, as done
        // below, we have to use lf_writable_copy()). There are 8 cases,
        // depending on whether the input is mutable, whether it is a multiport,
        // and whether it is a token type.
        // Easy case first.
        if (!input.isMutable() && !CUtil.isTokenType(inputType) && !ASTUtils.isMultiport(input)) {
            // Non-mutable, non-multiport, primitive type.
            builder.pr(structType + "* " + inputName + " = self->_lf_" + inputName + ";");
        } else if (input.isMutable() && !CUtil.isTokenType(inputType) && !ASTUtils.isMultiport(input)) {
            // Mutable, non-multiport, primitive type.
            builder.pr(String.join("\n", "// Mutable input, so copy the input into a temporary variable.", "// The input value on the struct is a copy.", structType + " _lf_tmp_" + inputName + " = *(self->_lf_" + inputName + ");", structType + "* " + inputName + " = &_lf_tmp_" + inputName + ";"));
        } else if (!input.isMutable() && CUtil.isTokenType(inputType) && !ASTUtils.isMultiport(input)) {
            // Non-mutable, non-multiport, token type.
            builder.pr(String.join("\n", structType + "* " + inputName + " = self->_lf_" + inputName + ";", "if (" + inputName + "->is_present) {", "    " + inputName + "->length = " + inputName + "->token->length;", "    " + inputName + "->value = (" + types.getTargetType(inputType) + ")" + inputName + "->token->value;", "} else {", "    " + inputName + "->length = 0;", "}"));
        } else if (input.isMutable() && CUtil.isTokenType(inputType) && !ASTUtils.isMultiport(input)) {
            // Mutable, non-multiport, token type.
            builder.pr(String.join("\n", "// Mutable input, so copy the input struct into a temporary variable.", structType + " _lf_tmp_" + inputName + " = *(self->_lf_" + inputName + ");", structType + "* " + inputName + " = &_lf_tmp_" + inputName + ";", // Prevent payload from being freed.
            inputName + "->value = NULL;", "if (" + inputName + "->is_present) {", "    " + inputName + "->length = " + inputName + "->token->length;", "    " + inputName + "->token = lf_writable_copy((lf_port_base_t*)self->_lf_" + inputName + ");", "    " + inputName + "->value = (" + types.getTargetType(inputType) + ")" + inputName + "->token->value;", "} else {", "    " + inputName + "->length = 0;", "}"));
        } else if (!input.isMutable() && ASTUtils.isMultiport(input)) {
            // Non-mutable, multiport, primitive or token type.
            builder.pr(structType + "** " + inputName + " = self->_lf_" + inputName + ";");
        } else if (CUtil.isTokenType(inputType)) {
            // Mutable, multiport, token type
            builder.pr(String.join("\n", "// Mutable multiport input, so copy the input structs", "// into an array of temporary variables on the stack.", structType + " _lf_tmp_" + inputName + "[" + CUtil.multiportWidthExpression(input) + "];", structType + "* " + inputName + "[" + CUtil.multiportWidthExpression(input) + "];", "for (int i = 0; i < " + CUtil.multiportWidthExpression(input) + "; i++) {", "    " + inputName + "[i] = &_lf_tmp_" + inputName + "[i];", "    _lf_tmp_" + inputName + "[i] = *(self->_lf_" + inputName + "[i]);", "    // If necessary, copy the tokens.", "    if (" + inputName + "[i]->is_present) {", "        " + inputName + "[i]->length = " + inputName + "[i]->token->length;", "        token_template_t* _lf_input = (token_template_t*)self->_lf_" + inputName + "[i];", "        " + inputName + "[i]->token = lf_writable_copy(" + " (lf_port_base_t*)_lf_input);", "        " + inputName + "[i]->value = (" + types.getTargetType(inputType) + ")" + inputName + "[i]->token->value;", "    } else {", "        " + inputName + "[i]->length = 0;", "    }", "}"));
        } else {
            // Mutable, multiport, primitive type
            builder.pr(String.join("\n", "// Mutable multiport input, so copy the input structs", "// into an array of temporary variables on the stack.", structType + " _lf_tmp_" + inputName + "[" + CUtil.multiportWidthExpression(input) + "];", structType + "* " + inputName + "[" + CUtil.multiportWidthExpression(input) + "];", "for (int i = 0; i < " + CUtil.multiportWidthExpression(input) + "; i++) {", "    " + inputName + "[i]  = &_lf_tmp_" + inputName + "[i];", "    // Copy the struct, which includes the value.", "    _lf_tmp_" + inputName + "[i] = *(self->_lf_" + inputName + "[i]);", "}"));
        }
        // Set the _width variable for all cases. This will be -1
        // for a variable-width multiport, which is not currently supported.
        // It will be -2 if it is not multiport.
        builder.pr("int " + inputWidth + " = self->_lf_" + inputWidth + "; SUPPRESS_UNUSED_WARNING(" + inputWidth + ");");
        return builder.toString();
    }

    public static String generateOutputVariablesInReaction(VarRef effect, TypeParameterizedReactor tpr, MessageReporter messageReporter, boolean requiresTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateWatchdogVariablesInReaction(VarRef effect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateReactionAndTriggerStructs(CodeBuilder body, TypeParameterizedReactor tpr, CodeBuilder constructorCode, CTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Define the trigger_t object on the self struct, an array of reaction_t pointers pointing to
     * reactions triggered by this variable, and initialize the pointers in the array in the
     * constructor.
     *
     * @param body The place to write the self struct entries.
     * @param variable The trigger variable (Timer, Action, Watchdog, or Input).
     * @param triggerMap A map from Variables to a list of the reaction indices triggered by the
     *     variable.
     * @param constructorCode The place to write the constructor code.
     */
    private static void createTriggerT(CodeBuilder body, Variable variable, LinkedHashMap<Variable, LinkedList<Integer>> triggerMap, CodeBuilder constructorCode, CTypes types) {
        var varName = variable.getName();
        // variable is a port, a timer, or an action.
        body.pr("trigger_t _lf__" + varName + ";");
        constructorCode.pr("self->_lf__" + varName + ".last_tag = NEVER_TAG;");
        constructorCode.pr(CExtensionUtils.surroundWithIfFederatedDecentralized("self->_lf__" + varName + ".intended_tag = (tag_t) { .time = NEVER, .microstep = 0u};"));
        // Generate the reactions triggered table.
        var reactionsTriggered = triggerMap.get(variable);
        if (reactionsTriggered != null) {
            body.pr("reaction_t* _lf__" + varName + "_reactions[" + reactionsTriggered.size() + "];");
            var count = 0;
            for (Integer reactionTriggered : reactionsTriggered) {
                constructorCode.pr("self->_lf__" + varName + "_reactions[" + count + "] = &self->_lf__reaction_" + reactionTriggered + ";");
                count++;
            }
            // Set up the trigger_t struct's pointer to the reactions.
            constructorCode.pr(String.join("\n", "self->_lf__" + varName + ".reactions = &self->_lf__" + varName + "_reactions[0];", "self->_lf__" + varName + ".number_of_reactions = " + count + ";"));
            // If federated, set the physical_time_of_arrival
            constructorCode.pr(CExtensionUtils.surroundWithIfFederated("self->_lf__" + varName + ".physical_time_of_arrival = NEVER;"));
        }
        if (variable instanceof Input) {
            var rootType = CUtil.rootType(types.getTargetType((Input) variable));
            // Since the self struct is allocated using calloc, there is no need to set falsy fields.
            // If the input type is 'void', we need to avoid generating the code
            // 'sizeof(void)', which some compilers reject.
            var size = (rootType.equals("void")) ? "0" : "sizeof(" + rootType + ")";
            constructorCode.pr("self->_lf__" + varName + ".tmplt.type.element_size = " + size + ";");
            body.pr(CExtensionUtils.surroundWithIfFederated(CExtensionUtils.createPortStatusFieldForInput((Input) variable)));
        }
    }

    public static void generateBuiltinTriggeredReactionsArray(Set<Integer> reactions, String name, CodeBuilder body, CodeBuilder constructorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateReaction(Reaction reaction, TypeParameterizedReactor tpr, int reactionIndex, Instantiation mainDef, MessageReporter messageReporter, CTypes types, TargetConfig targetConfig, boolean requiresType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Code getCode(CTypes types, Reaction r, TypeParameterizedReactor tpr) {
        if (r.getCode() != null)
            return r.getCode();
        Code ret = LfFactory.eINSTANCE.createCode();
        ret.setBody(CReactorHeaderFileGenerator.nonInlineInitialization(r, tpr) + "\n" + r.getName() + "( " + CReactorHeaderFileGenerator.reactionArguments(r, tpr) + " );");
        return ret;
    }

    public static String generateFunction(String header, String init, Code code, boolean suppressLineDirectives) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateDeadlineFunctionName(TypeParameterizedReactor tpr, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateReactionFunctionName(TypeParameterizedReactor tpr, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateStpFunctionName(TypeParameterizedReactor tpr, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateDeadlineFunctionHeader(TypeParameterizedReactor tpr, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateReactionFunctionHeader(TypeParameterizedReactor tpr, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateStpFunctionHeader(TypeParameterizedReactor tpr, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateFunctionHeader(String functionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
