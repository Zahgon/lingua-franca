package org.lflang.target.property.type;

import org.lflang.target.property.type.CoordinationModeType.CoordinationMode;

/**
 * Enumeration of supported platforms
 */
public class CoordinationModeType extends OptionsType<CoordinationMode> {

    @Override
    protected Class<CoordinationMode> enumClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enumeration of coordination types.
     *
     * @author Marten Lohstroh
     */
    public enum CoordinationMode {

        CENTRALIZED, DECENTRALIZED;

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static CoordinationMode getDefault() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
