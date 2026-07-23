package org.lflang.analyses.statespace;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.lflang.TimeUnit;
import org.lflang.TimeValue;
import org.lflang.generator.ActionInstance;
import org.lflang.generator.PortInstance;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.RuntimeRange;
import org.lflang.generator.SendRange;
import org.lflang.generator.TimerInstance;
import org.lflang.generator.TriggerInstance;
import org.lflang.lf.Expression;
import org.lflang.lf.Time;
import org.lflang.lf.Variable;

/**
 * (EXPERIMENTAL) Explores the state space of an LF program. Use with caution since this is
 * experimental code.
 */
public class StateSpaceExplorer {

    // Instantiate an empty state space diagram.
    public StateSpaceDiagram diagram = new StateSpaceDiagram();

    // Indicate whether a back loop is found in the state space.
    // A back loop suggests periodic behavior.
    public boolean loopFound = false;

    /**
     * Instantiate a global event queue. We will use this event queue to symbolically simulate the
     * logical timeline. This simulation is also valid for runtime implementations that are federated
     * or relax global barrier synchronization, since an LF program defines a unique logical timeline
     * (assuming all reactions behave _consistently_ throughout the execution).
     */
    public EventQueue eventQ = new EventQueue();

    /**
     * The main reactor instance based on which the state space is explored.
     */
    public ReactorInstance main;

    // Constructor
    public StateSpaceExplorer(ReactorInstance main) {
        this.main = main;
    }

    public void addInitialEvents(ReactorInstance reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void explore(Tag horizon, boolean findLoop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
