package org.lflang.generator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Represents a range in a document. Ranges have a natural ordering that respects their start
 * position(s) only.
 *
 * @ingroup Utilities
 */
public class Range implements Comparable<Range> {

    public static final Pattern PATTERN = Pattern.compile(String.format("Range: \\[(?<start>%s), (?<end>%s)\\)", Position.removeNamedCapturingGroups(Position.PATTERN), Position.removeNamedCapturingGroups(Position.PATTERN)));

    /**
     * The start of the Range (INCLUSIVE).
     */
    private final Position start;

    /**
     * The end of the Range (EXCLUSIVE).
     */
    private final Position end;

    /* ------------------------- PUBLIC METHODS -------------------------- */
    /**
     * Initializes a Range that starts at `startInclusive` and ends at, but does not include,
     * `endExclusive`.
     *
     * @param startInclusive the start of the range (inclusive)
     * @param endExclusive the end of the range (exclusive)
     */
    public Range(Position startInclusive, Position endExclusive) {
        assert startInclusive.compareTo(endExclusive) <= 0 : "endExclusive cannot precede startInclusive";
        start = startInclusive;
        end = endExclusive;
    }

    public Position getStartInclusive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Position getEndExclusive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Range o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Position p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Range fromString(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Range fromString(String s, Position relativeTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Range degenerateRange(Position p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
