package org.lflang.target.property.type;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.lflang.MessageReporter;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.Target;
import org.lflang.target.property.ClockSyncOptionsProperty.ClockSyncOption;
import org.lflang.target.property.CoordinationOptionsProperty.CoordinationOption;
import org.lflang.target.property.DockerProperty.DockerOption;
import org.lflang.target.property.PlatformProperty.PlatformOption;
import org.lflang.target.property.TracePluginProperty.TracePluginOption;
import org.lflang.target.property.TracingProperty.TracingOption;

/**
 * A dictionary type with a predefined set of possible keys and assignable types.
 *
 * @author Marten Lohstroh
 */
public enum DictionaryType implements TargetPropertyType {

    CLOCK_SYNC_OPTION_DICT(Arrays.asList(ClockSyncOption.values())),
    DOCKER_DICT(Arrays.asList(DockerOption.values())),
    PLATFORM_DICT(Arrays.asList(PlatformOption.values())),
    COORDINATION_OPTION_DICT(Arrays.asList(CoordinationOption.values())),
    TRACING_DICT(Arrays.asList(TracingOption.values())),
    TRACE_PLUGIN_DICT(Arrays.asList(TracePluginOption.values()));

    /**
     * The keys and assignable types that are allowed in this dictionary.
     */
    public List<DictionaryElement> options;

    /**
     * A dictionary type restricted to sets of predefined keys and types of values.
     *
     * @param options The dictionary elements allowed by this type.
     */
    DictionaryType(List<DictionaryElement> options) {
        this.options = options;
    }

    public DictionaryElement forName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean check(Element e, String name, MessageReporter v) {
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

    public String keysList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Interface for dictionary elements. It associates an entry with a type.
     */
    public interface DictionaryElement {

        TargetPropertyType getType();
    }
}
