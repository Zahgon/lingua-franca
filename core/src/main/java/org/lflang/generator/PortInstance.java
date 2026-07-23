package org.lflang.generator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import org.lflang.MessageReporter;
import org.lflang.TimeValue;
import org.lflang.lf.Connection;
import org.lflang.lf.Input;
import org.lflang.lf.Output;
import org.lflang.lf.Parameter;
import org.lflang.lf.Port;
import org.lflang.lf.WidthSpec;
import org.lflang.lf.WidthTerm;

/**
 * Representation of a compile-time instance of a port. Like {@link ReactorInstance}, if one or more
 * parents of this port is a bank of reactors, then there will be more than one runtime instance
 * corresponding to this compile-time instance.
 *
 * <p>This may be a single port or a multiport. If it is a multiport, then one instance of this
 * PortInstance class represents all channels. If in addition any parent is a bank, then it
 * represents all channels of all bank members. The {@link #eventualDestinations()} and {@link
 * #eventualSources()} functions report the connectivity of all such channels as lists of {@link
 * SendRange} and {@link RuntimeRange} objects.
 *
 * @author Marten Lohstroh
 * @author Edward A. Lee
 * @ingroup Instances
 */
public class PortInstance extends TriggerInstance<Port> {

    /**
     * Create a runtime instance from the specified definition and with the specified parent that
     * instantiated it.
     *
     * @param definition The declaration in the AST.
     * @param parent The parent.
     */
    public PortInstance(Port definition, ReactorInstance parent) {
        this(definition, parent, null);
    }

    /**
     * Create a port instance from the specified definition and with the specified parent that
     * instantiated it.
     *
     * @param definition The declaration in the AST.
     * @param parent The parent.
     * @param messageReporter An error reporter, or null to throw exceptions.
     */
    public PortInstance(Port definition, ReactorInstance parent, MessageReporter messageReporter) {
        super(definition, parent);
        if (parent == null) {
            throw new NullPointerException("Cannot create a PortInstance with no parent.");
        }
        setInitialWidth(messageReporter);
    }

    //////////////////////////////////////////////////////
    //// Public methods
    public void clearCaches() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SendRange> eventualDestinations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RuntimeRange<PortInstance>> eventualSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SendRange> getDependentPorts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Connection> connectionsTo(PortInstance downstreamPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RuntimeRange<PortInstance>> getDependsOnPorts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Connection> connectionsFrom(PortInstance upstreamPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue minDelayFrom(PortInstance upstreamPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMultiport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordIndexForPortChannel(MixedRadixInt index, int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLevelUpperBound(MixedRadixInt index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////
    //// Protected fields.
    /**
     * Ranges of this port together with downstream ports that are connected directly to this port.
     * When there are multiple destinations, the destinations are listed in the order they appear in
     * connections in the parent reactor instance of this port (inside connections), followed by the
     * order in which they appear in the parent's parent (outside connections). The total of the
     * widths of these SendRanges is an integer multiple N >= 0 of the width of this port (this is
     * checked by the validator). Each channel of this port will be broadcast to N recipients (or, if
     * there are no connections to zero recipients).
     */
    List<SendRange> dependentPorts = new ArrayList<>();

    /**
     * Map from the ports listed in dependentPorts to the connection(s) to those ports.
     */
    Map<PortInstance, List<Connection>> downstreamConnections = new LinkedHashMap<>(1);

    /**
     * Upstream ports that are connected directly to this port, if there are any. For an ordinary
     * port, this set will have size 0 or 1. For a multiport, it can have a larger size. This
     * initially has capacity 1 because that is by far the most common case.
     */
    List<RuntimeRange<PortInstance>> dependsOnPorts = new ArrayList<>(1);

    /**
     * Map from the ports listed in dependsOnPorts to the connection(s) from those ports.
     */
    Map<PortInstance, List<Connection>> upstreamConnections = new LinkedHashMap<>(1);

    /**
     * Indicator of whether this is a multiport.
     */
    boolean isMultiport = false;

    //////////////////////////////////////////////////////
    //// Private methods.
    /**
     * Given a RuntimeRange, return a list of SendRange that describes the eventual destinations of
     * the given range. The sum of the total widths of the send ranges on the returned list will be an
     * integer multiple N of the total width of the specified range. Each returned SendRange has a
     * list of destination RuntimeRanges, each of which represents a port that has dependent
     * reactions. Intermediate ports with no dependent reactions are not listed.
     *
     * @param srcRange The source range.
     */
    private static List<SendRange> eventualDestinations(RuntimeRange<PortInstance> srcRange) {
        // Getting the destinations is more complex than getting the sources
        // because of multicast, where there is more than one connection statement
        // for a source of data. The strategy we follow here is to first get all
        // the ports that this port eventually sends to. Then, if needed, split
        // the resulting ranges so that the resulting list covers exactly
        // srcRange, possibly in pieces.  We make two passes. First, we build
        // a queue of ranges that may overlap, then we split those ranges
        // and consolidate their destinations.
        List<SendRange> result = new ArrayList<>();
        PriorityQueue<SendRange> queue = new PriorityQueue<>();
        PortInstance srcPort = srcRange.instance;
        // Start with, if this port has dependent reactions, then add it to
        // every range of the result.
        if (!srcRange.instance.dependentReactions.isEmpty()) {
            // This will be the final result if there are no connections.
            SendRange candidate = new SendRange(srcRange.instance, srcRange.start, srcRange.width, // No interleaving for this range.
            null, // No connection for this range.
            null);
            candidate.destinations.add(srcRange);
            queue.add(candidate);
        }
        // Need to find send ranges that overlap with this srcRange.
        for (SendRange wSendRange : srcPort.dependentPorts) {
            if (wSendRange.connection != null && (wSendRange.connection.getDelay() != null || wSendRange.connection.isPhysical())) {
                continue;
            }
            wSendRange = wSendRange.overlap(srcRange);
            if (wSendRange == null) {
                // This send range does not overlap with the desired range. Try the next one.
                continue;
            }
            for (RuntimeRange<PortInstance> dstRange : wSendRange.destinations) {
                // Recursively get the send ranges of that destination port.
                List<SendRange> dstSendRanges = eventualDestinations(dstRange);
                int sendRangeStart = 0;
                for (SendRange dstSend : dstSendRanges) {
                    queue.add(dstSend.newSendRange(wSendRange, sendRangeStart));
                    sendRangeStart += dstSend.width;
                }
            }
        }
        // Now check for overlapping ranges, constructing a new result.
        SendRange candidate = queue.poll();
        SendRange next = queue.poll();
        while (candidate != null) {
            if (next == null) {
                // No more candidates.  We are done.
                result.add(candidate);
                break;
            }
            if (candidate.start == next.start) {
                // Ranges have the same starting point. Need to merge them.
                if (candidate.width <= next.width) {
                    // Can use all of the channels of candidate.
                    // Import the destinations of next and split it.
                    for (RuntimeRange<PortInstance> destination : next.destinations) {
                        candidate.destinations.add(destination.head(candidate.width));
                    }
                    if (candidate.width < next.width) {
                        // The next range has more channels connected to this sender.
                        // Put it back on the queue an poll for a new next.
                        queue.add(next.tail(candidate.width));
                        next = queue.poll();
                    } else {
                        // We are done with next and can discard it.
                        next = queue.poll();
                    }
                } else {
                    // candidate is wider than next. Switch them and continue.
                    SendRange temp = candidate;
                    candidate = next;
                    next = temp;
                }
            } else {
                // Because the result list is sorted, next starts at
                // a higher channel than candidate.
                if (candidate.start + candidate.width <= next.start) {
                    // Can use candidate as is and make next the new candidate.
                    result.add(candidate);
                    candidate = next;
                    next = queue.poll();
                } else {
                    // Ranges overlap. Can use a truncated candidate and make its
                    // truncated version the new candidate.
                    result.add(candidate.head(next.start));
                    candidate = candidate.tail(next.start);
                }
            }
        }
        return result;
    }

    /**
     * Return a list of ranges of ports that send data to this port within the specified range. If
     * this port is directly written to by one more more reactions, then it is its own eventual source
     * and only this port will be represented in the result.
     *
     * <p>If this is not a multiport and is not within a bank, then the list will have only one item
     * and the range will have a total width of one. Otherwise, it will have enough items so that the
     * range widths add up to the width of this multiport multiplied by the total number of instances
     * within containing banks.
     *
     * <p>The ports listed are only ports that are written to by reactions, not relay ports that the
     * data may go through on the way.
     */
    private List<RuntimeRange<PortInstance>> eventualSources(RuntimeRange<PortInstance> range) {
        if (eventualSourceRanges == null) {
            // Cached result has not been created.
            eventualSourceRanges = new ArrayList<>();
            if (!dependsOnReactions.isEmpty()) {
                eventualSourceRanges.add(new RuntimeRange.Port(this));
            } else {
                var channelsCovered = 0;
                for (RuntimeRange<PortInstance> sourceRange : dependsOnPorts) {
                    // Check whether the sourceRange overlaps with the range.
                    if (channelsCovered + sourceRange.width >= range.start && channelsCovered < range.start + range.width) {
                        eventualSourceRanges.addAll(sourceRange.instance.eventualSources(sourceRange));
                    }
                    channelsCovered += sourceRange.width;
                }
            }
        }
        return eventualSourceRanges;
    }

    /**
     * Set the initial multiport width, if this is a multiport, from the widthSpec in the definition.
     * This will be set to -1 if the width cannot be determined.
     *
     * @param messageReporter For reporting errors.
     */
    private void setInitialWidth(MessageReporter messageReporter) {
        // If this is a multiport, determine the width.
        WidthSpec widthSpec = definition.getWidthSpec();
        if (widthSpec != null) {
            if (widthSpec.isOfVariableLength()) {
                String message = "Variable-width multiports not supported (yet): " + definition.getName();
                messageReporter.at(definition).error(message);
            } else {
                isMultiport = true;
                // Determine the initial width, if possible.
                // The width may be given by a parameter or even sum of parameters.
                width = 0;
                for (WidthTerm term : widthSpec.getTerms()) {
                    Parameter parameter = term.getParameter();
                    if (parameter != null) {
                        Integer parameterValue = parent.initialIntParameterValue(parameter);
                        // Only a Literal is supported.
                        if (parameterValue != null) {
                            width += parameterValue;
                        } else {
                            width = -1;
                            return;
                        }
                    } else if (term.getWidth() != 0) {
                        width += term.getWidth();
                    } else {
                        width = -1;
                        return;
                    }
                }
            }
        }
    }

    //////////////////////////////////////////////////////
    //// Private fields.
    /**
     * Cached list of destination ports with channel ranges.
     */
    private List<SendRange> eventualDestinationRanges;

    /**
     * Cached list of source ports with channel ranges.
     */
    private List<RuntimeRange<PortInstance>> eventualSourceRanges;

    /**
     * Indicator that we are clearing the caches.
     */
    private boolean clearingCaches = false;

    /**
     * The levels of the sub-ports of this.
     */
    private final Map<MixedRadixInt, Integer> levelUpperBounds = new HashMap<>();
}
