package org.lflang.target.property;

import java.util.ArrayList;
import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Element;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.type.UnionType;

public abstract class FileListProperty extends TargetProperty<List<String>, UnionType> {

    public FileListProperty() {
        super(UnionType.FILE_OR_FILE_ARRAY);
    }

    @Override
    public List<String> initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(TargetConfig config, List<String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<String> fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(List<String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean loadFromImport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
