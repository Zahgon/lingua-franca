package org.lflang.generator;

import java.util.List;
import java.util.Optional;
import org.lflang.InferredType;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Assignment;
import org.lflang.lf.Initializer;
import org.lflang.lf.Parameter;

/**
 * Representation of a compile-time instance of a parameter. Upon creation, it is checked whether
 * this parameter is overridden by an assignment in the instantiation that this parameter instance
 * is a result of. If it is overridden, the parameter gets initialized using the value looked up in
 * the instantiation hierarchy.
 *
 * @author Marten Lohstroh
 * @author Edward A. Lee
 * @ingroup Instances
 */
public class ParameterInstance extends NamedInstance<Parameter> {

    /**
     * Create a runtime instance from the specified definition and with the specified parent that
     * instantiated it.
     *
     * @param definition The declaration in the AST.
     * @param parent The reactor instance this parameter is a part of.
     */
    public ParameterInstance(Parameter definition, ReactorInstance parent) {
        super(definition, parent);
        if (parent == null) {
            throw new InvalidSourceException("Cannot create a ParameterInstance with no parent.");
        }
        this.type = ASTUtils.getInferredType(definition);
    }

    /////////////////////////////////////////////
    //// Public Fields
    public InferredType type;

    /////////////////////////////////////////////
    //// Public Methods
    /**
     * Get the initial value of this parameter.
     */
    private Initializer getInitialValue() {
        return definition.getInit();
    }

    public Initializer getActualValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Assignment getOverride() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
