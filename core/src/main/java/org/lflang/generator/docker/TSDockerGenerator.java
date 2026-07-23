package org.lflang.generator.docker;

import java.util.List;
import org.lflang.generator.LFGeneratorContext;

/**
 * Generates the docker file related code for the Typescript target.
 *
 * @author Hou Seng Wong
 * @author Marten Lohstroh
 * @ingroup Docker
 */
public class TSDockerGenerator extends DockerGenerator {

    /**
     * Construct a new Docker generator.
     */
    public TSDockerGenerator(LFGeneratorContext context) {
        super(context);
    }

    @Override
    protected String generateCopyOfExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String generateRunForMakingExecutableDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String generateCopyForSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> defaultEntryPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String generateRunForInstallingDeps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> defaultBuildCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String defaultImage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
