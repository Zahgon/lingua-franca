package org.lflang.federated.generator;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.emf.ecore.resource.Resource;
import org.lflang.FileConfig;
import org.lflang.target.property.CmakeIncludeProperty;
import org.lflang.target.property.CmakeInitIncludeProperty;
import org.lflang.target.property.FilesProperty;
import org.lflang.target.property.ProtobufsProperty;
import org.lflang.target.property.TracePluginProperty;
import org.lflang.util.FileUtil;

/**
 * A subclass of {@see FileConfig} that extends the base functionality to add support for compiling
 * federated LF programs.
 *
 * @author Soroush Bateni
 * @ingroup Federated
 */
public class FederationFileConfig extends FileConfig {

    public FederationFileConfig(Resource resource, Path srcGenBasePath, boolean useHierarchicalBin) throws IOException {
        super(resource, srcGenBasePath, useHierarchicalBin);
    }

    public FederationFileConfig(FileConfig fileConfig) throws IOException {
        super(fileConfig.resource, fileConfig.getSrcGenBasePath(), fileConfig.useHierarchicalBin);
    }

    public Path getGenPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getSrcPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Path getSrcGenPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getRtiSrcGenPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getRtiBinPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getFedGenPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getFedBinPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doClean() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void relativizePaths(FederateTargetConfig targetConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Relativize each segment of a semicolon-separated path list (CMake list syntax).
     *
     * @param cmakePathList Semicolon-separated paths to relativize.
     */
    private String relativizeSemicolonSeparatedPaths(String cmakePathList) {
        String[] segments = cmakePathList.split(";");
        List<String> result = new ArrayList<>();
        for (String segment : segments) {
            result.add(relativizePath(Paths.get(segment.trim())));
        }
        return String.join(";", result);
    }

    /**
     * Relativize each path in the given list.
     *
     * @param paths The paths to relativize.
     */
    private List<String> relativizePathList(List<String> paths) {
        List<String> tempList = new ArrayList<>();
        paths.forEach(f -> tempList.add(relativizePath(Paths.get(f))));
        return tempList;
    }

    /**
     * Relativize a single path, but only if it points to a local resource in the project (i.e., not
     * on the class path).
     *
     * @param path The path to relativize.
     */
    private String relativizePath(Path path) {
        if (FileUtil.findInPackage(path, this) == null) {
            return String.valueOf(path);
        } else {
            Path resolvedPath = this.srcPath.resolve(path).toAbsolutePath();
            return this.getSrcPath().relativize(resolvedPath).toString();
        }
    }
}
