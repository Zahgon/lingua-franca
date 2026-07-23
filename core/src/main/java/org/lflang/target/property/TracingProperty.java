package org.lflang.target.property;

import java.util.Objects;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.Target;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.TracingProperty.TracingOptions;
import org.lflang.target.property.type.DictionaryType;
import org.lflang.target.property.type.DictionaryType.DictionaryElement;
import org.lflang.target.property.type.PrimitiveType;
import org.lflang.target.property.type.TargetPropertyType;
import org.lflang.target.property.type.UnionType;

/**
 * Directive to configure the runtime environment to perform tracing.
 */
public class TracingProperty extends TargetProperty<TracingOptions, UnionType> {

    /**
     * Singleton target property instance.
     */
    public static final TracingProperty INSTANCE = new TracingProperty();

    private TracingProperty() {
        super(UnionType.TRACING_UNION);
    }

    @Override
    public TracingOptions initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TracingOptions fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected TracingOptions fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(TracingOptions value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(TargetConfig config, TracingOptions value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Settings related to tracing options.
     */
    public static class TracingOptions {

        protected boolean enabled;

        public TracingOptions(boolean enabled) {
            this.enabled = enabled;
        }

        /**
         * The name to use as the root of the trace file produced. This defaults to the name of the .lf
         * file.
         */
        public String traceFileName = null;

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Tracing options.
     *
     * @author Edward A. Lee
     */
    public enum TracingOption implements DictionaryElement {

        TRACE_FILE_NAME("trace-file-name", PrimitiveType.STRING);

        public final PrimitiveType type;

        private final String description;

        TracingOption(String alias, PrimitiveType type) {
            this.description = alias;
            this.type = type;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TargetPropertyType getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
