package org.lflang.ide;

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

/**
 * Initialization support for running Xtext languages as language servers.
 * @ingroup Infrastructure
 */
public class LFIdeSetup extends LFStandaloneSetup {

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
