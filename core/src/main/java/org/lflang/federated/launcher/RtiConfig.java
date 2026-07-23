package org.lflang.federated.launcher;

import java.nio.file.Path;
import org.lflang.FileConfig;

/**
 * Class for storing configuration settings pertaining to the RTI.
 *
 * @author Marten Lohstroh
 * @ingroup Federated
 */
public class RtiConfig {

    private Path directory;

    /**
     * The host on which the RTI process is to be spawned.
     */
    private String host;

    /**
     * The port on which to connect to the RTI process.
     */
    private int port;

    /**
     * The username used to gain access to the host where the RTI is to be spawned.
     */
    private String user;

    /**
     * Construct a new RTI configuration with all options set to their defaults.
     */
    public RtiConfig() {
        this.directory = Path.of("LinguaFrancaRemote");
        this.host = "localhost";
        this.port = 0;
    }

    public Path getDirectory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRtiBinPath(FileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDirectory(Path directory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHost(String host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPort(int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUser(String user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
