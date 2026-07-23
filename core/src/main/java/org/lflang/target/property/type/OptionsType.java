package org.lflang.target.property.type;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;

public abstract class OptionsType<T extends Enum<?>> implements TargetPropertyType {

    public final List<T> optionsList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Class<T> enumClass();

    @Override
    public boolean validate(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String optionsString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean check(Element e, String name, MessageReporter r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T forName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
