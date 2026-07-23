package org.lflang;

import org.lflang.lf.Time;

/**
 * Represents an amount of time (a duration).
 *
 * @author Marten Lohstroh
 * @author Clément Fournier - TU Dresden, INSA Rennes
 * @ingroup Utilities
 */
public final class TimeValue implements Comparable<TimeValue> {

    /**
     * The maximum value of this type. This is approximately equal to 292 years.
     */
    public static final TimeValue MAX_VALUE = new TimeValue(Long.MAX_VALUE, TimeUnit.NANO);

    /**
     * The minimum value of this type.
     */
    public static final TimeValue MIN_VALUE = new TimeValue(Long.MIN_VALUE, TimeUnit.NANO);

    /**
     * A time value equal to zero.
     */
    public static final TimeValue ZERO = new TimeValue(0, null);

    /**
     * A time value representing NEVER, which is less than any other time value.
     */
    public static final TimeValue NEVER = new TimeValue(Long.MIN_VALUE, TimeUnit.NANO);

    /**
     * A time value representing FOREVER which is greater than any other time value.
     */
    public static final TimeValue FOREVER = new TimeValue(Long.MAX_VALUE, TimeUnit.NANO);

    /**
     * Primitive numerical representation of this time value, to be interpreted in terms the
     * associated time unit.
     */
    public final long time;

    /**
     * Units associated with this time value. May be null.
     */
    public final TimeUnit unit;

    /**
     * Maximum size of a deadline in primitive representation. NOTE: if we were to use an unsigned
     * data type this would be 0xFFFFFFFFFFFF
     */
    public static final long MAX_LONG_DEADLINE = Long.decode("0x7FFFFFFFFFFF");

    /**
     * Create a new time value.
     *
     * @param time The time value.
     * @param unit The unit of the time value.
     * @throws IllegalArgumentException If time is non-zero and the unit is null.
     */
    public TimeValue(long time, TimeUnit unit) {
        if (unit == null && time != 0) {
            throw new IllegalArgumentException("Non-zero time values must have a unit");
        }
        this.time = time;
        this.unit = unit;
    }

    /**
     * Create a new time value.
     *
     * @param time The time AST node..
     * @throws IllegalArgumentException If time is non-zero and the unit is null.
     */
    public TimeValue(Time time) {
        if (time == null || time.getNever() != null) {
            this.time = Long.MIN_VALUE;
            this.unit = TimeUnit.NANO;
        } else if (time.getForever() != null) {
            this.time = Long.MAX_VALUE;
            this.unit = TimeUnit.NANO;
        } else {
            this.time = time.getInterval();
            this.unit = TimeUnit.fromName(time.getUnit());
        }
    }

    @Override
    public boolean equals(Object t1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(TimeValue t1, TimeValue t2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long makeNanosecs(long time, TimeUnit unit) {
        if (unit == null) {
            // == 0, see constructor.
            return time;
        }
        switch(unit) {
            case NANO:
                return time;
            case MICRO:
                return time * 1000;
            case MILLI:
                return time * 1_000_000;
            case SECOND:
                return time * 1_000_000_000;
            case MINUTE:
                return time * 60_000_000_000L;
            case HOUR:
                return time * 3_600_000_000_000L;
            case DAY:
                return time * 86_400_000_000_000L;
            case WEEK:
                return time * 604_800_016_558_522L;
        }
        throw new AssertionError("unreachable");
    }

    public boolean isEarlierThan(TimeValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(TimeValue o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMagnitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeUnit getUnit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long toNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue fromNanoSeconds(long ns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue max(TimeValue t1, TimeValue t2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue min(TimeValue t1, TimeValue t2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue add(TimeValue b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue subtract(TimeValue b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
