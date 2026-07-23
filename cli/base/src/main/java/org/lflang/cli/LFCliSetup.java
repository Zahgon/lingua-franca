package org.lflang.cli;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.Key;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.xtext.XtextPackage;
import org.eclipse.xtext.resource.impl.BinaryGrammarResourceFactoryImpl;
import org.eclipse.xtext.util.Modules2;
import org.lflang.LFRuntimeModule;
import org.lflang.LFStandaloneSetup;
import org.lflang.ide.LFIdeModule;
import org.lflang.ide.LFIdeSetup;

/**
 * Setup for Cli module registration.
 *
 * @author Soeren Domroes
 * @ingroup CLI
 */
public class LFCliSetup extends LFStandaloneSetup {

    protected ReportingBackend reporter;

    protected Io io;

    public LFCliSetup(ReportingBackend reporter, Io io) {
        this.reporter = reporter;
        this.io = io;
    }

    public static Injector doSetup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Injector createInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Injector createInjectorAndDoEMFRegistration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
