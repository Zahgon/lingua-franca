package org.lflang.generator.c;

import com.google.common.collect.ImmutableMap;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.eclipse.emf.common.util.URI;
import org.lflang.InferredType;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.lf.*;

/**
 * A reactor class combined with concrete type arguments bound to its type parameters.
 *
 * @ingroup Generator
 */
public class TypeParameterizedReactor {

    /**
     * The syntactic reactor class definition.
     */
    private final Reactor reactor;

    /**
     * The type arguments associated with this particular variant of the reactor class.
     */
    private final Map<String, Type> typeArgs;

    private final List<String> typeParams;

    private final ImmutableMap<String, Map<URI, Integer>> nameMap;

    /**
     * Construct the TPR corresponding to the given instantiation which syntactically appears within
     * the definition corresponding to `parent`.
     *
     * @param i An instantiation of the TPR to be constructed.
     * @param parent The reactor in which `i` appears, or `null` if type variables are
     *     permitted instead of types in this TPR.
     */
    public TypeParameterizedReactor(Instantiation i, TypeParameterizedReactor parent) {
        this(i, parent, parent.nameMap);
    }

    public TypeParameterizedReactor(Instantiation i, List<Reactor> reactors) {
        this(i, null, getNameMap(reactors));
    }

    /**
     * Return a map from reactor names and URIs to integers such that no two reactor names with
     * different URIs map to the same integer.
     */
    private static Map<String, Map<URI, Integer>> getNameMap(List<Reactor> reactors) {
        Map<String, Map<URI, Integer>> nameMap = new HashMap<>();
        Map<String, Integer> countMap = new HashMap<>();
        var sortedReactors = reactors.stream().sorted(Comparator.comparing(a -> a.eResource().getURI().toString())).toList();
        for (var reactor : sortedReactors) {
            var def = ASTUtils.toDefinition(reactor);
            var name = def.getName().toLowerCase();
            if (nameMap.containsKey(name)) {
                nameMap.get(name).put(def.eResource().getURI(), countMap.get(name));
                countMap.put(name, countMap.get(name));
            } else {
                nameMap.put(name, new HashMap<>());
                nameMap.get(name).put(def.eResource().getURI(), 0);
                countMap.put(name, 1);
            }
        }
        return nameMap;
    }

    /**
     * Return a name that is unique to the given `Reactor`.
     */
    private String uniqueName(Reactor def) {
        var name = def.getName().toLowerCase();
        var number = Objects.requireNonNull(nameMap.get(name)).get(def.eResource().getURI());
        return name + (number == 0 ? "" : number);
    }

    /**
     * Construct a `TypeParameterizedReactor` corresponding to the reactor class of the
     * instantiation `i` within the parent `parent` and with the given mapping of
     * definition names and URIs to integers.
     */
    private TypeParameterizedReactor(Instantiation i, TypeParameterizedReactor parent, Map<String, Map<URI, Integer>> nameMap) {
        reactor = ASTUtils.toDefinition(i.getReactorClass());
        var definition = ASTUtils.toDefinition(i.getReactorClass());
        typeParams = definition.getTypeParms().stream().map(TypeParm::getLiteral).toList();
        typeArgs = addTypeArgs(i, parent, typeParams);
        this.nameMap = ImmutableMap.copyOf(nameMap);
    }

    /**
     * Return a mapping from type parameters to type arguments.
     */
    private static Map<String, Type> addTypeArgs(Instantiation instantiation, TypeParameterizedReactor parent, List<String> typeParams) {
        HashMap<String, Type> ret = new HashMap<>();
        if (instantiation.getTypeArgs() != null) {
            for (int i = 0; i < instantiation.getTypeArgs().size() && i < typeParams.size(); i++) {
                var arg = instantiation.getTypeArgs().get(i);
                ret.put(typeParams.get(i), parent == null ? arg : parent.resolveType(arg));
            }
        }
        return ret;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String argsString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doDefines(CodeBuilder b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type resolveType(Type t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InferredType resolveType(InferredType t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String uniqueName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Reactor reactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // We operate on the ECore model rather than an internal IR, so hashcode and equals are provided
    // here instead of as methods.
    private static int typeHash(Type t) {
        var sum = t.getStars() == null ? 0 : t.getStars().stream().toList().hashCode();
        sum = 31 * sum + (t.getCode() == null ? 0 : Objects.hashCode(t.getCode().getBody()));
        sum = 31 * sum + Objects.hashCode(t.getId());
        sum = 31 * sum + Objects.hashCode(t.getCStyleArraySpec());
        sum = 2 * sum + (t.isTime() ? 1 : 0);
        sum = 31 * sum + (t.getTypeArgs() == null ? 0 : t.getTypeArgs().stream().toList().hashCode());
        return sum;
    }

    private static boolean typeEquals(Type t, Type tt) {
        return t.getStars() == null ? tt.getStars() == null : t.getStars().stream().toList().equals(tt.getStars().stream().toList()) && t.getCode() == null ? tt.getCode() == null : Objects.equals(t.getCode().getBody(), tt.getCode().getBody()) && Objects.equals(t.getId(), tt.getId()) && Objects.equals(t.getCStyleArraySpec(), tt.getCStyleArraySpec()) && t.isTime() == tt.isTime() && t.getTypeArgs() == null ? tt.getTypeArgs() == null : t.getTypeArgs().stream().toList().equals(tt.getTypeArgs().stream().toList());
    }
}
