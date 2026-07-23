package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.target.property.DockerProperty.DockerOptions;
import org.lflang.target.property.type.DictionaryType;
import org.lflang.target.property.type.DictionaryType.DictionaryElement;
import org.lflang.target.property.type.PrimitiveType;
import org.lflang.target.property.type.TargetPropertyType;
import org.lflang.target.property.type.UnionType;

/**
 * Directive to generate a Dockerfile. This is either a boolean, true or false, or a dictionary of
 * options.
 */
public final class DockerProperty extends TargetProperty<DockerOptions, UnionType> {

    /**
     * Singleton target property instance.
     */
    public static final DockerProperty INSTANCE = new DockerProperty();

    private DockerProperty() {
        super(UnionType.DOCKER_UNION);
    }

    @Override
    public DockerOptions initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DockerOptions fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected DockerOptions fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(DockerOptions value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Settings related to Docker options.
     */
    public record DockerOptions(boolean enabled, boolean noBuild, String builderBase, String runnerBase, String rti, String shell, String preBuildScript, String postBuildScript, String preRunScript, String envFile, String dockerConfigFile) {

        public static final String DEFAULT_SHELL = "/bin/sh";

        /**
         * String to indicate a local build of the rti.
         */
        public static final String LOCAL_RTI_IMAGE = "rti:local";

        public DockerOptions(boolean enabled) {
            this(enabled, false, "", "", LOCAL_RTI_IMAGE, DEFAULT_SHELL, "", "", "", "", "");
        }
    }

    /**
     * Docker options.
     *
     * @author Edward A. Lee
     */
    public enum DockerOption implements DictionaryElement {

        NO_BUILD("no-build", PrimitiveType.BOOLEAN),
        BUILDER_BASE("builder-base", PrimitiveType.STRING),
        ENV_FILE("env-file", PrimitiveType.STRING),
        RUNNER_BASE("runner-base", PrimitiveType.STRING),
        RTI_IMAGE("rti-image", PrimitiveType.STRING),
        PRE_BUILD_SCRIPT("pre-build-script", PrimitiveType.STRING),
        PRE_RUN_SCRIPT("pre-run-script", PrimitiveType.STRING),
        POST_BUILD_SCRIPT("post-build-script", PrimitiveType.STRING),
        DOCKER_CONFIG_FILE("docker-compose-override", PrimitiveType.STRING);

        public final PrimitiveType type;

        public final String option;

        DockerOption(String option, PrimitiveType type) {
            this.option = option;
            this.type = type;
        }

        public TargetPropertyType getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
