package org.lflang;

import static org.eclipse.emf.common.util.URI.createFileURI;
import com.google.inject.Provider;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.function.Consumer;
import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.resource.XtextResourceSet;
import org.lflang.generator.GeneratorUtils;
import org.lflang.util.FileUtil;
import org.lflang.util.LFCommand;

/**
 * Base class that governs the interactions between code generators and the file system.
 *
 * @author Marten Lohstroh
 * @ingroup Utilities
 */
public abstract class FileConfig {

    // Public static fields.
    public static final String DEFAULT_SRC_DIR = "src";

    /**
     * Default name of the directory to store binaries in.
     */
    public static final String DEFAULT_BIN_DIR = "bin";

    /**
     * Default name of the directory to store generated sources in.
     */
    public static final String DEFAULT_SRC_GEN_DIR = "src-gen";

    /**
     * Default name of the directory to store generated verification models in.
     */
    public static final String DEFAULT_MODEL_GEN_DIR = "mod-gen";

    // Public fields.
    /**
     * The directory in which to put binaries, if the code generator produces any.
     */
    public final Path binPath;

    /**
     * The name of the main reactor, which has to match the file name (without the `.lf` extension).
     */
    public final String name;

    /**
     * The directory that is the root of the package in which the .lf source file resides. This path
     * is determined differently depending on whether the compiler is invoked through the IDE or from
     * the command line. In the former case, the package is the project root that the source resides
     * in. In the latter case, it is the parent directory of the nearest `src` directory up the
     * hierarchy, if there is one, or just the `outPath` if there is none. It is recommended to
     * always keep the sources in a `src` directory regardless of the workflow, in which case
     * the output behavior will be identical irrespective of the way the compiler is invoked.
     */
    public final Path srcPkgPath;

    /**
     * The file containing the main source code. This is the Eclipse eCore view of the file, which is
     * distinct from the XText view of the file and the OS view of the file.
     */
    public final Resource resource;

    /**
     * If running in an Eclipse IDE, the iResource refers to the IFile representing the Lingua Franca
     * program. This is the XText view of the file, which is distinct from the Eclipse eCore view of
     * the file and the OS view of the file.
     *
     * This is null if running outside an Eclipse IDE.
     */
    public final IResource iResource;

    /**
     * The full path to the file containing the .lf file including the full filename with the .lf
     * extension.
     */
    public final Path srcFile;

    /**
     * The directory in which the source .lf file was found.
     */
    public final Path srcPath;

    /**
     * Indicate whether the bin directory should be hierarchical.
     */
    public final boolean useHierarchicalBin;

    // Protected fields.
    /**
     * Path representation of srcGenRoot, the root directory for generated sources.
     */
    protected Path srcGenBasePath;

    /**
     * The directory in which to put the generated sources. This takes into account the location of
     * the source file relative to the package root. Specifically, if the source file is x/y/Z.lf
     * relative to the package root, then the generated sources will be put in x/y/Z relative to
     * srcGenBasePath.
     */
    protected Path srcGenPath;

    /**
     * Path representation of the root directory for generated verification models.
     */
    protected Path modelGenBasePath;

    /**
     * The directory in which to put the generated verification models.
     */
    protected Path modelGenPath;

    // private fields
    /**
     * The parent of the directory designated for placing generated sources into (`./src-gen` by
     * default). Additional directories (such as `bin` or `build`) should be created as
     * siblings of the directory for generated sources, which means that such directories should be
     * created relative to the path assigned to this class variable.
     *
     * The generated source directory is specified in the IDE
     * (`Project Properties->LF->Compiler->Output Folder`).
     * When invoking the standalone compiler, the output
     * path is specified directly using the `-o` or `--output-path` option.
     */
    private final Path outPath;

    /**
     * The directory that denotes the root of the package to which the generated sources belong. Even
     * if the target language does not have a notion of packages, this directory groups all files
     * associated with a single main reactor. of packages.
     */
    private final Path srcGenPkgPath;

    public FileConfig(Resource resource, Path srcGenBasePath, boolean useHierarchicalBin) throws IOException {
        this.resource = resource;
        this.useHierarchicalBin = useHierarchicalBin;
        this.srcFile = FileUtil.toPath(this.resource);
        this.srcPath = srcFile.getParent();
        this.srcPkgPath = getPkgPath(resource);
        this.srcGenBasePath = srcGenBasePath;
        this.name = FileUtil.nameWithoutExtension(this.srcFile);
        this.srcGenPath = srcGenBasePath.resolve(getSubPkgPath(srcPath)).resolve(name);
        this.srcGenPkgPath = this.srcGenPath;
        this.outPath = srcGenBasePath.getParent();
        Path binRoot = outPath.resolve(DEFAULT_BIN_DIR);
        this.binPath = useHierarchicalBin ? binRoot.resolve(getSubPkgPath(srcPath)) : binRoot;
        this.modelGenBasePath = outPath.resolve(DEFAULT_MODEL_GEN_DIR);
        this.modelGenPath = modelGenBasePath.resolve(getSubPkgPath(srcPath)).resolve(name);
        this.iResource = FileUtil.getIResource(resource);
    }

    public Path getDirectory(Resource r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getOutPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getSrcGenPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getSrcGenBasePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getSrcGenPkgPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getSrcGenRoot(IFileSystemAccess2 fsa) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Path getSubPkgPath(Path srcPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getModelGenBasePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getModelGenPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doClean() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Path getPkgPath(Resource resource) {
        if (resource.getURI().isPlatform()) {
            // We are in the RCA.
            Path srcFile = FileUtil.toPath(resource);
            for (IProject r : ResourcesPlugin.getWorkspace().getRoot().getProjects()) {
                Path p = Paths.get(r.getLocation().toFile().getAbsolutePath());
                Path f = srcFile.toAbsolutePath();
                if (f.startsWith(p)) {
                    return p;
                }
            }
        }
        return findPackageRoot(FileUtil.toPath(resource), s -> {
        });
    }

    public static Path findPackageRoot(final Path input, final Consumer<String> printWarning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LFCommand getCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getExecutableExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Resource getResource(File file, Provider<ResourceSet> resourceSetProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Resource getResource(Path path, XtextResourceSet xtextResourceSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
