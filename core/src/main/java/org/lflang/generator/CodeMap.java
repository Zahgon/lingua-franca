package org.lflang.generator;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.util.LineAndColumn;
import org.lflang.lf.ParameterReference;
import org.lflang.util.FileUtil;

/**
 * Encapsulate data about the correspondence between ranges of generated code and ranges of a Lingua
 * Franca file.
 *
 * @ingroup Utilities
 */
public class CodeMap {

    public static class Correspondence {

        // This pattern has the markers "/* */", which some languages use as line comments. This does
        // not
        //  represent any serious effort to embed the string representation of this object in generated
        // code
        //  without introducing a syntax error. Instead, it is done simply because it is easy.
        private static final Pattern PATTERN = Pattern.compile(String.format("/\\*Correspondence: (?<lfRange>%s) \\-> (?<generatedRange>%s)" + " \\(verbatim=(?<verbatim>true|false); src=(?<path>%s)\\)\\*/", Position.removeNamedCapturingGroups(Range.PATTERN), Position.removeNamedCapturingGroups(Range.PATTERN), ".*?"));

        private final Path path;

        private final Range lfRange;

        private final Range generatedRange;

        private final boolean verbatim;

        /**
         * Instantiates a Correspondence between `lfRange` at `path` and `generatedRange` in the
         * generated file associated with this Correspondence.
         *
         * @param path a path to an LF source file
         * @param lfRange a range in the given LF file
         * @param generatedRange the range of generated code associated with `lfRange`
         */
        private Correspondence(Path path, Range lfRange, Range generatedRange, boolean verbatim) {
            this.path = path;
            this.lfRange = lfRange;
            this.generatedRange = generatedRange;
            this.verbatim = verbatim;
        }

        public Path getPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Range getLfRange() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Range getGeneratedRange() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Correspondence fromString(String s, Position relativeTo) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String tag(EObject astNode, String representation, boolean verbatim) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Return the `eResource` associated with the given AST node. This is a dangerous
         * operation which can cause an unrecoverable error.
         */
        private static Resource bestEffortGetEResource(EObject astNode) {
            if (astNode instanceof ParameterReference pri) {
                return pri.getParameter().eResource();
            }
            return astNode.eResource();
        }

        /**
         * Make a best-effort attempt to find the index of a near substring whose first line is expected
         * to be an exact substring of `s`. Return 0 upon failure.
         *
         * @param s an arbitrary string
         * @param imperfectSubstring an approximate substring of `s`
         * @return the index of `imperfectSubstring` within `s`
         */
        private static int indexOf(String s, String imperfectSubstring) {
            String firstLine = imperfectSubstring.lines().findFirst().orElse("");
            return Math.max(0, s.indexOf(firstLine));
        }
    }

    /**
     * The content of the generated file represented by this.
     */
    private final String generatedCode;

    /**
     * A mapping from Lingua Franca source paths to mappings from ranges in the generated file
     * represented by this to ranges in Lingua Franca files.
     */
    private final Map<Path, NavigableMap<Range, Range>> map;

    /**
     * A mapping from Lingua Franca source paths to mappings from ranges in the generated file
     * represented by this to whether those ranges are copied verbatim from the source.
     */
    private final Map<Path, Map<Range, Boolean>> isVerbatimByLfSourceByRange;

    /* ------------------------- PUBLIC METHODS -------------------------- */
    public static CodeMap fromGeneratedCode(String internalGeneratedCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGeneratedCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Path> lfSourcePaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Position adjusted(Path lfFile, Position generatedFilePosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range adjusted(Path lfFile, Range generatedFileRange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int firstNonWhitespace(int line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ------------------------- PRIVATE METHODS ------------------------- */
    private CodeMap(String generatedCode, Map<Path, NavigableMap<Range, Range>> map, Map<Path, Map<Range, Boolean>> isVerbatimByLfSourceByRange) {
        this.generatedCode = generatedCode;
        this.map = map;
        this.isVerbatimByLfSourceByRange = isVerbatimByLfSourceByRange;
    }

    /**
     * Removes serialized Correspondences from `line` and updates `map` according to those
     * Correspondences.
     *
     * @param line a line of generated code
     * @param zeroBasedLineIndex the index of the given line
     * @param map a map that stores Correspondences
     * @return the line of generated code with all Correspondences removed
     */
    private static String processGeneratedLine(String line, int zeroBasedLineIndex, Map<Path, NavigableMap<Range, Range>> map, Map<Path, Map<Range, Boolean>> isVerbatimByLfSourceByRange) {
        Matcher matcher = Correspondence.PATTERN.matcher(line);
        StringBuilder cleanedLine = new StringBuilder();
        int lastEnd = 0;
        while (matcher.find()) {
            cleanedLine.append(line, lastEnd, matcher.start());
            Correspondence c = Correspondence.fromString(matcher.group(), Position.fromZeroBased(zeroBasedLineIndex, cleanedLine.length()));
            if (!map.containsKey(c.path))
                map.put(c.path, new TreeMap<>());
            map.get(c.path).put(c.generatedRange, c.lfRange);
            if (!isVerbatimByLfSourceByRange.containsKey(c.path))
                isVerbatimByLfSourceByRange.put(c.path, new HashMap<>());
            isVerbatimByLfSourceByRange.get(c.path).put(c.generatedRange, c.verbatim);
            lastEnd = matcher.end();
        }
        cleanedLine.append(line.substring(lastEnd));
        return cleanedLine.toString();
    }
}
