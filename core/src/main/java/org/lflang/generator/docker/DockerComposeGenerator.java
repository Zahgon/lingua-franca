package org.lflang.generator.docker;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.apache.commons.text.StringEscapeUtils;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.target.property.DockerProperty;
import org.lflang.util.FileUtil;
import org.lflang.util.LFCommand;

/**
 * Code generator for docker-compose configurations.
 *
 * @author Marten Lohstroh
 * @author Steven Wong
 * @ingroup Docker
 */
public class DockerComposeGenerator {

    /**
     * Context of the code generator.
     */
    protected final LFGeneratorContext context;

    public DockerComposeGenerator(LFGeneratorContext context) {
        this.context = context;
    }

    protected String generateDockerNetwork(String networkName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String generateDockerServices(List<DockerData> services) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getServiceDescription(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getEnvironmentFile() {
        var file = context.getTargetConfig().get(DockerProperty.INSTANCE).envFile();
        if (!file.isEmpty()) {
            return "env_file: \"%s\"".formatted(StringEscapeUtils.escapeXSI(file));
        }
        return "";
    }

    protected String getServiceName(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getBuildContext(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getContainerName(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDockerComposeFile(List<DockerData> services) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDockerComposeFile(List<DockerData> services, String networkName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createLauncher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean buildIfRequested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
