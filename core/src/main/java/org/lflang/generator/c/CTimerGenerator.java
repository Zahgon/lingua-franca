package org.lflang.generator.c;

import java.util.List;
import org.lflang.TimeValue;
import org.lflang.generator.TimerInstance;
import org.lflang.lf.Expression;
import org.lflang.lf.ParameterReference;

/**
 * Generates C code to declare and initialize timers.
 *
 * @author Edward A. Lee
 * @author {Soroush Bateni
 * @ingroup Generator
 */
public class CTimerGenerator {

    public static String generateInitializer(TimerInstance timer, CEnclaveInstance enc, boolean useParamRefs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a C expression for a timer offset or period. If {@code useParamRefs} is true and
     * the AST expression is a parameter reference, return a reference to the parameter field on
     * the self struct so that runtime overrides take effect. Otherwise, return the resolved
     * literal time expression.
     */
    private static String getTimerExpr(Expression expr, String selfRef, TimeValue resolved, boolean useParamRefs) {
        if (useParamRefs && expr instanceof ParameterReference paramRef) {
            return selfRef + "->" + paramRef.getParameter().getName();
        }
        return CTypes.getInstance().getTargetTimeExpr(resolved);
    }
}
