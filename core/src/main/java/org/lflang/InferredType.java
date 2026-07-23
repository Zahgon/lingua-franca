package org.lflang;

import java.util.function.Function;
import org.eclipse.emf.ecore.EObject;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Type;

/**
 * A helper class that represents an inferred type.
 *
 * <p>This class helps to separate the rules of type inference from code generation for types. It is
 * particularly useful in cases when the type is not given directly in LF code, but is inferred from
 * the context. In this case it could happen that no ASTNode representing the type does not exist.
 * For instance when a parameter type is inferred from a time value. All in all, this class provides
 * a clean interface between type inference in ASTUtils and code generation.
 *
 * <p>ASTUtils provides functionality to create an inferred type from Lingua Franca variables
 * (getInferredType). This inferred type can than be translated to target code using the code
 * generators or be converted to a general textual representation using toText().
 *
 * @author Christian Menard
 * @ingroup Utilities
 */
public class InferredType {

    /**
     * The AST node representing the inferred type if such a node exists.
     */
    public final Type astType;

    /**
     * A flag indicating whether the inferred type has the base type time.
     */
    public final boolean isTime;

    /**
     * Private constructor
     */
    private InferredType(Type astType, boolean isTime) {
        this.astType = astType;
        this.isTime = isTime;
    }

    public boolean isUndefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toOriginalText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String toTextHelper(Function<EObject, String> toText) {
        if (astType != null) {
            return toText.apply(astType);
        } else if (isTime) {
            return "time";
        }
        return "";
    }

    public String baseType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType fromAST(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType undefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType time() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
