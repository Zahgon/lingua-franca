package org.lflang.target.property.type;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.lflang.target.property.type.CommunicationModeType.CommunicationMode;

/**
 * Enumeration of communication types
 */
public class CommunicationModeType extends OptionsType<CommunicationMode> {

    @Override
    protected Class<CommunicationMode> enumClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enumeration of communication types.
     */
    public enum CommunicationMode {

        TCP("TCP");

        // More communication modes will be added.
        /**
         * Alias used in toString method.
         */
        private final String alias;

        /**
         * Private constructor for Cmake build types.
         */
        CommunicationMode(String alias) {
            this.alias = alias;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static List<CommunicationMode> optionsList() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static CommunicationMode getDefault() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
