package org.lflang.cli;

import de.cau.cs.kieler.klighd.Klighd;
import de.cau.cs.kieler.klighd.LightDiagramServices;
import de.cau.cs.kieler.klighd.setup.KlighdStandaloneSetup;
import java.nio.file.Path;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.emf.ecore.resource.Resource;
import org.lflang.lf.Model;
import org.lflang.util.FileUtil;
import picocli.CommandLine.Command;

/**
 * Command lin tool for generating diagrams from Lingua Franca programs.
 *
 * @author Christian Menard
 * @ingroup CLI
 */
@Command(name = "lfd", // Enable usageHelp (--help) and versionHelp (--version) options.
mixinStandardHelpOptions = true, versionProvider = VersionProvider.class)
public class Lfd extends CliBase {

    @Override
    public void doRun() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(Io io, final String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
