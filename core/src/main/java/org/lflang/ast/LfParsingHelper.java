package org.lflang.ast;

import com.google.inject.Inject;
import com.google.inject.Injector;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.resource.XtextResource;
import org.eclipse.xtext.resource.XtextResourceSet;
import org.lflang.LFStandaloneSetup;
import org.lflang.lf.Model;

/**
 * Utility to parse LF classes. Not static so that we can reuse the injector, as dependency
 * injection takes a lot of time.
 *
 * @author Clément Fournier
 * @ingroup Utilities
 */
public class LfParsingHelper {

    private final Injector injector = new LFStandaloneSetup().createInjectorAndDoEMFRegistration();

    @Inject
    XtextResourceSet resourceSet;

    public Model parse(Path file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Model parse(String fileContents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Model parseSourceAsIfInDirectory(Path directory, String sourceText) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
