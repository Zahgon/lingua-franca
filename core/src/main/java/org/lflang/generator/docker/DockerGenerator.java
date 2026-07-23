package org.lflang.generator.docker;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.text.StringEscapeUtils;
import org.lflang.LocalStrings;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.generator.SubContext;
import org.lflang.target.property.BuildCommandsProperty;
import org.lflang.target.property.DockerProperty;
import org.lflang.target.property.DockerProperty.DockerOptions;
import org.lflang.target.property.FilesProperty;
import org.lflang.util.StringUtil;

/**
 * A class for generating docker files.
 *
 * @author Marten Lohstroh
 * @author Hou Seng Wong
 * @ingroup Docker
 */
public abstract class DockerGenerator {

    /**
     * Configuration for interactions with the filesystem.
     */
    protected final LFGeneratorContext context;

    /**
     * The constructor for the base docker file generation class.
     *
     * @param context The context of the code generator.
     */
    public DockerGenerator(LFGeneratorContext context) {
        this.context = context;
    }

    protected String generateDockerFileContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateRunForMakingExecutableDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateCopyForSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a RUN command for installing/checking build dependencies.
     */
    protected abstract String generateRunForInstallingDeps();

    /**
     * Return the default compile commands for the C docker container.
     */
    protected abstract List<String> defaultBuildCommands();

    protected List<String> getBuildCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> getPreBuildCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> getPostBuildCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateRunForBuild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateEntryPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateCopyOfExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateCopyOfScript() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateCopyOfUserFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> entryPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final List<String> getEntryPointCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The default list of commands to construct an ENTRYPOINT out of. Different for each target.
     */
    public abstract List<String> defaultEntryPoint();

    /**
     * Return the default base image.
     */
    public abstract String defaultImage();

    protected String builderBase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String runnerBase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the selected base image, or the default one if none was selected.
     */
    private String baseImage(String name, String defaultImage) {
        if (name != null && !name.isEmpty()) {
            return name;
        }
        return defaultImage;
    }

    public DockerData generateDockerData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DockerData generateDockerData(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DockerGenerator dockerGeneratorFactory(LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String argListToCommand(List<String> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
