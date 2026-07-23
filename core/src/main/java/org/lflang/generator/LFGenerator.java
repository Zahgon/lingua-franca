package org.lflang.generator;

import com.google.inject.Inject;
import com.google.inject.Injector;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.generator.AbstractGenerator;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;
import org.eclipse.xtext.util.RuntimeIOException;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.federated.generator.FedASTUtils;
import org.lflang.federated.generator.FedGenerator;
import org.lflang.federated.generator.FederationFileConfig;
import org.lflang.generator.c.CFileConfig;
import org.lflang.generator.c.CGenerator;
import org.lflang.generator.cpp.CppFileConfig;
import org.lflang.generator.cpp.CppGenerator;
import org.lflang.generator.python.PyFileConfig;
import org.lflang.generator.python.PythonGenerator;
import org.lflang.generator.rust.RustFileConfig;
import org.lflang.generator.rust.RustGenerator;
import org.lflang.generator.ts.TSFileConfig;
import org.lflang.generator.ts.TSGenerator;
import org.lflang.scoping.LFGlobalScopeProvider;
import org.lflang.target.Target;

/**
 * Generates code from your model files on save.
 *
 * @ingroup Generator
 */
public class LFGenerator extends AbstractGenerator {

    @Inject
    private LFGlobalScopeProvider scopeProvider;

    @Inject
    private Injector injector;

    // Indicator of whether generator errors occurred.
    protected boolean generatorErrorsOccurred = false;

    public static FileConfig createFileConfig(Resource resource, Path srcGenBasePath, boolean useHierarchicalBin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a generator object for the given target.
     */
    private GeneratorBase createGenerator(LFGeneratorContext context) {
        final Target target = Target.fromDecl(ASTUtils.targetDecl(context.getFileConfig().resource));
        assert target != null;
        return switch(target) {
            case C ->
                new CGenerator(context, false);
            case CCPP ->
                new CGenerator(context, true);
            case Python ->
                new PythonGenerator(context);
            case CPP ->
                new CppGenerator(context, scopeProvider);
            case TS ->
                new TSGenerator(context);
            case Rust ->
                new RustGenerator(context, scopeProvider);
            case UC ->
                throw new RuntimeException("Please refer to www.github.com/lf-lang/reactor-uc for code-generation for the uC" + " target.");
        };
    }

    @Override
    public void doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean errorsOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
