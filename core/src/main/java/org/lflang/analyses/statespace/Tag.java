package org.lflang.analyses.statespace;

import org.lflang.TimeValue;

/**
 * Class representing a logical time tag, which is a pair that consists of a timestamp (type long)
 * and a microstep (type long).
 */
public class Tag implements Comparable<Tag> {

    public final long timestamp;

    public final long microstep;

    // Whether the tag is FOREVER into the future.
    public final boolean forever;

    public Tag(long timestamp, long microstep, boolean forever) {
        this.timestamp = timestamp;
        this.microstep = microstep;
        this.forever = forever;
    }

    @Override
    public int compareTo(Tag t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
