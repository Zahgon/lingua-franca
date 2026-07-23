package org.lflang.util;

import java.util.Arrays;
import org.eclipse.xtext.xbase.lib.Procedures.Procedure1;

/**
 * Average asynchronously reported numbers and do something with them.
 * @ingroup Utilities
 */
public class Averager {

    private final int n;

    private final int[] reports;

    /**
     * Create an averager of reports from `n` processes.
     */
    public Averager(int n) {
        this.n = n;
        reports = new int[n];
    }

    public synchronized void report(int id, int x, Procedure1<Integer> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
