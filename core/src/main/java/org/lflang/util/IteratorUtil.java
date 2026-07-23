package org.lflang.util;

import java.util.Iterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * A utility class for Iterator.
 *
 * @author Marten Lohstroh
 * @author Hokeun Kim
 * @ingroup Utilities
 */
public final class IteratorUtil {

    private IteratorUtil() {
        // Don't let anyone instantiate this class.
    }

    public static <T> Stream<T> asStream(Iterator<T> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, S> Stream<S> asFilteredStream(Iterator<T> iterator, Class<S> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> asStream(Iterator<T> iterator, boolean parallel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Iterable<T> asIterable(Iterator<T> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
