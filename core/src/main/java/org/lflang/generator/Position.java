package org.lflang.generator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A position in a document, including line and column. This position may be relative to some
 * position other than the origin.
 *
 * @author Peter Donovan
 * @ingroup Utilities
 */
public class Position implements Comparable<Position> {

    public static final Pattern PATTERN = Pattern.compile("\\((?<line>[0-9]+), (?<column>[0-9]+)\\)");

    public static final Position ORIGIN = Position.fromZeroBased(0, 0);

    private static final Pattern LINE_SEPARATOR = Pattern.compile("(\n)|(\r)|(\r\n)");

    private final int line;

    private final int column;

    /* ------------------------  CONSTRUCTORS  -------------------------- */
    public static Position fromZeroBased(int line, int column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Position fromOneBased(int line, int column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Position displacementOf(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Position fromOffset(int offset, String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new Position with the given line and column numbers.
     *
     * @param line the zero-based line number
     * @param column the zero-based column number
     */
    private Position(int line, int column) {
        // Assertions about whether line and column are
        // non-negative are deliberately omitted. Positions
        // can be relative.
        this.line = line;
        this.column = column;
    }

    /* -----------------------  PUBLIC METHODS  ------------------------- */
    public int getOneBasedLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOneBasedColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getZeroBasedLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getZeroBasedColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Position plus(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Position plus(Position other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Position minus(Position other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Position o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Position fromString(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String removeNamedCapturingGroups(Pattern regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
