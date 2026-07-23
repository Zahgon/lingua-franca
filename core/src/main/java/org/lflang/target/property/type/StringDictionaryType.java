package org.lflang.target.property.type;

import org.lflang.MessageReporter;
import org.lflang.lf.Element;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;

/**
 * Dictionary type that allows for keys that will be interpreted as strings and string values.
 */
public enum StringDictionaryType implements TargetPropertyType {

    COMPILE_DEFINITION;

    @Override
    public boolean validate(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean check(Element e, String name, MessageReporter v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
