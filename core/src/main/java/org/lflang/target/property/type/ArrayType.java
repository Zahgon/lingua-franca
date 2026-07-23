package org.lflang.target.property.type;

import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.lf.Array;
import org.lflang.lf.Element;

/**
 * An array type of which the elements confirm to a given type.
 *
 * @author Marten Lohstroh
 */
public enum ArrayType implements TargetPropertyType {

    STRING_ARRAY(PrimitiveType.STRING), FILE_ARRAY(PrimitiveType.FILE);

    /**
     * Type parameter of this array type.
     */
    public final TargetPropertyType type;

    /**
     * Private constructor to create a new array type.
     *
     * @param type The type of elements in the array.
     */
    ArrayType(TargetPropertyType type) {
        this.type = type;
    }

    @Override
    public boolean check(Element e, String name, MessageReporter r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean validate(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
