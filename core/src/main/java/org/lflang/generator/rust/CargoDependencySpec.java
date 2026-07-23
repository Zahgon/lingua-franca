package org.lflang.generator.rust;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import org.eclipse.emf.ecore.EObject;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.InvalidLfSourceException;
import org.lflang.lf.Array;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.target.property.type.TargetPropertyType;
import org.lflang.util.StringUtil;

/**
 * Info about a cargo dependency. See {@link org.lflang.target.property.CargoDependenciesProperty}.
 *
 * @author Clément Fournier - TU Dresden, INSA Rennes
 * @ingroup Generator
 */
public class CargoDependencySpec {

    private final String version;

    private String gitRepo;

    private String rev;

    private String gitTag;

    private String localPath;

    private final Set<String> features;

    CargoDependencySpec(String version, String gitRepo, String rev, String gitTag, String localPath, List<String> features) {
        this.version = StringUtil.removeQuotes(version);
        this.gitRepo = gitRepo;
        this.rev = rev;
        this.gitTag = gitTag;
        this.localPath = StringUtil.removeQuotes(localPath);
        this.features = new HashSet<>();
        if (features != null) {
            this.features.addAll(features);
        }
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGitRepo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGitRepo(String gitRepo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRev(String rev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalPath(String localPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, CargoDependencySpec> parseAll(Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static CargoDependencySpec parseValue(KeyValuePair pair) {
        // note that we hardcode the value because RustEmitterBase is a
        // kotlin class and we can't depend on it to use a constant.
        boolean isRuntimeCrate = pair.getName().equals("reactor_rt");
        return parseValue(pair.getValue(), isRuntimeCrate);
    }

    /**
     * Parse an element into a CargoDependencySpec. This is used for values of the {@link
     * TargetProperty#CARGO_DEPENDENCIES} map.
     *
     * @throws InvalidLfSourceException If the element is somehow invalid
     */
    private static CargoDependencySpec parseValue(Element element, boolean isRuntimeCrate) {
        if (element.getLiteral() != null) {
            return new CargoDependencySpec(element.getLiteral(), null, null, null, null, null);
        } else if (element.getKeyvalue() != null) {
            String version = null;
            String localPath = null;
            String gitRepo = null;
            String rev = null;
            String tag = null;
            List<String> features = null;
            for (KeyValuePair pair : element.getKeyvalue().getPairs()) {
                String name = pair.getName();
                if ("features".equals(name)) {
                    Array array = pair.getValue().getArray();
                    if (array == null) {
                        throw new InvalidLfSourceException(pair.getValue(), "Expected an array of strings for key '" + name + "'");
                    }
                    features = array.getElements().stream().map(ASTUtils::elementToSingleString).map(StringUtil::removeQuotes).collect(Collectors.toList());
                    continue;
                }
                String literal = pair.getValue().getLiteral();
                if (literal == null) {
                    throw new InvalidLfSourceException(pair.getValue(), "Expected string literal for key '" + name + "'");
                }
                switch(name) {
                    case "version" ->
                        version = literal;
                    case "git" ->
                        gitRepo = literal;
                    case "rev" ->
                        rev = literal;
                    case "tag" ->
                        tag = literal;
                    case "path" ->
                        localPath = literal;
                    default ->
                        throw new InvalidLfSourceException(pair, "Unknown key: '" + name + "'");
                }
            }
            if (isRuntimeCrate || version != null || localPath != null || gitRepo != null) {
                return new CargoDependencySpec(version, gitRepo, rev, tag, localPath, features);
            } else {
                throw new InvalidLfSourceException(element.getKeyvalue(), "Must specify one of 'version', 'path', or 'git'");
            }
        }
        throw new InvalidLfSourceException(element, "Expected string or dictionary");
    }

    public static Element extractSpec(CargoDependencySpec spec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void addKvp(KeyValuePairs pairs, String name, String value) {
        if (value == null) {
            return;
        }
        KeyValuePair kvp = LfFactory.eINSTANCE.createKeyValuePair();
        kvp.setName(name);
        kvp.setValue(ASTUtils.toElement(value));
        pairs.getPairs().add(kvp);
    }

    /**
     * The property type for the
     */
    public static final class CargoDependenciesPropertyType implements TargetPropertyType {

        public static final TargetPropertyType INSTANCE = new CargoDependenciesPropertyType();

        public CargoDependenciesPropertyType() {
        }

        @Override
        public boolean validate(Element e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean check(Element element, String name, MessageReporter v) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
