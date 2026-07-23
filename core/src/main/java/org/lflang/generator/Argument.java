package org.lflang.generator;

import org.lflang.MessageReporter;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.TargetProperty;

/**
 * A record that ties a target property to a value obtained as a parameter to a compilation run.
 *
 * @param property A target property.
 * @param value The value to assign to it.
 * @author Marten Lohstroh
 * @ingroup Generator
 */
public record Argument<T>(TargetProperty<T, ?> property, T value) {

    public void update(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
