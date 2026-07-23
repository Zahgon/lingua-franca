package org.lflang.ast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.ToLongFunction;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.eclipse.emf.ecore.EObject;
import org.lflang.lf.Model;
import org.lflang.target.Target;

/**
 * Utility functions that determine the specific behavior of the LF formatter.
 *
 * @author Peter Donovan
 * @author Billy Bao
 * @ingroup Utilities
 */
public class FormattingUtil {

    /**
     * The minimum number of columns that should be allotted to a comment. This is relevant in case of
     * high indentation/small wrapLength.
     */
    private static final int MINIMUM_COMMENT_WIDTH_IN_COLUMNS = 15;

    /**
     * Match a multiline comment.
     */
    private static final Pattern MULTILINE_COMMENT = Pattern.compile("\\s*/\\*\\v?(\\V*\\v+)*\\V*");

    /**
     * The number of spaces to prepend to a line per indentation level.
     */
    private static final int INDENTATION = 2;

    public static final int DEFAULT_LINE_LENGTH = 100;

    static final int MAX_WHITESPACE_USED_FOR_ALIGNMENT = 20;

    static final long BADNESS_PER_CHARACTER_VIOLATING_LINE_LENGTH = 20;

    static final long BADNESS_PER_LEVEL_OF_COMMENT_DISPLACEMENT = 1000;

    static final long BADNESS_PER_NEWLINE = 1;

    public static String render(Model object, int lineLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<EObject, String> renderer(Target target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String render(EObject object, int lineLength, Target target, boolean codeMapTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Infer the target language of the object.
     */
    private static Target inferTarget(EObject object) {
        if (object instanceof Model model) {
            var targetDecl = ASTUtils.targetDecl(model);
            if (targetDecl != null) {
                return Target.fromDecl(targetDecl);
            }
        }
        throw new IllegalArgumentException("Unable to determine target based on given EObject.");
    }

    public static String render(Model object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the number of characters appearing in columns exceeding `lineLength`.
     */
    private static ToLongFunction<String> countCharactersViolatingLineLength(int lineLength) {
        return s -> s.lines().mapToInt(it -> Math.max(0, it.length() - lineLength)).sum();
    }

    private static long countNewlines(String s) {
        return s.lines().count();
    }

    static String lineWrapComments(List<String> comments, int width, String singleLineCommentPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap lines. Do not merge lines that start with weird characters.
     */
    private static String lineWrapComment(String comment, int width, String singleLineCommentPrefix) {
        var multiline = MULTILINE_COMMENT.matcher(comment).matches();
        comment = comment.strip().replaceAll("(^|(?<=\n))\\h*(/\\*+|//|#)", "");
        if (!multiline)
            return comment.isBlank() ? "" : comment.replaceAll("(^|(?<=\n))\s*(?=\\w)", " ").replaceAll("^|(?<=\n)", singleLineCommentPrefix);
        width = Math.max(width, MINIMUM_COMMENT_WIDTH_IN_COLUMNS);
        var stripped = comment.replaceAll("\\s*\\*/$", "").replaceAll("(?<=(\\r\\n|\\r|\\n))\\h*(\\*|//|#)\\h?(\\h*)", "$3").strip();
        var preformatted = false;
        StringBuilder result = new StringBuilder(stripped.length() * 2);
        for (var part : stripped.split("```")) {
            result.append(preformatted ? part.lines().skip(1).map(it -> " * " + it).collect(Collectors.joining("\n", "\n * ```\n", "\n * ```\n")) : lineWrapComment(Arrays.stream(part.split("(\n\\s*){2,}")).map(s -> Arrays.stream(s.split("(\\r\\n|\\r|\\n)\\h*(?=[@#$%^&*\\-+=:;<>/])"))).map(stream -> stream.map(s -> s.replaceAll("\\s+", " "))).map(Stream::toList).toList(), width, " * "));
            preformatted = !preformatted;
        }
        if (result.indexOf("\n") == -1) {
            String singleLineRepresentation = String.format("/** %s */", result.substring(result.indexOf(" * ") + 3));
            if (singleLineRepresentation.length() <= width)
                return singleLineRepresentation;
        }
        return String.format("/**\n%s\n */", result);
    }

    /**
     * Wrap lines.
     *
     * @param paragraphs A list of lists of subparagraphs.
     * @param width The preferred maximum number of columns per line.
     * @param linePrefix A string to prepend to each line of comment.
     */
    private static String lineWrapComment(List<List<String>> paragraphs, int width, String linePrefix) {
        int widthAfterPrefix = Math.max(width - linePrefix.length(), MINIMUM_COMMENT_WIDTH_IN_COLUMNS);
        return paragraphs.stream().map(paragraph -> wrapLines(paragraph, widthAfterPrefix).map(s -> (linePrefix + s.stripLeading()).stripTrailing()).collect(Collectors.joining("\n"))).collect(Collectors.joining(String.format("\n%s\n", linePrefix.stripTrailing())));
    }

    /**
     * Wrap a given paragraph.
     */
    private static Stream<String> wrapLines(List<String> subparagraphs, int width) {
        var ret = new ArrayList<String>();
        for (String s : subparagraphs) {
            int numCharactersProcessed = 0;
            while (numCharactersProcessed + width < s.length()) {
                // try to wrap at space
                int breakAt = s.lastIndexOf(' ', numCharactersProcessed + width);
                // if unable to find space in limit, extend to the first space we find
                if (breakAt < numCharactersProcessed) {
                    breakAt = s.indexOf(' ', numCharactersProcessed + width);
                }
                if (breakAt < numCharactersProcessed)
                    breakAt = s.length();
                ret.add(s.substring(numCharactersProcessed, breakAt));
                numCharactersProcessed = breakAt + 1;
            }
            if (numCharactersProcessed < s.length())
                ret.add(s.substring(numCharactersProcessed));
        }
        return ret.stream();
    }

    static boolean placeComment(List<String> comment, List<String> components, int i, int width, boolean keepCommentsOnSameLine, String singleLineCommentPrefix, int startColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
