package org.lflang.generator.docker;

import java.util.List;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.target.property.DockerProperty;
import org.lflang.target.property.DockerProperty.DockerOptions;
import org.lflang.target.property.TracingProperty;

/**
 * A docker-compose configuration generator for a federated program.
 *
 * @author Marten Lohstroh
 * @ingroup Docker
 */
public class FedDockerComposeGenerator extends DockerComposeGenerator {

    /**
     * The host on which to run the rti.
     */
    private final String rtiHost;

    /**
     * The name of this federation.
     */
    private final String containerName;

    private final String rtiImage;

    public FedDockerComposeGenerator(LFGeneratorContext context, String rtiHost) {
        super(context);
        this.rtiHost = rtiHost;
        this.containerName = context.getFileConfig().name;
        this.rtiImage = context.getTargetConfig().get(DockerProperty.INSTANCE).rti();
    }

    @Override
    protected String generateDockerServices(List<DockerData> services) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getServiceDescription(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getServiceName(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getBuildContext(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getContainerName(DockerData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
