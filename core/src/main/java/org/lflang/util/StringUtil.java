package org.lflang.util;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Utilities to manipulate strings.
 *
 * @author Clément Fournier
 * @ingroup Utilities
 */
public final class StringUtil {

    /**
     * Matches the boundary of a camel-case word. That's a zero-length match.
     */
    private static final Pattern CAMEL_WORD_BOUNDARY = Pattern.compile("(?<![A-Z])(?=[A-Z])|(?<=[A-Z])(?=[A-Z][a-z])");

    private StringUtil() {
        // utility class
    }

    public static String camelToSnakeCase(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String removeQuotes(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasQuotes(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String trimCodeBlock(String code, int firstLineToConsider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int getWhitespacePrefix(String code, int firstLineToConsider) {
        String[] codeLines = code.split("(\r\n?)|\n");
        int minLength = Integer.MAX_VALUE;
        for (int j = firstLineToConsider; j < codeLines.length; j++) {
            String line = codeLines[j];
            for (var i = 0; i < line.length(); i++) {
                if (!Character.isWhitespace(line.charAt(i))) {
                    minLength = Math.min(minLength, i);
                    break;
                }
            }
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static String addDoubleQuotes(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> String joinObjects(List<T> things, String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String normalizeEol(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
