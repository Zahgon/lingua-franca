package org.lflang;

import com.google.inject.Guice;
import com.google.inject.Injector;

/**
 * Initialization support for running Xtext languages without Equinox extension registry.
 *
 * <p>See {@link LFRuntimeModule}, the base Guice module for LF services.
 *
 * @ingroup Infrastructure
 */
public class LFStandaloneSetup extends LFStandaloneSetupGenerated {

    protected static Injector injector;

    public static Injector doSetup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Injector createInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
