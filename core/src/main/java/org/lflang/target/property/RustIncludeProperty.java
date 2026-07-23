package org.lflang.target.property;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.emf.ecore.EObject;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Array;
import org.lflang.lf.Element;
import org.lflang.lf.LfFactory;
import org.lflang.target.property.type.UnionType;
import org.lflang.util.FileUtil;
import org.lflang.util.StringUtil;

/**
 * List of module files to link into the crate as top-level. For instance, a `target Rust {
 * rust-modules: [ "foo.rs" ] `} will cause the file to be copied into the generated project, and
 * the generated `main.rs` will include it with a `mod foo;`. If one of the paths is a
 * directory, it must contain a `mod.rs` file, and all its contents are copied.
 */
public final class RustIncludeProperty extends TargetProperty<List<Path>, UnionType> {

    /**
     * Singleton target property instance.
     */
    public static final RustIncludeProperty INSTANCE = new RustIncludeProperty();

    private RustIncludeProperty() {
        super(UnionType.FILE_OR_FILE_ARRAY);
    }

    @Override
    public List<Path> initialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Path> fromAst(Element node, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<Path> fromString(String string, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Element toAstElement(List<Path> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean checkTopLevelModule(Path path, EObject errorOwner, MessageReporter err) {
        String fileName = path.getFileName().toString();
        if (!Files.exists(path)) {
            err.at(errorOwner).error("File not found");
        } else if (Files.isRegularFile(path) && !fileName.endsWith(".rs")) {
            err.at(errorOwner).error("Not a rust file");
        } else if (fileName.equals("main.rs")) {
            err.at(errorOwner).error("Cannot use 'main.rs' as a module name (reserved)");
        } else if (fileName.equals("reactors") || fileName.equals("reactors.rs")) {
            err.at(errorOwner).error("Cannot use 'reactors' as a module name (reserved)");
        } else if (Files.isDirectory(path) && !Files.exists(path.resolve("mod.rs"))) {
            err.at(errorOwner).error("Cannot find module descriptor in directory");
        } else {
            return true;
        }
        return false;
    }
}
