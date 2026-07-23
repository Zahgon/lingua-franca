package org.lflang.analyses.statespace;

import java.util.PriorityQueue;

/**
 * An event queue implementation that sorts events in the order of _time tags_ and _trigger names_
 * based on the implementation of compareTo() in the Event class.
 */
public class EventQueue extends PriorityQueue<Event> {

    @Override
    public boolean add(Event e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
