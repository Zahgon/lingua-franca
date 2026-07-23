package org.lflang.generator.docker;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.generator.c.CCompiler;
import org.lflang.generator.c.CFileConfig;
import org.lflang.target.Target;

/**
 * Generate the docker file related code for the C and CCpp target.
 *
 * @author Hou Seng Wong
 * @author Marten Lohstroh
 * @ingroup Docker
 */
public class CDockerGenerator extends DockerGenerator {

    /**
     * The constructor for the base docker file generation class.
     *
     * @param context The context of the code generator.
     */
    public CDockerGenerator(LFGeneratorContext context) {
        super(context);
    }

    public static final String DEFAULT_BASE_IMAGE = "alpine:latest";

    @Override
    public String defaultImage() {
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
}
