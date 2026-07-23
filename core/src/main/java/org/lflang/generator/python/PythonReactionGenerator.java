package org.lflang.generator.python;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.lflang.AttributeUtils;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.c.CCoreFilesUtils;
import org.lflang.generator.c.CReactionGenerator;
import org.lflang.generator.c.CTypes;
import org.lflang.generator.c.CUtil;
import org.lflang.generator.c.TypeParameterizedReactor;
import org.lflang.lf.Action;
import org.lflang.lf.Code;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.Mode;
import org.lflang.lf.Output;
import org.lflang.lf.Port;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.ReactorDecl;
import org.lflang.lf.TriggerRef;
import org.lflang.lf.VarRef;
import org.lflang.target.Target;
import org.lflang.util.StringUtil;

/**
 * Generate Python code for reactions.
 *
 * @ingroup Generator
 */
public class PythonReactionGenerator {

    public static String generateCPythonReactionCaller(TypeParameterizedReactor reactor, int reactionIndex, List<String> pyObjects, String inits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCPythonDeadlineCaller(TypeParameterizedReactor r, int reactionIndex, List<String> pyObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCPythonSTPCaller(TypeParameterizedReactor r, int reactionIndex, List<String> pyObjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate code to call a CPython function.
     *
     * @param reactorDeclName The name of the reactor for debugging purposes
     * @param pythonFunctionName The name of the function in the .py file.
     * @param cpythonFunctionName The name of the function in self struct of the .c file.
     * @param pyObjects CPython related objects
     */
    private static String generateCPythonFunctionCaller(String reactorDeclName, String pythonFunctionName, String cpythonFunctionName, List<String> pyObjects, String inits) {
        String pyObjectsJoined = pyObjects.size() > 0 ? ", " + String.join(", ", pyObjects) : "";
        CodeBuilder code = new CodeBuilder();
        code.pr(PyUtil.generateGILAcquireCode());
        code.pr(inits);
        code.pr(String.join("\n", "LF_PRINT_DEBUG(\"Calling reaction function " + reactorDeclName + "." + pythonFunctionName + "\");", "PyObject *arglist = Py_BuildValue(\"(" + "O".repeat(pyObjects.size()) + ")\"" + pyObjectsJoined + ");", "PyObject *rValue = PyObject_CallObject(", "    self->" + cpythonFunctionName + ", ", "    arglist", ");", "Py_DECREF(arglist);", "if (rValue == NULL) {", "    lf_print_error(\"FATAL: Calling reaction " + reactorDeclName + "." + pythonFunctionName + " failed.\");", "    if (PyErr_Occurred()) {", "        PyErr_PrintEx(0);", "        PyErr_Clear(); // this will reset the error indicator so we can run Python" + " code again", "    }", "    " + PyUtil.generateGILReleaseCode(), // NOTE: Used to call Py_FinalizeEx() before exit, but it segfaults.
        "    exit(1);", "}", "", "/* Release the thread. No Python API allowed beyond this point. */", PyUtil.generateGILReleaseCode()));
        return code.toString();
    }

    public static String generateCReaction(Reaction reaction, TypeParameterizedReactor tpr, Reactor r, int reactionIndex, Instantiation mainDef, MessageReporter messageReporter, CTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateFunction(String header, String init, Code code, String pyCaller) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate necessary Python-specific initialization code for <code>reaction<code> that belongs to reactor
     * <code>decl<code>.
     *
     * @param reaction The reaction to generate Python-specific initialization for.
     * @param decl The reactor to which <code>reaction<code> belongs to.
     * @param pyObjects A list of expressions that can be used as additional arguments to <code>Py_BuildValue<code>
     *  (@see <a href="https://docs.python.org/3/c-api/arg.html#c.Py_BuildValue">docs.python.org/3/c-api</a>).
     *  We will use as a format string, "(O...O)" where the number of O's is equal to the length of the list.
     */
    private static String generateCPythonInitializers(Reaction reaction, ReactorDecl decl, List<String> pyObjects, MessageReporter messageReporter) {
        Set<Action> actionsAsTriggers = new LinkedHashSet<>();
        Reactor reactor = ASTUtils.toDefinition(decl);
        CodeBuilder code = new CodeBuilder();
        // Next, add the triggers (input and actions; timers are not needed).
        // TODO: handle triggers
        for (TriggerRef trigger : ASTUtils.convertToEmptyListIfNull(reaction.getTriggers())) {
            if (trigger instanceof VarRef triggerAsVarRef) {
                code.pr(generateVariableToSendPythonReaction(triggerAsVarRef, actionsAsTriggers, decl, pyObjects));
            }
        }
        if (reaction.getTriggers() == null || reaction.getTriggers().size() == 0) {
            // No triggers are given, which means react to any input.
            // Declare an argument for every input.
            // NOTE: this does not include contained outputs.
            for (Input input : reactor.getInputs()) {
                PythonPortGenerator.generateInputVariablesToSendToPythonReaction(pyObjects, input, decl);
            }
        }
        // Next add non-triggering inputs.
        for (VarRef src : ASTUtils.convertToEmptyListIfNull(reaction.getSources())) {
            code.pr(generateVariableToSendPythonReaction(src, actionsAsTriggers, decl, pyObjects));
        }
        // Next, handle effects
        if (reaction.getEffects() != null) {
            for (VarRef effect : reaction.getEffects()) {
                if (effect.getVariable() instanceof Action) {
                    // It is an action, not an output.
                    // If it has already appeared as trigger, do not redefine it.
                    if (!actionsAsTriggers.contains(effect.getVariable())) {
                        PythonPortGenerator.generateActionVariableToSendToPythonReaction(pyObjects, (Action) effect.getVariable(), decl);
                    }
                } else if (effect.getVariable() instanceof Mode) {
                    String name = effect.getVariable().getName();
                    pyObjects.add("convert_C_mode_to_py(" + name + ",(self_base_t*)self, _lf_" + name + "_change_type)");
                } else {
                    if (effect.getVariable() instanceof Output) {
                        PythonPortGenerator.generateOutputVariablesToSendToPythonReaction(pyObjects, (Output) effect.getVariable());
                    } else if (effect.getVariable() instanceof Input) {
                        // It is the input of a contained reactor.
                        code.pr(PythonPortGenerator.generateVariablesForSendingToContainedReactors(pyObjects, effect.getContainer(), (Input) effect.getVariable()));
                    } else {
                        String message = "In generateReaction(): " + effect.getVariable().getName() + " is neither an input nor an output.";
                        messageReporter.at(reaction).error(message);
                    }
                }
            }
        }
        return code.toString();
    }

    public static void generatePythonReactionParametersAndInitializations(List<String> parameters, CodeBuilder inits, ReactorDecl decl, Reaction reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String generateVariableToSendPythonReaction(VarRef varRef, Set<Action> actionsAsTriggers, ReactorDecl decl, List<String> pyObjects) {
        if (varRef.getVariable() instanceof Port) {
            return PythonPortGenerator.generatePortVariablesToSendToPythonReaction(pyObjects, varRef, decl);
        } else if (varRef.getVariable() instanceof Action) {
            actionsAsTriggers.add((Action) varRef.getVariable());
            PythonPortGenerator.generateActionVariableToSendToPythonReaction(pyObjects, (Action) varRef.getVariable(), decl);
        }
        return "";
    }

    public static String generateCPythonReactionLinkers(ReactorInstance instance, Instantiation mainDef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCPythonReactionLinker(ReactorInstance instance, ReactionInstance reaction, String nameOfSelfStruct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate code to link "pythonFunctionName" to "cpythonFunctionName" in "nameOfSelfStruct" of
     * "instance".
     *
     * @param nameOfSelfStruct the self struct name of instance
     * @param cpythonFunctionName the name of the cpython function
     * @param instance the reactor instance
     * @param pythonFunctionName the name of the python function
     */
    private static String generateCPythonFunctionLinker(String nameOfSelfStruct, String cpythonFunctionName, ReactorInstance instance, String pythonFunctionName) {
        return String.join("\n", nameOfSelfStruct + "->" + cpythonFunctionName + " = ", "get_python_function(\"__main__\", ", "    " + nameOfSelfStruct + "->_lf_name,", "    " + CUtil.runtimeIndex(instance) + ",", "    \"" + pythonFunctionName + "\");", "if(" + nameOfSelfStruct + "->" + cpythonFunctionName + " == NULL) {", "    lf_print_error_and_exit(\"Could not load function " + pythonFunctionName + "\");", "}");
    }

    public static String generatePythonFunction(String pythonFunctionName, String inits, String reactionBody, List<String> reactionParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonReactions(Reactor reactor, List<Reaction> reactions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonReaction(Reactor reactor, Reaction reaction, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCPythonReactionFunctionName(int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCPythonDeadlineFunctionName(int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateCPythonSTPFunctionName(int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonReactionFunctionName(int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonDeadlineFunctionName(int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonSTPFunctionName(int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
