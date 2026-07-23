package org.lflang.generator.docker;

import java.util.List;
import org.lflang.generator.LFGeneratorContext;

/**
 * Generates the docker file related code for the Python target.
 *
 * @author Hou Seng Wong
 * @ingroup Docker
 */
public class PythonDockerGenerator extends CDockerGenerator {

    public static final String DEFAULT_BASE_IMAGE = "python:3.10-alpine";

    public PythonDockerGenerator(LFGeneratorContext context) {
        super(context);
    }

    @Override
    public String defaultImage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String generateCopyOfExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> defaultEntryPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
