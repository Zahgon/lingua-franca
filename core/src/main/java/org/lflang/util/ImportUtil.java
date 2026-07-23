package org.lflang.util;

import java.nio.file.Path;
import java.nio.file.Paths;
import org.eclipse.emf.ecore.resource.Resource;

/**
 * Utility class for handling package-related URIs in the context of LF (Lingua Franca) libraries.
 * This class provides methods to build URIs for accessing library files based on their location in
 * a project structure, specifically targeting the "build/lfc_include" directory for library
 * inclusion.
 * @ingroup Utilities
 */
public class ImportUtil {

    public static String buildPackageURI(String uriStr, Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path buildPackageURIfromSrc(String uriStr, String root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
