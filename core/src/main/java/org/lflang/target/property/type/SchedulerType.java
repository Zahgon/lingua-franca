package org.lflang.target.property.type;

import com.google.common.collect.ImmutableList;
import java.nio.file.Path;
import java.util.List;
import org.lflang.target.property.type.SchedulerType.Scheduler;

public class SchedulerType extends OptionsType<Scheduler> {

    @Override
    protected Class<Scheduler> enumClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Supported schedulers.
     *
     * @author Soroush Bateni
     */
    public enum Scheduler {

        // Non-preemptive
        NP(false),
        ADAPTIVE(false, List.of(Path.of("scheduler_adaptive.c"), Path.of("worker_assignments.h"), Path.of("worker_states.h"), Path.of("data_collection.h"))),
        // Global EDF non-preemptive
        GEDF_NP(true),
        // Global EDF non-preemptive with chain ID
        GEDF_NP_CI(true);

        /**
         * Indicate whether the scheduler prioritizes reactions by deadline.
         */
        private final boolean prioritizesDeadline;

        /**
         * Relative paths to files required by this scheduler.
         */
        private final List<Path> relativePaths;

        Scheduler(boolean prioritizesDeadline) {
            this(prioritizesDeadline, null);
        }

        Scheduler(boolean prioritizesDeadline, List<Path> relativePaths) {
            this.prioritizesDeadline = prioritizesDeadline;
            this.relativePaths = relativePaths;
        }

        public boolean prioritizesDeadline() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<Path> getRelativePaths() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Scheduler getDefault() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getSchedulerCompileDef() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
