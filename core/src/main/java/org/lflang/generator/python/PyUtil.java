package org.lflang.generator.python;

import org.lflang.generator.ReactorInstance;
import org.lflang.generator.c.CUtil;

/**
 * A collection of utilities for Python code generation. This class inherits from CUtil but
 * overrides a few methods to codify the coding conventions for the Python target code generator.
 * I.e., it defines how some variables are named and referenced.
 *
 * @author Edward A. Lee
 * @author Soroush Bateni
 * @ingroup Generator
 */
public class PyUtil extends CUtil {

    public static String reactorRefName(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactorRef(ReactorInstance instance, String runtimeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String reactorRef(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String pyBuildValueArgumentType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateGILAcquireCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateGILReleaseCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
