package org.lflang.generator.python;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.lflang.FileConfig;
import org.lflang.MessageReporter;
import org.lflang.generator.CodeMap;
import org.lflang.generator.DiagnosticReporting;
import org.lflang.generator.DiagnosticReporting.Strategy;
import org.lflang.generator.Position;
import org.lflang.generator.Range;
import org.lflang.generator.ValidationStrategy;
import org.lflang.util.LFCommand;

/**
 * A validator for generated Python code.
 *
 * @author Peter Donovan
 * @ingroup Generator
 */
public class PythonValidator extends org.lflang.generator.Validator {

    /**
     * The pattern that diagnostics from the Python compiler typically follow.
     */
    private static final Pattern DIAGNOSTIC_MESSAGE_PATTERN = Pattern.compile("(\\*\\*\\*)?\\s*File \"(?<path>.*?\\.py)\", line (?<line>\\d+)");

    /**
     * The pattern typically followed by the message that typically follows the main diagnostic line.
     */
    private static final Pattern MESSAGE = Pattern.compile("\\w*Error: .*");

    /**
     * An alternative pattern that at least some diagnostics from the Python compiler may follow.
     */
    private static final Pattern ALT_DIAGNOSTIC_MESSAGE_PATTERN = Pattern.compile(".*Error:.*line (?<line>\\d+)\\)");

    /**
     * The JSON parser.
     */
    private static final ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private final Set<String> protoNames;

    /**
     * The message format of Pylint's JSON output.
     */
    // Unused fields are included for completeness.
    @SuppressWarnings({ "FieldCanBeLocal", "unused" })
    private static final class PylintMessage {

        private String type;

        private String module;

        private String obj;

        private Integer line;

        private Integer column;

        private Integer endLine;

        private Integer endColumn;

        private Path path;

        private String symbol;

        private String message;

        private String messageId;

        public void setType(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setModule(String module) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setObj(String obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setLine(int line) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setColumn(int column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEndLine(int endLine) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEndColumn(int endColumn) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPath(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSymbol(String symbol) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setMessage(String message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonProperty("message-id")
        public void setMessageId(String messageId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Position getStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Position getEnd() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Path getPath(Path relativeTo) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DiagnosticSeverity getSeverity() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final Pattern PylintNoNamePattern = Pattern.compile("Instance of '(?<name>\\w+)' has no .*");

    private final FileConfig fileConfig;

    private final MessageReporter messageReporter;

    private final ImmutableMap<Path, CodeMap> codeMaps;

    /**
     * Initialize a `PythonValidator` for a build process using `fileConfig` and report
     * errors to `errorReporter`.
     *
     * @param fileConfig The file configuration of this build.
     * @param messageReporter The reporter to which diagnostics should be sent.
     * @param codeMaps A mapping from generated file paths to code maps that map them back to LF
     *     sources.
     * @param protoNames The names of any protocol buffer message types that are used in the LF
     *     program being built.
     */
    public PythonValidator(FileConfig fileConfig, MessageReporter messageReporter, Map<Path, CodeMap> codeMaps, Set<String> protoNames) {
        super(messageReporter, codeMaps);
        this.fileConfig = fileConfig;
        this.messageReporter = messageReporter;
        this.codeMaps = ImmutableMap.copyOf(codeMaps);
        this.protoNames = ImmutableSet.copyOf(protoNames);
    }

    @Override
    protected Collection<ValidationStrategy> getPossibleStrategies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Pair<Strategy, Strategy> getBuildReportingStrategies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
