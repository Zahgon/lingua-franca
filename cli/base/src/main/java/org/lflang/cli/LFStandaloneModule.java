package org.lflang.cli;

import com.google.inject.Binder;
import com.google.inject.Module;
import java.util.Objects;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.impl.EValidatorRegistryImpl;
import org.eclipse.xtext.validation.ValidationMessageAcceptor;
import org.lflang.LFRuntimeModule;
import org.lflang.MessageReporter;

/**
 * Module that is only available when running LFC as a standalone program.
 *
 * @see LFRuntimeModule
 * @ingroup CLI
 */
public class LFStandaloneModule implements Module {

    // Note that xtext's base module classes has broken support
    // for @Provides, which would allow us to bind this field.
    // So we directly implement Module, instead of extending eg LFRuntimeModule.
    private final ReportingBackend helper;

    private final Io io;

    public LFStandaloneModule(ReportingBackend helper, Io io) {
        this.helper = Objects.requireNonNull(helper);
        this.io = Objects.requireNonNull(io);
    }

    @Override
    public void configure(Binder binder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
