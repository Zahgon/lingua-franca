package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.TimeUnit;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.target.property.ClockSyncOptionsProperty.ClockSyncOptions;
import org.lflang.target.property.type.DictionaryType;
import org.lflang.target.property.type.DictionaryType.DictionaryElement;
import org.lflang.target.property.type.PrimitiveType;
import org.lflang.target.property.type.TargetPropertyType;

/**
 * Key-value pairs giving options for clock synchronization.
 */
public final class ClockSyncOptionsProperty extends TargetProperty<ClockSyncOptions, DictionaryType> {

    /**
     * Singleton target property instance.
     */
    public static final ClockSyncOptionsProperty INSTANCE = new ClockSyncOptionsProperty();

    private ClockSyncOptionsProperty() {
        super(DictionaryType.CLOCK_SYNC_OPTION_DICT);
    }

    @Override
    public ClockSyncOptions initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClockSyncOptions fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ClockSyncOptions fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(ClockSyncOptions value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Settings related to clock synchronization.
     */
    public static class ClockSyncOptions {

        /**
         * Dampen the adjustments to the clock synchronization offset by this rate. The default is 10.
         */
        public int attenuation = 10;

        /**
         * Whether to collect statistics while performing clock synchronization. This setting is only
         * considered when clock synchronization has been activated. The default is true.
         */
        public boolean collectStats = true;

        /**
         * Enable clock synchronization for federates on the same machine. Default is false.
         */
        public boolean localFederatesOn = false;

        /**
         * Interval at which clock synchronization is initiated by the RTI (will be passed to it as an
         * argument on the command-line). The default is 5 milliseconds.
         */
        public TimeValue period = new TimeValue(5, TimeUnit.MILLI);

        /**
         * Indicate the number of exchanges to be had per each clock synchronization round. See
         * /lib/core/federated/clock-sync.h for more details. The default is 10.
         */
        public int trials = 10;

        /**
         * Used to create an artificial clock synchronization error for the purpose of testing. The
         * default is null.
         */
        public TimeValue testOffset;
    }

    /**
     * Clock synchronization options.
     *
     * @author Marten Lohstroh
     */
    public enum ClockSyncOption implements DictionaryElement {

        ATTENUATION("attenuation", PrimitiveType.NON_NEGATIVE_INTEGER),
        LOCAL_FEDERATES_ON("local-federates-on", PrimitiveType.BOOLEAN),
        PERIOD("period", PrimitiveType.TIME_VALUE),
        TEST_OFFSET("test-offset", PrimitiveType.TIME_VALUE),
        TRIALS("trials", PrimitiveType.NON_NEGATIVE_INTEGER),
        COLLECT_STATS("collect-stats", PrimitiveType.BOOLEAN);

        public final PrimitiveType type;

        private final String description;

        ClockSyncOption(String alias, PrimitiveType type) {
            this.description = alias;
            this.type = type;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TargetPropertyType getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
