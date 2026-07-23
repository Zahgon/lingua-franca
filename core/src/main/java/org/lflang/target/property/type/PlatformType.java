package org.lflang.target.property.type;

import org.lflang.target.property.type.PlatformType.Platform;

/**
 * Enumeration of supported platforms
 */
public class PlatformType extends OptionsType<Platform> {

    @Override
    protected Class<Platform> enumClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Platform {

        AUTO,
        ARDUINO,
        NRF52("nRF52"),
        RP2040("Rp2040"),
        LINUX("Linux"),
        MAC("Darwin"),
        ZEPHYR("Zephyr"),
        FLEXPRET("FlexPRET"),
        PATMOS("Patmos"),
        WINDOWS("Windows"),
        // Used by uC target
        NATIVE("Native");

        final String cMakeName;

        Platform() {
            this.cMakeName = this.toString();
        }

        Platform(String cMakeName) {
            this.cMakeName = cMakeName;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getcMakeName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Platform getDefault() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static boolean supportsFederated(Platform platform) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
