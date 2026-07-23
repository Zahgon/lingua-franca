package org.lflang.target.property.type;

import org.lflang.target.property.type.LoggingType.LogLevel;

public class LoggingType extends OptionsType<LogLevel> {

    @Override
    protected Class<LogLevel> enumClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Log levels in descending order of severity.
     *
     * @author Marten Lohstroh
     */
    public enum LogLevel {

        ERROR, WARN, INFO, LOG, DEBUG;

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static LogLevel getDefault() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
