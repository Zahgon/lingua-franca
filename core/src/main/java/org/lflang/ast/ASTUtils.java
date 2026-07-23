package org.lflang.ast;

import static org.lflang.AttributeUtils.isEnclave;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.TerminalRule;
import org.eclipse.xtext.impl.ParserRuleImpl;
import org.eclipse.xtext.nodemodel.ICompositeNode;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.impl.HiddenLeafNode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.IteratorExtensions;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.lflang.InferredType;
import org.lflang.MessageReporter;
import org.lflang.TimeUnit;
import org.lflang.TimeValue;
import org.lflang.generator.CodeMap;
import org.lflang.generator.InvalidSourceException;
import org.lflang.generator.NamedInstance;
import org.lflang.generator.ParameterInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.lf.Action;
import org.lflang.lf.Assignment;
import org.lflang.lf.Code;
import org.lflang.lf.CodeExpr;
import org.lflang.lf.Connection;
import org.lflang.lf.Element;
import org.lflang.lf.Expression;
import org.lflang.lf.ImportedReactor;
import org.lflang.lf.Initializer;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.LfFactory;
import org.lflang.lf.LfPackage;
import org.lflang.lf.Literal;
import org.lflang.lf.Method;
import org.lflang.lf.Mode;
import org.lflang.lf.Model;
import org.lflang.lf.Output;
import org.lflang.lf.Parameter;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.Port;
import org.lflang.lf.Preamble;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.ReactorDecl;
import org.lflang.lf.StateVar;
import org.lflang.lf.TargetDecl;
import org.lflang.lf.Time;
import org.lflang.lf.Timer;
import org.lflang.lf.Type;
import org.lflang.lf.VarRef;
import org.lflang.lf.Variable;
import org.lflang.lf.Watchdog;
import org.lflang.lf.WidthSpec;
import org.lflang.lf.WidthTerm;
import org.lflang.target.Target;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.CompileDefinitionsProperty;
import org.lflang.util.Pair;
import org.lflang.util.StringUtil;

/**
 * A helper class for modifying and analyzing the AST.
 *
 * @author Marten Lohstroh
 * @author Edward A. Lee
 * @author Christian Menard
 * @ingroup Utilities
 */
public class ASTUtils {

    /**
     * The Lingua Franca factory for creating new AST nodes.
     */
    public static final LfFactory factory = LfFactory.eINSTANCE;

    /**
     * The Lingua Franca feature package.
     */
    public static final LfPackage featurePackage = LfPackage.eINSTANCE;

    /* Match an abbreviated form of a float literal. */
    private static final Pattern ABBREVIATED_FLOAT = Pattern.compile("[+\\-]?\\.\\d+[\\deE+\\-]*");

    /**
     * A mapping from Reactor features to corresponding Mode features for collecting contained
     * elements.
     */
    private static final Map<EStructuralFeature, EStructuralFeature> reactorModeFeatureMap = Map.of(featurePackage.getReactor_Actions(), featurePackage.getMode_Actions(), featurePackage.getReactor_Connections(), featurePackage.getMode_Connections(), featurePackage.getReactor_Instantiations(), featurePackage.getMode_Instantiations(), featurePackage.getReactor_Reactions(), featurePackage.getMode_Reactions(), featurePackage.getReactor_StateVars(), featurePackage.getMode_StateVars(), featurePackage.getReactor_Timers(), featurePackage.getMode_Timers());

    public static List<Reactor> getAllReactors(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<Reactor> getMainReactor(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<Reactor> getFederatedReactor(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection<Connection> findConflictingConnectionsInModalReactors(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reactor getEnclosingReactor(EObject obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reactor findMainReactor(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean makeFederated(Resource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean changeTargetName(Resource resource, String newTargetName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Target getTarget(EObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasMultipleConnections(Connection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getUniqueIdentifier(Reactor reactor, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////
    //// Utility functions for supporting inheritance and modes
    public static List<Action> allActions(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Connection> allConnections(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Input> allInputs(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Port> allPorts(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Preamble> allPreambles(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Instantiation> allInstantiations(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
   * Given a reactor class, return a stream of reactor classes that it instantiates.
   * @param definition Reactor class definition.
   * @return A stream of reactor classes.
   */
    public static Stream<Reactor> allNestedClasses(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Method> allMethods(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Output> allOutputs(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Parameter> allParameters(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Reaction> allReactions(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Watchdog> allWatchdogs(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<StateVar> allStateVars(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Timer> allTimers(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Mode> allModes(Reactor definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ReactorInstance> recursiveChildren(ReactorInstance r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Reactor> superClasses(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LinkedHashSet<Preamble> allFileLevelPreambles(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends EObject> List<T> collectElements(Reactor definition, EStructuralFeature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T extends EObject> List<T> collectElements(Reactor definition, EStructuralFeature feature, boolean includeSuperClasses, boolean includeModes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReactorInstance createMainReactorInstance(Instantiation mainDef, List<Reactor> reactors, MessageReporter messageReporter, TargetConfig targetConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds the elements into the given list at a location matching to their textual position.
     *
     * <p>When creating a flat view onto reactor elements including modes, the final list must be
     * ordered according to the textual positions.
     *
     * <p>Example: reactor R { reaction // -> is R.reactions[0] mode M { reaction // -> is
     * R.mode[0].reactions[0] reaction // -> is R.mode[0].reactions[1] } reaction // -> is
     * R.reactions[1] } In this example, it is important that the reactions in the mode are inserted
     * between the top-level reactions to retain the correct global reaction ordering, which will be
     * derived from this flattened view.
     *
     * @param list The list to add the elements into.
     * @param elements The elements to add.
     * @param mode The mode containing the elements.
     * @param <T> The type of elements to add (e.g., Port, Timer, etc.)
     */
    private static <T extends EObject> void insertModeElementsAtTextualPosition(List<T> list, List<T> elements, Mode mode) {
        if (elements.isEmpty()) {
            // Nothing to add
            return;
        }
        var idx = list.size();
        if (idx > 0) {
            // If there are elements in the list, first check if the last element has the same container
            // as the mode.
            // I.e. we don't want to compare textual positions of different reactors (super classes)
            if (mode.eContainer() == list.get(list.size() - 1).eContainer()) {
                var modeAstNode = NodeModelUtils.getNode(mode);
                if (modeAstNode != null) {
                    var modePos = modeAstNode.getOffset();
                    // Now move the insertion index from the last element forward as long as this element has
                    // a textual
                    // position after the mode.
                    do {
                        var astNode = NodeModelUtils.getNode(list.get(idx - 1));
                        if (astNode != null && astNode.getOffset() > modePos) {
                            idx--;
                        } else {
                            // Insertion index is ok.
                            break;
                        }
                    } while (idx > 0);
                }
            }
        }
        list.addAll(idx, elements);
    }

    public static <T extends EObject> Iterable<T> allElementsOfClass(Resource resource, Class<T> elementClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////
    //// Utility functions for translating AST nodes into text
    public static String toText(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toOriginalText(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer toInteger(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue toTimeValue(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue toTimeValue(Time e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean toBoolean(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String elementToSingleString(Element e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> elementToListOfStrings(Element value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> elementToStringMaps(Element value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Various utility methods to convert various data types to Elements
    public static Element toElement(Map<String, String> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a single string, convert it into its AST representation. `addQuotes` controls if
     * the generated representation should be accompanied by double quotes ("") or not.
     */
    private static Element toElement(String str, boolean addQuotes) {
        if (str == null)
            return null;
        var strToReturn = addQuotes ? StringUtil.addDoubleQuotes(str) : str;
        Element e = LfFactory.eINSTANCE.createElement();
        e.setLiteral(strToReturn);
        return e;
    }

    public static Element toElement(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Element toElement(List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Element toElement(TimeValue tv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Element toElement(boolean val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Element toElement(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String baseType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isZero(String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isZero(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInteger(String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isBigInteger(String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isBoolean(String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFloat(String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValidTime(Time t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType getInferredType(Type type, Initializer init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType getInferredType(Parameter p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType getInferredType(StateVar s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType getInferredType(Action a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InferredType getInferredType(Port p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String addZeroToLeadingDot(String literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isMultiport(Port port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////
    //// Utility functions for translating AST nodes into text
    // This is a continuation of a large section of ASTUtils.xtend
    // with the same name.
    public static String generateVarRef(VarRef reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue getLiteralTimeValue(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue getDefaultAsTimeValue(Parameter p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOfTimeType(StateVar state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOfTimeType(Parameter param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Expression initialValue(Parameter parameter, List<Instantiation> instantiations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean belongsTo(EObject eobject, Instantiation instantiation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean belongsTo(EObject eobject, Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer initialValueInt(Parameter parameter, List<Instantiation> instantiations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue getDelayAsTimeValue(Expression delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long getDelay(Expression delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int width(WidthSpec spec, List<Instantiation> instantiations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int inferPortWidth(VarRef reference, Connection connection, List<Instantiation> instantiations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given an instantiation of a reactor or bank of reactors, return the width. This will be 1 if
     * this is not a reactor bank. Otherwise, this will attempt to determine the width. If the width
     * is declared as a literal constant, it will return that constant. If the width is specified as a
     * reference to a parameter, this will throw an exception. If the width is variable, this will
     * find connections in the enclosing reactor and attempt to infer the width. If the width cannot
     * be determined, it will throw an exception.
     *
     * <p>IMPORTANT: This method should not be used you really need to determine the width! It will
     * not evaluate parameter values.
     *
     * @see #width
     * @param instantiation A reactor instantiation.
     * @return The width, if it can be determined.
     * @deprecated
     */
    @Deprecated
    public static int widthSpecification(Instantiation instantiation) {
        int result = width(instantiation.getWidthSpec(), null);
        if (result < 0) {
            throw new InvalidSourceException("Cannot determine width for the instance " + instantiation.getName());
        }
        return result;
    }

    public static boolean isInitialized(StateVar v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isParameterized(StateVar s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isGeneric(Reactor r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Reactor toDefinition(ReactorDecl r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<String> getPrecedingComments(ICompositeNode compNode, Predicate<INode> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<INode> getPrecedingCommentNodes(ICompositeNode compNode, Predicate<INode> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isComment(INode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isMultilineComment(INode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSingleLineComment(INode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInCode(INode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isTopLevel(NamedInstance<?> instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<INode> sameLine(ICompositeNode compNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setMainName(Resource resource, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instantiation createInstantiation(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TargetDecl targetDecl(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TargetDecl targetDecl(Resource model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /////////////////////////////////////////////////////////
    //// Private methods
    public static <T> List<T> convertToEmptyListIfNull(List<T> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return all the superclasses of the specified reactor in deepest-first order. For example, if A
     * extends B and C, and B and C both extend D, this will return the list [D, B, C, A]. Duplicates
     * are removed. If the specified reactor does not extend any other reactor, then return an empty
     * list. If a cycle is found, where X extends Y and Y extends X, or if a superclass is declared
     * that is not found, then return null.
     *
     * @param reactor The specified reactor.
     * @param extensions A set of reactors extending the specified reactor (used to detect circular
     *     extensions).
     */
    private static LinkedHashSet<Reactor> superClasses(Reactor reactor, Set<Reactor> extensions) {
        LinkedHashSet<Reactor> result = new LinkedHashSet<>();
        for (ReactorDecl superDecl : convertToEmptyListIfNull(reactor.getSuperClasses())) {
            Reactor r = toDefinition(superDecl);
            if (r == reactor || r == null)
                return null;
            // If r is in the extensions, then we have a circular inheritance structure.
            if (extensions.contains(r))
                return null;
            extensions.add(r);
            LinkedHashSet<Reactor> baseExtends = superClasses(r, extensions);
            extensions.remove(r);
            if (baseExtends == null)
                return null;
            result.addAll(baseExtends);
            result.add(r);
        }
        return result;
    }

    /**
     * Return all the file-level preambles in the files that define the specified class and its
     * superclasses in deepest-first order. Duplicates are removed. If there are no file-level
     * preambles, then return an empty list. If a cycle is found, where X extends Y and Y extends X,
     * or if a superclass is declared that is not found, then return null.
     *
     * @param reactor The specified reactor.
     * @param extensions A set of reactors extending the specified reactor (used to detect circular
     *     extensions).
     */
    private static LinkedHashSet<Preamble> allFileLevelPreambles(Reactor reactor, Set<Reactor> extensions) {
        LinkedHashSet<Preamble> result = new LinkedHashSet<>();
        for (ReactorDecl superDecl : convertToEmptyListIfNull(reactor.getSuperClasses())) {
            Reactor r = toDefinition(superDecl);
            if (r == reactor || r == null)
                return null;
            // If r is in the extensions, then we have a circular inheritance structure.
            if (extensions.contains(r))
                return null;
            extensions.add(r);
            LinkedHashSet<Preamble> basePreambles = allFileLevelPreambles(r, extensions);
            extensions.remove(r);
            if (basePreambles == null)
                return null;
            result.addAll(basePreambles);
        }
        result.addAll(((Model) reactor.eContainer()).getPreambles());
        return result;
    }

    /**
     * We may be able to infer the width by examining the connections of the enclosing reactor
     * definition. This works, for example, with delays between multiports or banks of reactors.
     * Attempt to infer the width from connections and return -1 if the width cannot be inferred.
     *
     * @param spec The width specification or null (to return 1).
     * @param instantiations The (optional) list of instantiations.
     * @return The width, or -1 if the width could not be inferred from connections.
     */
    private static int inferWidthFromConnections(WidthSpec spec, List<Instantiation> instantiations) {
        for (Connection c : ((Reactor) spec.eContainer().eContainer()).getConnections()) {
            int leftWidth = 0;
            int rightWidth = 0;
            int leftOrRight = 0;
            for (VarRef leftPort : c.getLeftPorts()) {
                if (leftPort.getContainer() == spec.eContainer()) {
                    if (leftOrRight != 0) {
                        throw new InvalidSourceException("Multiple ports with variable width on a connection.");
                    }
                    // Indicate that the port is on the left.
                    leftOrRight = -1;
                } else {
                    leftWidth += inferPortWidth(leftPort, c, instantiations);
                }
            }
            for (VarRef rightPort : c.getRightPorts()) {
                if (rightPort.getContainer() == spec.eContainer()) {
                    if (leftOrRight != 0) {
                        throw new InvalidSourceException("Multiple ports with variable width on a connection.");
                    }
                    // Indicate that the port is on the right.
                    leftOrRight = 1;
                } else {
                    rightWidth += inferPortWidth(rightPort, c, instantiations);
                }
            }
            if (leftOrRight < 0) {
                return rightWidth - leftWidth;
            } else if (leftOrRight > 0) {
                return leftWidth - rightWidth;
            }
        }
        // A connection was not found with the instantiation.
        return -1;
    }

    public static void addReactionAttribute(Reaction reaction, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<Instantiation> getEnclaves(Reactor top) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void getEnclaves(Set<Instantiation> enclaves, Reactor reactor) {
        for (Instantiation child : ASTUtils.allInstantiations(reactor)) {
            if (isEnclave(child)) {
                enclaves.add(child);
            }
            getEnclaves(enclaves, ASTUtils.toDefinition(child.getReactorClass()));
        }
    }

    public static void rerouteViaInstance(List<Pair<Connection, Instantiation>> conns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void overrideParameter(ParameterInstance param, CodeExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
