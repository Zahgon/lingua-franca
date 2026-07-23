package org.lflang.target.property;

import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.PlatformProperty.PlatformOptions;
import org.lflang.target.property.type.DictionaryType;
import org.lflang.target.property.type.DictionaryType.DictionaryElement;
import org.lflang.target.property.type.PlatformType;
import org.lflang.target.property.type.PlatformType.Platform;
import org.lflang.target.property.type.PrimitiveType;
import org.lflang.target.property.type.TargetPropertyType;
import org.lflang.target.property.type.UnionType;

/**
 * Directive to specify the platform for cross code generation. This is either a string of the
 * platform or a dictionary of options that includes the string name.
 */
public final class PlatformProperty extends TargetProperty<PlatformOptions, UnionType> {

    /**
     * Singleton target property instance.
     */
    public static final PlatformProperty INSTANCE = new PlatformProperty();

    private PlatformProperty() {
        super(UnionType.PLATFORM_STRING_OR_DICTIONARY);
    }

    @Override
    public PlatformOptions initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PlatformOptions fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected PlatformOptions fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate(TargetConfig config, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateFlexPRET(TargetConfig config, MessageReporter reporter) {
        var platform = config.get(PlatformProperty.INSTANCE);
        var board = platform.board();
        if (board.setByUser()) {
            if (!board.value().equals("emulator") && !board.value().equals("fpga")) {
                reporter.at(config.lookup(this), Literals.KEY_VALUE_PAIR__VALUE).error("Only \"emulator\" and \"fpga\" are valid options for board property. Got " + board + ".");
            }
            // Do validation specific to emulator
            if (board.value().equals("emulator")) {
                if (platform.port().setByUser()) {
                    reporter.at(config.lookup(this), Literals.KEY_VALUE_PAIR__VALUE).warning("Port property ignored for emulator");
                }
                if (platform.baudRate().setByUser()) {
                    reporter.at(config.lookup(this), Literals.KEY_VALUE_PAIR__VALUE).warning("Baudrate property ignored for emulator");
                }
            } else {
                if (platform.baudRate().setByUser()) {
                    reporter.at(config.lookup(this), Literals.KEY_VALUE_PAIR__VALUE).error("Baudrate property is entirely controlled by FlexPRET's SDK and cannot be set by" + " the user");
                }
            }
        }
    }

    private void validateZephyr(TargetConfig config, MessageReporter reporter) {
        var platform = config.get(PlatformProperty.INSTANCE);
        var singleThreaded = config.get(SingleThreadedProperty.INSTANCE);
        if (singleThreaded) {
            if (platform.userThreads().value() > 0) {
                reporter.nowhere().warning("Specifying user threads is only for threaded Lingua Franca on the Zephyr platform." + " This option will be ignored.");
            }
        }
    }

    @Override
    public Element toAstElement(PlatformOptions value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Keep track of whether a value was set by user or not.
     */
    public record Option<T>(boolean setByUser, T value) {
    }

    /**
     * Settings related to Platform Options.
     */
    public record PlatformOptions(/**
     * The base platform we build our LF Files on. Should be set to AUTO by default unless
     * developing for specific OS/Embedded Platform
     */
    Platform platform, /**
     * The string value used to determine what type of embedded board we work with and can be used
     * to simplify the build process. This string has the form "board_name[:option]*" (zero or
     * more options separated by colons). For example, "pico:usb" specifies a Raspberry Pi Pico
     * where stdin and stdout go through a USB serial port.
     */
    Option<String> board, /**
     * The string value used to determine the port on which to flash the compiled program (i.e.
     * /dev/cu.usbmodem21301)
     */
    Option<String> port, /**
     * The baud rate used as a parameter to certain embedded platforms. 9600 is a standard rate
     * amongst systems like Arduino, so it's the default value.
     */
    Option<Integer> baudRate, /**
     * Whether we should automatically attempt to flash once we compile. This may require the use
     * of board and port values depending on the infrastructure you use to flash the boards.
     */
    Option<Boolean> flash, /**
     * The number of threads requested by the user.
     */
    Option<Integer> userThreads) {

        public String[] boardArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Platform options.
     *
     * @author Anirudh Rengarajan
     */
    public enum PlatformOption implements DictionaryElement {

        NAME("name", new PlatformType()),
        BAUDRATE("baud-rate", PrimitiveType.NON_NEGATIVE_INTEGER),
        BOARD("board", PrimitiveType.STRING),
        FLASH("flash", PrimitiveType.BOOLEAN),
        PORT("port", PrimitiveType.STRING),
        USER_THREADS("user-threads", PrimitiveType.NON_NEGATIVE_INTEGER);

        public final TargetPropertyType type;

        private final String description;

        PlatformOption(String alias, TargetPropertyType type) {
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
