/* Custom global scope provider for Lingua Franca. */
/**
 * **********
 *  Copyright (c) 2019, The University of California at Berkeley.
 *  Redistribution and use in source and binary forms, with or without modification,
 *  are permitted provided that the following conditions are met:
 *  1. Redistributions of source code must retain the above copyright notice,
 *     this list of conditions and the following disclaimer.
 *  2. Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND ANY
 *  EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF
 *  MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL
 *  THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 *  SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 *  PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 *  INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT,
 *  STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF
 *  THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 * *************
 */
package org.lflang.scoping;

import com.google.common.base.Splitter;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.LinkedHashSet;
import java.util.Set;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.EcoreUtil2;
import org.eclipse.xtext.resource.IResourceDescription;
import org.eclipse.xtext.scoping.impl.ImportUriGlobalScopeProvider;
import org.eclipse.xtext.util.IResourceScopeCache;
import org.lflang.LFResourceDescriptionStrategy;
import org.lflang.lf.LfPackage;

/**
 * Global scope provider that limits access to only those files that were explicitly imported.
 *
 * <p>Adapted from Xtext manual, Chapter 8.7.
 *
 * @author Marten Lohstroh
 * @see <a href="https://www.eclipse.org/Xtext/documentation/2.6.0/Xtext%20Documentation.pdf">xtext
 *     doc</a>
 */
public class LFGlobalScopeProvider extends ImportUriGlobalScopeProvider {

    /**
     * Splitter used to process user-data annotations of Model nodes.
     */
    static final Splitter SPLITTER = Splitter.on(LFResourceDescriptionStrategy.DELIMITER);

    static final String IMPORTED_URIS = "IMPORTED_URIS";

    static final String IMPORTED_RESOURCES = "IMPORTED_RESOURCES";

    @Inject
    private IResourceDescription.Manager descriptionManager;

    @Inject
    private IResourceScopeCache cache;

    @Override
    protected LinkedHashSet<URI> getImportedUris(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Resource> getImportedResources(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected URI resolve(String uriStr, Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Set<Resource> getImportedResources(Resource resource, LinkedHashSet<URI> uniqueImportURIs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
