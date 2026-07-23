package org.lflang.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.eclipse.xtext.util.CancelIndicator;

/**
 * An abstraction for an external command
 *
 * This is a wrapper around ProcessBuilder which allows for a more convenient usage in our code
 * base.
 *
 * @ingroup Utilities
 */
public class LFCommand {

    /**
     * The period with which the cancel indicator is checked and the output and error streams are
     * forwarded.
     */
    private static final int PERIOD_MILLISECONDS = 200;

    /**
     * The maximum amount of time to wait for the forwarding of output and error streams to finish.
     */
    private static final int READ_TIMEOUT_MILLISECONDS = 1000;

    protected ProcessBuilder processBuilder;

    protected boolean didRun = false;

    protected ByteArrayOutputStream output = new ByteArrayOutputStream();

    protected ByteArrayOutputStream errors = new ByteArrayOutputStream();

    protected boolean quiet;

    /**
     * Construct an LFCommand that executes the command carried by `pb`.
     */
    protected LFCommand(ProcessBuilder pb, boolean quiet) {
        this.processBuilder = pb;
        this.quiet = quiet;
    }

    public String getOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> command() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public File directory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Collect as much output as possible from `in` without blocking, print it to `print`
     * if not quiet, and store it in `store`.
     */
    private void collectOutput(InputStream in, ByteArrayOutputStream store, PrintStream print) {
        byte[] buffer = new byte[64];
        int len;
        do {
            try {
                // This depends on in.available() being
                //  greater than zero if data is available
                //  (so that all data is collected)
                //  and upper-bounded by maximum number of
                //  bytes that can be read without blocking.
                //  Only the latter of these two conditions
                //  is guaranteed by the spec.
                len = in.read(buffer, 0, Math.min(in.available(), buffer.length));
                if (len > 0) {
                    store.write(buffer, 0, len);
                    if (!quiet)
                        print.write(buffer, 0, len);
                }
            } catch (IOException e) {
                e.printStackTrace();
                break;
            }
        } while (// Do not necessarily continue
        len > 0);
        // to EOF (len == -1) because a blocking read
        // operation is hard to interrupt.
    }

    /**
     * Handle user cancellation if necessary, and handle any output from `process` otherwise.
     *
     * @param process a `Process`
     * @param cancelIndicator a flag indicating whether a cancellation of `process` is requested
     *     directly to stderr and stdout).
     */
    private void poll(Process process, CancelIndicator cancelIndicator) {
        if (cancelIndicator != null && cancelIndicator.isCanceled()) {
            process.descendants().forEach(ProcessHandle::destroyForcibly);
            process.destroyForcibly();
        } else {
            collectOutput(process.getInputStream(), output, System.out);
            collectOutput(process.getErrorStream(), errors, System.err);
        }
    }

    public int run(CancelIndicator cancelIndicator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnvironmentVariables(Map<String, String> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnvironmentVariable(String variableName, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void replaceEnvironmentVariable(String variableName, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQuiet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVerbose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LFCommand get(final String cmd, final List<String> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LFCommand get(final String cmd, final List<String> args, boolean quiet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LFCommand get(final String cmd, final List<String> args, boolean quiet, Path dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for matches to the given command by following the PATH environment variable.
     *
     * @param command A command for which to search.
     * @return The file locations of matches to the given command.
     */
    private static List<File> findCommand(final String command) {
        final String whichCmd = System.getProperty("os.name").startsWith("Windows") ? "where" : "which";
        final ProcessBuilder whichBuilder = new ProcessBuilder(List.of(whichCmd, command));
        try {
            Process p = whichBuilder.start();
            if (p.waitFor() != 0)
                return null;
            return Arrays.stream(new String(p.getInputStream().readAllBytes()).split("\n")).map(String::strip).map(File::new).filter(File::canExecute).collect(Collectors.toList());
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Attempt to start the execution of this command.
     *
     * <p>First collect a list of paths where the executable might be found, then select an executable
     * that successfully executes from the list of paths. Return the `Process` instance that is
     * the result of a successful execution, or `null` if no successful execution happened.
     *
     * @return The `Process` that is started by this command, or `null` in case of
     *     failure.
     */
    private Process startProcess() {
        ArrayDeque<String> commands = new ArrayDeque<>();
        List<File> matchesOnPath = findCommand(processBuilder.command().get(0));
        if (matchesOnPath != null) {
            matchesOnPath.stream().map(File::toString).forEach(commands::addLast);
        }
        while (true) {
            try {
                return processBuilder.start();
            } catch (IOException e) {
                if (commands.isEmpty()) {
                    e.printStackTrace();
                    return null;
                }
            }
            processBuilder.command().set(0, commands.removeFirst());
        }
    }

    private static boolean checkIfCommandIsExecutableWithBash(final String command, final Path dir) {
        // check first if bash is installed
        if (findCommand("bash") == null) {
            return false;
        }
        // then try to find command with bash
        final ProcessBuilder bashBuilder = new ProcessBuilder(List.of("bash", "--login", "-c", String.format("\"which %s\"", command)));
        bashBuilder.directory(dir.toFile());
        try {
            int bashReturn = bashBuilder.start().waitFor();
            return bashReturn == 0;
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
