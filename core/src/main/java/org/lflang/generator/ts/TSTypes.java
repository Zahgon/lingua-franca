package org.lflang.generator.ts;

import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.TargetTypes;
import org.lflang.lf.StateVar;

/**
 * Type information for the Typescript target.
 *
 * @ingroup Generator
 */
public class TSTypes implements TargetTypes {

    private static TSTypes INSTANCE = new TSTypes();

    private TSTypes() {
    }

    @Override
    public String getTargetType(StateVar s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetTimeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetTagType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetUndefinedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTargetTimeExpr(TimeValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TSTypes getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
