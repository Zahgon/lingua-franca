package org.lflang.generator;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/**
 * Representation of a permuted mixed radix (PMR) integer. A mixed radix number is a number
 * representation where each digit can have a distinct radix. The radixes are given by a list of
 * numbers, r0, r1, ... , rn, where r0 is the radix of the lowest-order digit and rn is the radix of
 * the highest order digit that has a specified radix.
 *
 * <p>A PMR is a mixed radix number that, when incremented, increments the digits in the order given
 * by the permutation matrix. For an ordinary mixed radix number, the permutation matrix is [0, 1,
 * ..., n-1]. The permutation matrix may be any permutation of these digits, [d0, d1, ..., dn-1], in
 * which case, when incremented, the d0 digit will be incremented first. If it overflows, it will be
 * set to 0 and the d1 digit will be incremented. If it overflows, the next digit is incremented. If
 * the last digit overflows, then the number wraps around so that all digits become zero.
 *
 * <p>This implementation realizes a finite set of numbers, where incrementing past the end of the
 * range wraps around to the beginning. As a consequence, the increment() function from any starting
 * point is guaranteed to eventually cover all possible values.
 *
 * <p>The {@link #toString()} method gives a string representation of the number where each digit is
 * represented by the string "d%r", where d is the digit and r is the radix. For example, the number
 * "1%2, 2%3, 1%4" has value 11, 1 + (2*2) + (1*2*3).
 *
 * @author Edward A. Lee
 * @ingroup Utilities
 */
public class MixedRadixInt {

    /**
     * Create a mixed radix number with the specified digits and radixes, which are given low-order
     * digits first. If there is one more digit than radixes, throw an exception.
     *
     * @param digits The digits, or null to get a zero-valued number.
     * @param radixes The radixes.
     * @param permutation The permutation matrix, or null for the default permutation.
     */
    public MixedRadixInt(List<Integer> digits, List<Integer> radixes, List<Integer> permutation) {
        if (radixes == null || (digits != null && digits.size() > radixes.size()) || (permutation != null && permutation.size() != radixes.size())) {
            throw new IllegalArgumentException("Invalid constructor arguments.");
        }
        this.radixes = ImmutableList.copyOf(radixes);
        if (digits != null) {
            this.digits = digits;
        } else {
            this.digits = new ArrayList<>(1);
            this.digits.add(0);
        }
        if (permutation != null) {
            // Check the permutation matrix.
            Set<Integer> indices = new HashSet<>();
            for (int p : permutation) {
                if (p < 0 || p >= radixes.size() || indices.contains(p)) {
                    throw new IllegalArgumentException("Permutation list is required to be a permutation of [0, 1, ... , n-1].");
                }
                indices.add(p);
            }
            this.permutation = permutation;
        }
    }

    /**
     * A zero-valued mixed radix number with just one digit will radix 1.
     */
    public static final MixedRadixInt ZERO = new MixedRadixInt(null, List.of(1), null);

    //////////////////////////////////////////////////////////
    //// Public methods
    public int get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int get(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getDigits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getPermutation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getRadixes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void increment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int magnitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numDigits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMagnitude(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MixedRadixInt copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////////
    //// Private variables
    private final ImmutableList<Integer> radixes;

    private final List<Integer> digits;

    private List<Integer> permutation;
}
