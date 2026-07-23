package org.lflang.generator.c;

import static org.lflang.generator.c.CGenerator.variableStructType;
import java.util.ArrayList;
import java.util.List;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.ActionInstance;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.ReactorInstance;
import org.lflang.lf.Action;
import org.lflang.lf.Expression;
import org.lflang.lf.ParameterReference;
import org.lflang.target.Target;

/**
 * Generates code for actions (logical or physical) for the C and CCpp target.
 *
 * @author Edward A. Lee
 * @author Marten Lohstroh
 * @author Mehrdad Niknami
 * @author Christian Menard
 * @author Matt Weber
 * @author {Soroush Bateni
 * @author Alexander Schulz-Rosengarten
 * @author Hou Seng Wong
 * @ingroup Generator
 */
public class CActionGenerator {

    public static String generateInitializers(ReactorInstance instance, boolean useParamRefs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a C expression for an action's min_delay or min_spacing. If {@code useParamRefs} is true
     * and the AST expression is a {@link ParameterReference}, return a self-struct field reference so
     * that CLI overrides propagate to the action timing.
     */
    private static String getActionTimeExpr(Expression astExpr, String selfRef, TimeValue resolved, boolean useParamRefs) {
        if (useParamRefs && astExpr instanceof ParameterReference paramRef) {
            return selfRef + "->" + paramRef.getParameter().getName();
        }
        return CTypes.getInstance().getTargetTimeExpr(resolved);
    }

    public static String generateTokenInitializer(String selfStruct, String actionName, String payloadSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateDeclarations(TypeParameterizedReactor tpr, CodeBuilder body, CodeBuilder constructorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateAuxiliaryStruct(TypeParameterizedReactor tpr, Action action, Target target, CTypes types, CodeBuilder federatedExtension, boolean userFacing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For the specified action, return a declaration for action struct to contain the value of the
     * action. An action of type int[10], for example, will result in this:
     *
     * <pre><code>
     *     int* value;
     * </code></pre>
     *
     * This will return an empty string for an action with no type.
     *
     * @param tpr {@link TypeParameterizedReactor}
     * @param action The action.
     * @return A string providing the value field of the action struct.
     */
    private static String valueDeclaration(TypeParameterizedReactor tpr, Action action, Target target, CTypes types) {
        if (target == Target.Python) {
            return "PyObject* value;";
        }
        // Do not convert to lf_token_t* using lfTypeToTokenType because there
        // will be a separate field pointing to the token.
        return action.getType() == null && target.requiresTypes ? "" : types.getTargetType(tpr.resolveType(action.getType())) + " value;";
    }
}
