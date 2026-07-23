package org.lflang.generator.python;

import static org.lflang.generator.c.CUtil.generateWidthVariable;
import java.util.List;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.c.CGenerator;
import org.lflang.generator.c.TypeParameterizedReactor;
import org.lflang.lf.Action;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.Output;
import org.lflang.lf.Port;
import org.lflang.lf.ReactorDecl;
import org.lflang.lf.VarRef;

/**
 * Generate Python code for ports.
 *
 * @ingroup Generator
 */
public class PythonPortGenerator {

    public static final String NONMULTIPORT_WIDTHSPEC = "-2";

    public static void generateActionVariableToSendToPythonReaction(List<String> pyObjects, Action action, ReactorDecl decl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePortVariablesToSendToPythonReaction(List<String> pyObjects, VarRef port, ReactorDecl decl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateOutputVariablesToSendToPythonReaction(List<String> pyObjects, Output output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateInputVariablesToSendToPythonReaction(List<String> pyObjects, Input input, ReactorDecl decl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateVariablesForSendingToContainedReactors(List<String> pyObjects, Instantiation definition, Port port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generatePythonListForContainedBank(String reactorName, Port port, String widthSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateAliasTypeDef(TypeParameterizedReactor tpr, Port port, boolean isTokenType, String genericPortType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String generateConvertCPortToPy(String port) {
        return String.format("convert_C_port_to_py(%s, %s)", port, generateWidthVariable(port));
    }

    private static String generateConvertCPortToPy(String port, String widthSpec) {
        return String.format("convert_C_port_to_py(%s, %s)", port, widthSpec);
    }

    public static String generatePythonPortVariableInReaction(VarRef port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
