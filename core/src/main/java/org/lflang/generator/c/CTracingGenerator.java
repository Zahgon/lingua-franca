package org.lflang.generator.c;

import static org.lflang.util.StringUtil.addDoubleQuotes;
import java.util.ArrayList;
import java.util.List;
import org.lflang.generator.ActionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.TimerInstance;

/**
 * Generates C code to support tracing.
 *
 * @author Edward A. Lee
 * @author Soroush Bateni
 * @author Hou Seng Wong
 * @ingroup Generator
 */
public class CTracingGenerator {

    public static String generateTraceTableEntries(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String registerTraceEvent(String obj, String trigger, String type, String description) {
        return "_lf_register_trace_event(" + obj + ", " + trigger + ", " + type + ", " + addDoubleQuotes(description) + ");";
    }

    private static String getTrigger(String obj, String triggerName) {
        return "&(" + obj + "->_lf__" + triggerName + ")";
    }
}
