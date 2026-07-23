package org.lflang.generator;

import static org.eclipse.lsp4j.DiagnosticSeverity.Error;
import static org.eclipse.lsp4j.DiagnosticSeverity.Warning;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.util.LFCommand;

/**
 * A factory class responsible for creating commands for use by the LF code generators.
 *
 * <p>In addition to the basic functionality of LFCommand, this class additionally ensures that
 * error messages (or optionally warnings) are shown when a command is not found and that certain
 * environment variables are set (see {@link #createCommand}).
 *
 * @ingroup Generator
 */
public class GeneratorCommandFactory {

    protected final MessageReporter messageReporter;

    protected final FileConfig fileConfig;

    protected boolean quiet = false;

    public GeneratorCommandFactory(MessageReporter messageReporter, FileConfig fileConfig) {
        this.messageReporter = Objects.requireNonNull(messageReporter);
        this.fileConfig = Objects.requireNonNull(fileConfig);
    }

    /// enable quiet mode (command output is not printed)
    public void setQuiet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /// enable verbose mode (command output is printed)
    public void setVerbose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LFCommand createCommand(String cmd, List<String> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LFCommand createCommand(String cmd, List<String> args, boolean failOnError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LFCommand createCommand(String cmd, List<String> args, Path dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LFCommand createCommand(String cmd, List<String> args, Path dir, boolean failOnError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
