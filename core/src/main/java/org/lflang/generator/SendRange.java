package org.lflang.generator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.lflang.lf.Connection;

/**
 * Class representing a range of a port that sources data together with a list of destination ranges
 * of other ports that should all receive the same data sent in this range. All ranges in the
 * destinations list have widths that are an integer multiple N of this range but not necessarily
 * the same start offsets.
 *
 * <p>This class and subclasses are designed to be immutable. Modifications always return a new
 * RuntimeRange.
 *
 * @author Edward A. Lee
 * @ingroup Instances
 */
public class SendRange extends RuntimeRange.Port {

    /**
     * Create a new send range.
     *
     * @param instance The instance over which this is a range of.
     * @param start The starting index.
     * @param width The width.
     * @param interleaved A list of parents that are interleaved or null if none.
     * @param connection The connection that establishes this send or null if not unique or none.
     */
    public SendRange(PortInstance instance, int start, int width, Set<ReactorInstance> interleaved, Connection connection) {
        super(instance, start, width, interleaved);
        this.connection = connection;
    }

    /**
     * Create a new send range representing sending from the specified src to the specified dst. This
     * preserves the interleaved status of both the src and dst.
     *
     * @param src The source range.
     * @param dst The destination range.
     * @param interleaved A list of parents that are interleaved or null if none.
     * @param connection The connection that establishes this send or null if not unique or none.
     */
    public SendRange(RuntimeRange<PortInstance> src, RuntimeRange<PortInstance> dst, Set<ReactorInstance> interleaved, Connection connection) {
        super(src.instance, src.start, src.width, interleaved);
        destinations.add(dst);
        _interleaved.addAll(src._interleaved);
        this.connection = connection;
    }

    //////////////////////////////////////////////////////////
    //// Public variables
    /**
     * The connection that establishes this relationship or null if not unique or none.
     */
    public final Connection connection;

    /**
     * The list of destination ranges to which this broadcasts.
     */
    public final List<RuntimeRange<PortInstance>> destinations = new ArrayList<>();

    //////////////////////////////////////////////////////////
    //// Public methods
    public void addDestination(RuntimeRange<PortInstance> dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(RuntimeRange<?> o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumberOfDestinationReactors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SendRange head(int newWidth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SendRange overlap(RuntimeRange<?> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SendRange tail(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////////
    //// Protected methods
    protected SendRange newSendRange(SendRange srcRange, int srcRangeOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////////
    //// Private variables
    // Never access this directly.
    private int _numberOfDestinationReactors = -1;
}
