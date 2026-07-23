package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.target.property.CoordinationOptionsProperty.CoordinationOptions;
import org.lflang.target.property.type.DictionaryType;
import org.lflang.target.property.type.DictionaryType.DictionaryElement;
import org.lflang.target.property.type.PrimitiveType;
import org.lflang.target.property.type.TargetPropertyType;

/**
 * Key-value pairs giving options for clock synchronization.
 */
public final class CoordinationOptionsProperty extends TargetProperty<CoordinationOptions, DictionaryType> {

    /**
     * Singleton target property instance.
     */
    public static final CoordinationOptionsProperty INSTANCE = new CoordinationOptionsProperty();

    private CoordinationOptionsProperty() {
        super(DictionaryType.COORDINATION_OPTION_DICT);
    }

    @Override
    public CoordinationOptions initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CoordinationOptions fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected CoordinationOptions fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(CoordinationOptions value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Settings related to coordination of federated execution.
     */
    public static class CoordinationOptions {

        /**
         * For centralized coordination, if a federate has a physical action that can trigger an output,
         * directly or indirectly, then it will send NET (next event tag) messages to the RTI
         * periodically as its physical clock advances. This option sets the amount of time to wait
         * between sending such messages. Increasing this value results in downstream federates that lag
         * further behind physical time (if the "after" delays are insufficient). The default is null,
         * which means it is up the implementation to choose an interval.
         */
        public TimeValue advanceMessageInterval = null;
    }

    /**
     * Coordination options.
     *
     * @author Edward A. Lee
     */
    public enum CoordinationOption implements DictionaryElement {

        ADVANCE_MESSAGE_INTERVAL("advance-message-interval", PrimitiveType.TIME_VALUE);

        public final PrimitiveType type;

        private final String description;

        CoordinationOption(String alias, PrimitiveType type) {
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
