package org.lflang.federated.generator;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.lflang.ast.FormattingUtil;
import org.lflang.generator.CodeBuilder;
import org.lflang.lf.Import;
import org.lflang.lf.Model;
import org.lflang.util.ImportUtil;

/**
 * Helper class to generate import statements for a federate.
 *
 * @author Soroush Bateni
 * @ingroup Federated
 */
public class FedImportEmitter {

    private static final Set<Import> visitedImports = new HashSet<>();

    String generateImports(FederateInstance federate, FederationFileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
