package org.lflang.target.property;

import com.google.gson.JsonElement;
import java.util.Optional;
import org.lflang.MessageReporter;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.TargetPropertyType;

/**
 * An abstract base class for target properties.
 *
 * @param <T> The Java type of the value assigned to the target property.
 * @param <S> The LF type of the value assigned to the target property.
 * @author Marten Lohstroh
 */
public abstract class TargetProperty<T, S extends TargetPropertyType> {

    /**
     * The type of values assignable to this target property.
     */
    public final S type;

    /**
     * Construct a new target property.
     *
     * @param type The type of the value that can be assigned to the property.
     */
    protected TargetProperty(S type) {
        this.type = type;
    }

    public boolean checkType(KeyValuePair pair, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the initial value to assign to this target property.
     */
    public abstract T initialValue();

    public void validate(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given an AST node, produce a corresponding value that is assignable to this target property, or
     * report an error via the given reporter in case any problems are encountered.
     *
     * @param node The AST node to derive a value of type `T` from.
     * @param reporter A reporter for reporting errors.
     * @return A value of type `T`.
     */
    protected abstract T fromAst(Element node, MessageReporter reporter);

    /**
     * Given a string, produce a corresponding value that is assignable to this target property, or
     * report an error via the given reporter in case any problems are encountered.
     *
     * @param string The string to derive a value of type `T` from.
     * @param reporter A reporter for reporting errors.
     * @return A value of type `T`.
     */
    protected abstract T fromString(String string, MessageReporter reporter);

    /**
     * Return an AST node that represents this target property and the value currently assigned to it.
     */
    public abstract Element toAstElement(T value);

    public Optional<Element> astElementFromConfig(TargetConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the name of this target property (in kebab case).
     */
    public abstract String name();

    public boolean loadFromImport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean loadFromFederation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean loadFromFederate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void override(TargetConfig config, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(TargetConfig config, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void update(TargetConfig config, KeyValuePair pair, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void update(TargetConfig config, JsonElement element, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected T fromJSON(JsonElement element, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
