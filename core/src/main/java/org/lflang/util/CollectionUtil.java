package org.lflang.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * Utilities to manipulate collections.
 *
 * <p>Most of these methods are using specialized collection implementations (possibly unmodifiable)
 * for small collection sizes. No guarantee is made on the mutability of the collections returned
 * from these functions, meaning, callers should always assume they are unmodifiable. Functions that
 * take a collection parameter as input to produce a new one with a transformation require the input
 * collection to have been obtained from one of the utility functions of this class in the first
 * place.
 *
 * @ingroup Utilities
 */
public class CollectionUtil {

    public static <T> Set<T> plus(Set<T> set, T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> Map<K, V> plus(Map<K, V> map, K k, V v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> void removeFromValues(Map<K, Set<V>> map, V valueToRemove) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply a transform to the values of the map. If the mapping function returns null, the entry is
     * removed.
     */
    private static <K, V> void mapValuesInPlace(Map<K, V> map, Function<V, V> mapper) {
        Iterator<Entry<K, V>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            Entry<K, V> e = iterator.next();
            V existing = e.getValue();
            V mapped = mapper.apply(existing);
            if (mapped == null) {
                iterator.remove();
            } else if (mapped != existing) {
                e.setValue(mapped);
            }
        }
    }

    public static <T> Set<T> minus(Set<T> set, T eltToRemove) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> Map<K, V> compute(Map<K, V> map, K k, BiFunction<K, V, V> computation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Set<T> copy(Set<T> set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Set<T> immutableSetOf(T first, T... rest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
