package org.lflang.target.property.type;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.lflang.target.property.type.BuildTypeType.BuildType;

/**
 * Enumeration of supported platforms
 */
public class BuildTypeType extends OptionsType<BuildType> {

    @Override
    protected Class<BuildType> enumClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enumeration of Cmake build types. These are also mapped to Cargo profiles for the Rust target
     * (see {@code RustTargetConfig})
     *
     * @author Christian Menard
     */
    public enum BuildType {

        RELEASE("Release"), DEBUG("Debug"), TEST("Test"), REL_WITH_DEB_INFO("RelWithDebInfo"), MIN_SIZE_REL("MinSizeRel");

        /**
         * Alias used in toString method.
         */
        private final String alias;

        /**
         * Private constructor for Cmake build types.
         */
        BuildType(String alias) {
            this.alias = alias;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static List<BuildType> optionsList() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static BuildType getDefault() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
