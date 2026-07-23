package org.lflang.target;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.jcip.annotations.Immutable;
import org.lflang.lf.TargetDecl;
import org.lflang.target.property.*;

/**
 * Enumeration of targets and their associated properties.
 *
 * @author Marten Lohstroh
 * @ingroup Generator
 */
@Immutable
public enum Target {

    C("C", true, Arrays.asList(// List via: https://en.cppreference.com/w/c/keyword
    "auto", "break", "case", "char", "const", "continue", "default", "do", "double", "else", "enum", "extern", "float", "for", "goto", "if", // (since C99)
    "inline", "int", "long", "register", // (since C99)
    "restrict", "return", "short", "signed", "sizeof", "static", "struct", "switch", "typedef", "union", "unsigned", "void", "volatile", "while", // (since C11)
    "_Alignas", // (since C11)
    "_Alignof", // (since C11)
    "_Atomic", // (since C99)
    "_Bool", // (since C99)
    "_Complex", // (since C11)
    "_Generic", // (since C99)
    "_Imaginary", // (since C11)
    "_Noreturn", // (since C11)
    "_Static_assert", // (since C11)
    "_Thread_local")),
    CCPP("CCpp", true, Target.C.keywords),
    CPP("Cpp", true, Arrays.asList(// List via: https://en.cppreference.com/w/cpp/keyword
    // (since C++11)
    "alignas", // (since C++11)
    "alignof", "and", "and_eq", "asm", // (TM TS)
    "atomic_cancel", // (TM TS)
    "atomic_commit", // (TM TS)
    "atomic_noexcept", "auto(1)", "bitand", "bitor", "bool", "break", "case", "catch", "char", // (since C++20)
    "char8_t", // (since C++11)
    "char16_t", // (since C++11)
    "char32_t", "class(1)", "compl", // (since C++20)
    "concept", "const", // (since C++20)
    "consteval", // (since C++11)
    "constexpr", // (since C++20)
    "constinit", "const_cast", "continue", // (since C++20)
    "co_await", // (since C++20)
    "co_return", // (since C++20)
    "co_yield", // (since C++11)
    "decltype", "default(1)", "delete(1)", "do", "double", "dynamic_cast", "else", "enum", "explicit", "export(1)(3)", "extern(1)", "false", "float", "for", "friend", "goto", "if", "inline(1)", "int", "long", "mutable(1)", "namespace", "new", // (since C++11)
    "noexcept", "not", "not_eq", // (since C++11)
    "nullptr", "operator", "or", "or_eq", "private", "protected", "public", // (reflection TS)
    "reflexpr", "register(2)", "reinterpret_cast", // (since C++20)
    "requires", "return", "short", "signed", "sizeof(1)", "static", // (since C++11)
    "static_assert", "static_cast", "struct(1)", "switch", // (TM TS)
    "synchronized", "template", "this", // (since C++11)
    "thread_local", "throw", "true", "try", "typedef", "typeid", "typename", "union", "unsigned", "using(1)", "virtual", "void", "volatile", "wchar_t", "while", "xor", "xor_eq")),
    TS("TypeScript", false, Arrays.asList(// List via: https://github.com/Microsoft/TypeScript/issues/2536
    // Reserved words
    "break", "case", "catch", "class", "const", "continue", "debugger", "default", "delete", "do", "else", "enum", "export", "extends", "false", "finally", "for", "function", "if", "import", "in", "instanceof", "new", "null", "return", "super", "switch", "this", "throw", "true", "try", "typeof", "var", "void", "while", "with", // Strict Mode Reserved Words
    "as", "implements", "interface", "let", "package", "private", "protected", "public", "static", "yield", // Contextual Keywords
    "any", "boolean", "constructor", "declare", "get", "module", "require", "number", "set", "string", "symbol", "type", "from", "of", // Reactor-TS specific keywords (other classes, which are less user-facing, have double
    // underscores)
    "TimeUnit", "TimeValue", "Sched", "Read", "Write", "ReadWrite")),
    Python("Python", false, Arrays.asList(// List via: https://www.w3schools.com/python/python_ref_keywords.asp
    // and https://en.cppreference.com/w/c/keyword (due to reliance on the C lib).
    "and", "as", "assert", "auto", "break", "case", "char", "class", "const", "continue", "def", "default", "del", "do", "double", "elif", "else", "enum", "except", "extern", "False", "finally", "float", "for", "from", "global", "goto", "if", "import", // (since C99)
    "inline", "int", "in", "is", "lambda", "long", "None", "nonlocal", "not", "or", "pass", "raise", "register", // (since C99)
    "restrict", "return", "short", "signed", "sizeof", "static", "struct", "switch", "True", "try", "typedef", "union", "unsigned", "void", "volatile", "while", "with", "yield", // (since C11)
    "_Alignas", // (since C11)
    "_Alignof", // (since C11)
    "_Atomic", // (since C99)
    "_Bool", // (since C99)
    "_Complex", // (since C11)
    "_Generic", // (since C99)
    "_Imaginary", // (since C11)
    "_Noreturn", // (since C11)
    "_Static_assert", // (since C11)
    "_Thread_local")),
    Rust("Rust", true, // In our Rust implementation, the only reserved keywords
    // are those that are a valid expression. Others may be escaped
    // with the syntax r#keyword.
    Arrays.asList("self", "true", "false")),
    UC("uC", true, Target.C.keywords);

    /**
     * String representation of this target.
     */
    private final String displayName;

    /**
     * Whether or not this target requires types.
     */
    public final boolean requiresTypes;

    /**
     * Reserved words in the target language.
     */
    private final Set<String> keywords;

    /**
     * An unmodifiable list of all known targets.
     */
    public static final List<Target> ALL = List.of(Target.values());

    /**
     * Private constructor for targets.
     *
     * @param displayName String representation of this target.
     * @param requiresTypes Types Whether this target requires type annotations or not.
     * @param keywords List of reserved strings in the target language.
     */
    Target(String displayName, boolean requiresTypes, Collection<String> keywords) {
        this.displayName = displayName;
        this.requiresTypes = requiresTypes;
        this.keywords = Collections.unmodifiableSet(new LinkedHashSet<>(keywords));
    }

    public static Optional<Target> forName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDirectoryName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReservedIdent(String ident) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsFederated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsInheritance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsMultiports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsParameterizedWidths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsReactionDeclarations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsEnclaves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean mandatesEqualsInitializers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allowsBracedListExpressions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allowsBracketListExpressions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allowsParenthesisListExpressions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSingleLineCommentPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean setsKeepAliveOptionAutomatically() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T match(final String string, final Iterable<T> candidates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T match(final String string, final T[] candidates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Target fromDecl(TargetDecl targetDecl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initialize(TargetConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
