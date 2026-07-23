package org.lflang.target.property;

import java.util.Objects;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.DictionaryType;
import org.lflang.target.property.type.DictionaryType.DictionaryElement;
import org.lflang.target.property.type.PrimitiveType;
import org.lflang.target.property.type.TargetPropertyType;

/**
 * Property that provides an alternative tracing implementation via a CMake package + target.
 */
public final class TracePluginProperty extends TargetProperty<TracePluginProperty.TracePluginSpec, DictionaryType> {

    /**
     * Singleton target property instance.
     */
    public static final TracePluginProperty INSTANCE = new TracePluginProperty();

    private TracePluginProperty() {
        super(DictionaryType.TRACE_PLUGIN_DICT);
    }

    /**
     * Parsed value of the trace-plugin target property.
     */
    public static final class TracePluginSpec {

        /**
         * CMake package name used for find_package(); becomes LF_TRACE_PLUGIN.
         */
        public String pkg;

        /**
         * CMake target to link; becomes LF_TRACE_PLUGIN_LIBRARY.
         */
        public String library;

        /**
         * Optional CMake search paths passed as LF_TRACE_PLUGIN_PATHS.
         *
         * <p>This should be a semicolon-separated list of paths (CMake list syntax), e.g.
         * {@code /opt/myplugin;/home/me/myplugin/install}.
         */
        public String paths;
    }

    @Override
    public TracePluginSpec initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected TracePluginSpec fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected TracePluginSpec fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(TracePluginSpec value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum TracePluginOption implements DictionaryElement {

        PACKAGE("package", PrimitiveType.STRING), LIBRARY("library", PrimitiveType.STRING), PATH("path", PrimitiveType.STRING);

        private final String description;

        private final PrimitiveType type;

        TracePluginOption(String description, PrimitiveType type) {
            this.description = description;
            this.type = type;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TargetPropertyType getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
