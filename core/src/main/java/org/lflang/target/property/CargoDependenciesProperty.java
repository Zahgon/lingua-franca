package org.lflang.target.property;

import java.util.HashMap;
import java.util.Map;
import org.lflang.MessageReporter;
import org.lflang.generator.InvalidLfSourceException;
import org.lflang.generator.rust.CargoDependencySpec;
import org.lflang.generator.rust.CargoDependencySpec.CargoDependenciesPropertyType;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;

/**
 * Dependency specifications for Cargo. This property looks like this:
 *
 * ```
 * cargo-dependencies: {
 *    // Name-of-the-crate: "version"
 *    rand: "0.8",
 *    // Equivalent to using an explicit map:
 *    rand: {
 *      version: "0.8"
 *    },
 *    // The map allows specifying more details
 *    rand: {
 *      // A path to a local unpublished crate.
 *      // Note 'path' is mutually exclusive with 'version'.
 *      path: "/home/me/Git/local-rand-clone"
 *    },
 *    rand: {
 *      version: "0.8",
 *      // you can specify cargo features
 *      features: ["some-cargo-feature",]
 *    }
 * }
 * ```
 */
public final class CargoDependenciesProperty extends TargetProperty<Map<String, CargoDependencySpec>, CargoDependenciesPropertyType> {

    /**
     * Singleton target property instance.
     */
    public static final CargoDependenciesProperty INSTANCE = new CargoDependenciesProperty();

    private CargoDependenciesProperty() {
        super(new CargoDependenciesPropertyType());
    }

    @Override
    public Map<String, CargoDependencySpec> initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Map<String, CargoDependencySpec> fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Map<String, CargoDependencySpec> fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(Map<String, CargoDependencySpec> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
