package org.lflang.target.property.type;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.lflang.MessageReporter;
import org.lflang.lf.Element;
import org.lflang.target.Target;

/**
 * A type that can assume one of several types.
 *
 * @author Marten Lohstroh
 */
public enum UnionType implements TargetPropertyType {

    STRING_OR_STRING_ARRAY(Arrays.asList(PrimitiveType.STRING, ArrayType.STRING_ARRAY)), PLATFORM_STRING_OR_DICTIONARY(List.of(new PlatformType(), DictionaryType.PLATFORM_DICT)), FILE_OR_FILE_ARRAY(Arrays.asList(PrimitiveType.FILE, ArrayType.FILE_ARRAY)), DOCKER_UNION(Arrays.asList(PrimitiveType.BOOLEAN, DictionaryType.DOCKER_DICT)), TRACING_UNION(Arrays.asList(PrimitiveType.BOOLEAN, DictionaryType.TRACING_DICT));

    /**
     * The constituents of this type union.
     */
    public final List<TargetPropertyType> options;

    /**
     * Private constructor for creating unions types.
     *
     * @param options The types that are part of the union.
     */
    UnionType(List<TargetPropertyType> options) {
        this.options = options;
    }

    public TargetPropertyType forName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean check(Element e, String name, MessageReporter r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal method for matching a given element against the allowable types.
     *
     * @param e AST node that represents the value of a target property.
     * @return The matching type wrapped in an Optional object.
     */
    private Optional<TargetPropertyType> match(Element e) {
        return this.options.stream().filter(option -> option.validate(e)).findAny();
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
