package org.lflang.generator.c;

import static org.lflang.generator.c.CGenerator.variableStructType;
import org.lflang.AttributeUtils;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.PortInstance;
import org.lflang.lf.Input;
import org.lflang.lf.Output;
import org.lflang.lf.Port;
import org.lflang.lf.ReactorDecl;
import org.lflang.target.Target;

/**
 * Generates C code to declare and initialize ports.
 *
 * @author Edward A. Lee
 * @author Soroush Bateni
 * @author Hou Seng Wong
 * @ingroup Generator
 */
public class CPortGenerator {

    public static void generateDeclarations(TypeParameterizedReactor tpr, ReactorDecl decl, CodeBuilder body, CodeBuilder constructorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateAuxiliaryStruct(TypeParameterizedReactor tpr, Port port, Target target, MessageReporter messageReporter, CTypes types, CodeBuilder federatedExtension, boolean userFacing, ReactorDecl decl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String localPortName(TypeParameterizedReactor tpr, ReactorDecl decl, String portName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String initializeInputMultiport(PortInstance input, String reactorSelfStruct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String initializeOutputMultiport(PortInstance output, String reactorSelfStruct, CTypes types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For the specified port, return a declaration for port struct to contain the value of the port.
     * A multiport output with width 4 and type `int[10]`, for example, will result in this:
     *
     * <pre><code>
     *     int value[10];
     * </code></pre>
     *
     * There will be an array of size 4 of structs, each containing this value array.
     *
     * @param port The port.
     * @return A string providing the value field of the port struct.
     */
    private static String valueDeclaration(TypeParameterizedReactor tpr, Port port, Target target, MessageReporter messageReporter, CTypes types) {
        if (port.getType() == null && target.requiresTypes) {
            // This should have been caught by the validator.
            String message = "Port is required to have a type: " + port.getName();
            messageReporter.at(port).error(message);
            return "";
        }
        // Do not convert to lf_token_t* using lfTypeToTokenType because there
        // will be a separate field pointing to the token.
        return types.getVariableDeclaration(tpr, ASTUtils.getInferredType(port), "value", false) + ";";
    }

    /**
     * Generate fields in the self struct for input ports
     *
     * <p>If the port is a multiport, the input field is an array of pointers that will be allocated
     * separately for each instance because the sizes may be different. Otherwise, it is a simple
     * pointer.
     */
    private static void generateInputDeclarations(TypeParameterizedReactor tpr, CodeBuilder body, CodeBuilder constructorCode) {
        for (Input input : ASTUtils.allInputs(tpr.reactor())) {
            var inputName = input.getName();
            if (ASTUtils.isMultiport(input)) {
                body.pr(String.join("\n", "// Multiport input array will be malloc'd later.", variableStructType(input, tpr, false) + "** _lf_" + inputName + ";", "int _lf_" + inputName + "_width;", "// Default input (in case it does not get connected)", variableStructType(input, tpr, false) + " _lf_default__" + inputName + ";", "// Struct to support efficiently reading sparse inputs.", "lf_sparse_io_record_t* _lf_" + inputName + "__sparse;"));
            } else {
                // input is not a multiport.
                body.pr(String.join("\n", variableStructType(input, tpr, false) + "* _lf_" + inputName + ";", "// width of -2 indicates that it is not a multiport.", "int _lf_" + inputName + "_width;", "// Default input (in case it does not get connected)", variableStructType(input, tpr, false) + " _lf_default__" + inputName + ";"));
                constructorCode.pr(String.join("\n", "// Set input by default to an always absent default input.", "self->_lf_" + inputName + " = &self->_lf_default__" + inputName + ";"));
            }
            constructorCode.pr(String.join("\n", "// Set the default source reactor pointer", "self->_lf_default__" + inputName + "._base.source_reactor = (self_base_t*)self;"));
        }
    }

    /**
     * Generate fields in the self struct for output ports
     */
    private static void generateOutputDeclarations(TypeParameterizedReactor tpr, CodeBuilder body, CodeBuilder constructorCode) {
        for (Output output : ASTUtils.allOutputs(tpr.reactor())) {
            // If the port is a multiport, create an array to be allocated
            // at instantiation.
            var outputName = output.getName();
            if (ASTUtils.isMultiport(output)) {
                body.pr(String.join("\n", "// Array of output ports.", variableStructType(output, tpr, false) + "* _lf_" + outputName + ";", "int _lf_" + outputName + "_width;", "// An array of pointers to the individual ports. Useful", "// for the lf_set macros to work out-of-the-box for", "// multiports in the body of reactions because their ", "// value can be accessed via a -> operator (e.g.,foo[i]->value).", "// So we have to handle multiports specially here a construct that", "// array of pointers.", variableStructType(output, tpr, false) + "** _lf_" + outputName + "_pointers;"));
            } else {
                body.pr(String.join("\n", variableStructType(output, tpr, false) + " _lf_" + outputName + ";", "int _lf_" + outputName + "_width;"));
            }
        }
    }
}
