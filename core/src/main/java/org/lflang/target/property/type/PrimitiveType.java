package org.lflang.target.property.type;

import java.util.function.Predicate;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;

/**
 * Primitive types for target properties, each with a description used in error messages and
 * predicate used for validating values.
 *
 * @author Marten Lohstroh
 */
public enum PrimitiveType implements TargetPropertyType {

    BOOLEAN("'true' or 'false'", v -> ASTUtils.elementToSingleString(v).equalsIgnoreCase("true") || ASTUtils.elementToSingleString(v).equalsIgnoreCase("false")),
    INTEGER("an integer", v -> {
        try {
            Integer.parseInt(ASTUtils.elementToSingleString(v));
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }),
    NON_NEGATIVE_INTEGER("a non-negative integer", v -> {
        try {
            int result = Integer.parseInt(ASTUtils.elementToSingleString(v));
            if (result < 0)
                return false;
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }),
    TIME_VALUE("a time value with units", v -> v.getKeyvalue() == null && v.getArray() == null && v.getLiteral() == null && v.getId() == null && v.getTime() != null),
    STRING("a string", v -> v.getLiteral() != null && !isCharLiteral(v.getLiteral()) || v.getId() != null),
    FILE("a path to a file", STRING.validator);

    /**
     * A description of this type, featured in error messages.
     */
    private final String description;

    /**
     * A predicate for determining whether a given Element conforms to this type.
     */
    public final Predicate<Element> validator;

    /**
     * Private constructor to create a new primitive type.
     *
     * @param description A textual description of the type that should start with "a/an".
     * @param validator A predicate that returns true if a given Element conforms to this type.
     */
    PrimitiveType(String description, Predicate<Element> validator) {
        this.description = description;
        this.validator = validator;
    }

    public boolean validate(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean check(Element e, String name, MessageReporter v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isCharLiteral(String s) {
        return s.length() > 2 && '\'' == s.charAt(0) && '\'' == s.charAt(s.length() - 1);
    }
}
