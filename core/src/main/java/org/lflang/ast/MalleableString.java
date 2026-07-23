package org.lflang.ast;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;
import java.util.stream.Collector;
import java.util.stream.Stream;
import org.eclipse.emf.ecore.EObject;
import org.lflang.generator.CodeMap;
import org.lflang.lf.Code;
import org.lflang.util.StringUtil;

/**
 * A `MalleableString` is an object with multiple valid textual representations. These textual
 * representations are code that may have associated comments.
 *
 * @ingroup Utilities
 */
public abstract class MalleableString {

    protected List<String> comments = new ArrayList<>();

    protected EObject sourceEObject = null;

    public MalleableString indent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Change the state of this such that the badness of the supplied render result is minimized.
     *
     * @param providedRender A supplier of render results that should be optimized.
     * @param badness A badness computer for render results.
     * @param width The number of columns permitted for this, excluding indentation applied to the
     *     whole of this.
     * @param indentation The number of spaces used per level of indentation.
     * @param singleLineCommentPrefix The prefix that marks the start of a single-line comment.
     * @return Whether the best representation changed.
     */
    public abstract boolean findBestRepresentation(Supplier<RenderResult> providedRender, ToLongFunction<RenderResult> badness, int width, int indentation, String singleLineCommentPrefix);

    /**
     * Return whether any representation of this contains text.
     */
    public abstract boolean isEmpty();

    public MalleableString addComments(Stream<String> comments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MalleableString setSourceEObject(EObject sourceEObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Render this using `indentation` spaces per indentation level and `singleLineCommentMarker`
     * to mark the beginnings of single-line comments.
     */
    public abstract RenderResult render(int indentation, String singleLineCommentMarker, boolean codeMapTag, EObject enclosingEObject);

    public static MalleableString anyOf(MalleableString... possibilities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MalleableString anyOf(String... possibilities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MalleableString anyOf(Object... possibilities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply the given constraint to leaf strings of this.
     *
     * <p>This is done on a best-effort basis in the sense that if no options satisfy the constraint,
     * the constraint is not applied.
     */
    public abstract MalleableString constrain(Predicate<String> constraint);

    private static String[] objectArrayToString(Object[] objects) {
        String[] ret = new String[objects.length];
        for (int i = 0; i < objects.length; i++) {
            ret[i] = String.valueOf(objects[i]);
        }
        return ret;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build a `MalleableString` in a manner analogous to the way we build `String`s.
     */
    public static final class Builder {

        private final List<MalleableString> components = new ArrayList<>();

        public Builder append(MalleableString... possibilities) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder prepend(MalleableString... possibilities) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder append(String... content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder append(Object... content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MalleableString get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Append something that can be represented as any of the given possibilities.
         */
        private <T> Builder insert(Function<T, ? extends MalleableString> toMalleableString, Function<T[], ? extends MalleableString> multiplePossibilitiesRepresenter, T[] possibilities, Consumer<MalleableString> addToComponents) {
            boolean allEmpty = Arrays.stream(possibilities).map(toMalleableString).allMatch(MalleableString::isEmpty);
            if (!allEmpty) {
                addToComponents.accept(multiplePossibilitiesRepresenter.apply(possibilities));
            }
            return this;
        }
    }

    /**
     * Join `MalleableString`s together using the given separator.
     */
    public static final class Joiner implements Collector<MalleableString, Builder, MalleableString> {

        private final Function<Builder, Builder> appendSeparator;

        private final Function<Builder, Builder> prependPrefix;

        private final Function<Builder, Builder> appendSuffix;

        /**
         * Join strings using `separator`.
         */
        public Joiner(String separator) {
            this(MalleableString.anyOf(separator));
        }

        /**
         * Join strings using `separator`.
         */
        public Joiner(MalleableString separator) {
            this(separator, MalleableString.anyOf(""), MalleableString.anyOf(""));
        }

        /**
         * Join strings using `separator` and delimit the result with `prefix` and `suffix`.
         */
        public Joiner(MalleableString separator, MalleableString prefix, MalleableString suffix) {
            this.appendSeparator = builder -> builder.components.isEmpty() ? builder : builder.append(separator);
            this.prependPrefix = builder -> builder.prepend(prefix);
            this.appendSuffix = builder -> builder.append(suffix);
        }

        /**
         * Join strings using `separator` and delimit the result with `prefix` and `suffix`.
         */
        public Joiner(String separator, String prefix, String suffix) {
            this(MalleableString.anyOf(separator), MalleableString.anyOf(prefix), MalleableString.anyOf(suffix));
        }

        @Override
        public Supplier<Builder> supplier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BiConsumer<Builder, MalleableString> accumulator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BinaryOperator<Builder> combiner() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Function<Builder, MalleableString> finisher() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Set<Characteristics> characteristics() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The result of rendering a `MalleableString`.
     */
    public record RenderResult(Stream<String> unplacedComments, String rendering, int levelsOfCommentDisplacement) {

        private RenderResult with(Stream<String> moreUnplacedComments) {
            return new RenderResult(Stream.concat(moreUnplacedComments, unplacedComments), rendering, levelsOfCommentDisplacement);
        }
    }

    /**
     * Represent a list of items that should be rendered in sequence.
     */
    private static final class Sequence extends MalleableString {

        private final ImmutableList<MalleableString> components;

        private Sequence(ImmutableList<MalleableString> components) {
            this.components = components;
        }

        private boolean keepCommentsOnSameLine = false;

        private int width = 0;

        @Override
        public RenderResult render(int indentation, String singleLineCommentPrefix, boolean codeMapTag, EObject enclosingEObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Return the ideal starting column of an aligned comment, or 0 if comments should not be
         * aligned.
         *
         * @param stringComponents The non-comment components of the sequence.
         * @param comments The comments that will need to be incorporated into the sequence's
         *     representation.
         */
        private int inlineCommentStartColumn(List<String> stringComponents, List<List<String>> comments) {
            final int[] lineLengths = getLinesOfInterest(stringComponents, comments).stream().mapToInt(String::length).toArray();
            int minNonCommentWidth = Integer.MAX_VALUE;
            int maxNonIgnoredCommentWidth = 0;
            int numIgnored = lineLengths.length;
            for (int i : lineLengths) {
                if (i > 0)
                    minNonCommentWidth = Math.min(minNonCommentWidth, i);
            }
            for (int i : lineLengths) {
                if (i < minNonCommentWidth + FormattingUtil.MAX_WHITESPACE_USED_FOR_ALIGNMENT) {
                    maxNonIgnoredCommentWidth = Math.max(maxNonIgnoredCommentWidth, i);
                    numIgnored--;
                }
            }
            if (numIgnored > lineLengths.length / 2)
                return 0;
            final int padding = 2;
            final int maxCommentWidth = comments.stream().mapToInt(list -> list.stream().mapToInt(String::length).sum()).max().orElse(0);
            return maxNonIgnoredCommentWidth + padding + maxCommentWidth <= width ? maxNonIgnoredCommentWidth + padding : 0;
        }

        private List<String> getLinesOfInterest(List<String> stringComponents, List<List<String>> comments) {
            List<Integer> lineNumbersOfInterest = new ArrayList<>();
            int line = 0;
            for (int i = 0; i < stringComponents.size(); i++) {
                if (!comments.get(i).isEmpty())
                    lineNumbersOfInterest.add(line);
                int idx = 0;
                while ((idx = stringComponents.get(i).indexOf("\n", idx) + 1) > 0) line++;
            }
            final List<String> lines = String.join("", stringComponents).lines().toList();
            return lineNumbersOfInterest.stream().map(lines::get).toList();
        }

        @Override
        public boolean findBestRepresentation(Supplier<RenderResult> providedRender, ToLongFunction<RenderResult> badness, int width, int indentation, String singleLineCommentPrefix) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean optimizeChildren(Supplier<RenderResult> providedRender, ToLongFunction<RenderResult> badness, int width, int indentation, String singleLineCommentPrefix) {
            return components.reverse().stream().anyMatch(it -> it.findBestRepresentation(providedRender, badness, width, indentation, singleLineCommentPrefix));
        }

        @Override
        public MalleableString constrain(Predicate<String> constraint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represent an indented version of another `MalleableString`.
     */
    private static final class Indented extends MalleableString {

        private final MalleableString nested;

        private int width;

        private Indented(MalleableString toIndent) {
            this.nested = toIndent;
        }

        @Override
        public MalleableString indent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean findBestRepresentation(Supplier<RenderResult> providedRender, ToLongFunction<RenderResult> badness, int width, int indentation, String singleLineCommentPrefix) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RenderResult render(int indentation, String singleLineCommentPrefix, boolean codeMapTag, EObject enclosingEObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MalleableString constrain(Predicate<String> constraint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represent a `MalleableString` that admits multiple possible representations.
     */
    private abstract static class MalleableStringWithAlternatives<T> extends MalleableString {

        protected abstract List<T> getPossibilities();

        private T bestPossibility;

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean findBestRepresentation(Supplier<RenderResult> providedRender, ToLongFunction<RenderResult> badness, int width, int indentation, String singleLineCommentPrefix) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected T getChosenPossibility() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A `Fork` can be represented by multiple possible `MalleableString`s.
     */
    private static final class Fork extends MalleableStringWithAlternatives<MalleableString> {

        private final ImmutableList<MalleableString> possibilities;

        private Fork(MalleableString[] possibilities) {
            this.possibilities = ImmutableList.copyOf(possibilities);
        }

        @Override
        protected List<MalleableString> getPossibilities() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RenderResult render(int indentation, String singleLineCommentPrefix, boolean codeMapTag, EObject enclosingEObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MalleableString constrain(Predicate<String> constraint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A `Leaf` can be represented by multiple possible `String`s.
     */
    private static final class Leaf extends MalleableStringWithAlternatives<String> {

        private List<String> possibilities;

        private Leaf(String[] possibilities) {
            this.possibilities = List.of(possibilities);
        }

        private Leaf(String possibility) {
            this.possibilities = List.of(possibility);
        }

        @Override
        protected List<String> getPossibilities() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RenderResult render(int indentation, String singleLineCommentPrefix, boolean codeMapTag, EObject enclosingEObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MalleableString constrain(Predicate<String> constraint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
