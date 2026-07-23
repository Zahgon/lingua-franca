package org.lflang.generator;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.xbase.lib.IteratorExtensions;
import org.lflang.MessageReporter;
import org.lflang.generator.LFGeneratorContext.Mode;
import org.lflang.lf.Action;
import org.lflang.lf.ActionOrigin;
import org.lflang.lf.ImportedReactor;
import org.lflang.lf.Instantiation;
import org.lflang.lf.Reactor;
import org.lflang.lf.TargetDecl;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.KeepaliveProperty;

/**
 * A helper class with functions that may be useful for code generators. This is created to ease our
 * transition from Xtend and possibly Eclipse. All functions in this class should instead be in
 * GeneratorUtils.kt, but Eclipse cannot handle Kotlin files.
 *
 * @ingroup Generator
 */
public class GeneratorUtils {

    private GeneratorUtils() {
        // utility class
    }

    public static TargetDecl findTargetDecl(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void accommodatePhysicalActionsIfPresent(Set<Resource> resources, boolean setsKeepAliveOptionAutomatically, TargetConfig targetConfig, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Iterable<T> findAll(Resource resource, Class<T> nodeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<Resource> getResources(Iterable<Reactor> reactors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Collect all resources associated with reactor through class inheritance.
     */
    private static void addInheritedResources(Reactor reactor, Set<Resource> resources, Set<Reactor> visitedReactors) {
        // Skip if we've already processed this reactor
        if (reactor == null || visitedReactors.contains(reactor)) {
            return;
        }
        visitedReactors.add(reactor);
        resources.add(reactor.eResource());
        // Process superclasses - each reactor may have different superclasses even if in the same file
        for (var s : reactor.getSuperClasses()) {
            Reactor superReactor = null;
            if (s instanceof ImportedReactor i) {
                superReactor = i.getReactorClass();
            } else if (s instanceof Reactor r) {
                superReactor = r;
            }
            if (superReactor != null) {
                addInheritedResources(superReactor, resources, visitedReactors);
            }
        }
    }

    public static void refreshProject(Resource resource, Mode compilerMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isHostWindows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean canGenerate(Boolean errorsOccurred, Instantiation mainDef, MessageReporter messageReporter, LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
