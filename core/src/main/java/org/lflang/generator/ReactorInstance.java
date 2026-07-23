package org.lflang.generator;

import static org.lflang.AttributeUtils.isEnclave;
import static org.lflang.ast.ASTUtils.getLiteralTimeValue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.lflang.MessageReporter;
import org.lflang.TimeValue;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.TriggerInstance.BuiltinTriggerVariable;
import org.lflang.generator.c.CEnclaveInstance;
import org.lflang.generator.c.TypeParameterizedReactor;
import org.lflang.lf.Action;
import org.lflang.lf.Assignment;
import org.lflang.lf.BuiltinTrigger;
import org.lflang.lf.BuiltinTriggerRef;
import org.lflang.lf.Connection;
import org.lflang.lf.Expression;
import org.lflang.lf.Initializer;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.Mode;
import org.lflang.lf.Output;
import org.lflang.lf.Parameter;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.Port;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.ReactorDecl;
import org.lflang.lf.StateVar;
import org.lflang.lf.Timer;
import org.lflang.lf.VarRef;
import org.lflang.lf.Variable;
import org.lflang.lf.Watchdog;
import org.lflang.lf.WidthSpec;

/**
 * Representation of a compile-time instance of a reactor. If the reactor is instantiated as a bank
 * of reactors, or if any of its parents is instantiated as a bank of reactors, then one instance of
 * this ReactorInstance class represents all the runtime instances within these banks. The {@link
 * #getTotalWidth()} method returns the number of such runtime instances, which is the product of
 * the bank width of this reactor instance and the bank widths of all of its parents. There is
 * exactly one instance of this ReactorInstance class for each graphical rendition of a reactor in
 * the diagram view.
 *
 * <p>For the main reactor, which has no parent, once constructed, this object represents the entire
 * Lingua Franca program. If the program has causality loops (a programming error), then {@link
 * #hasCycles()} will return true and {@link #getCycles()} will return the ports and reaction
 * instances involved in the cycles.
 *
 * @author Marten Lohstroh
 * @author Edward A. Lee
 * @ingroup Instances
 */
public class ReactorInstance extends NamedInstance<Instantiation> {

    /**
     * Create a new instantiation hierarchy that starts with the given top-level reactor.
     *
     * @param reactor The top-level reactor.
     * @param reporter The error reporter.
     * @param reactors The list of all reactors in the program.
     */
    public ReactorInstance(Reactor reactor, MessageReporter reporter, List<Reactor> reactors) {
        this(ASTUtils.createInstantiation(reactor), null, reporter, -1, reactors);
        assert !reactors.isEmpty();
    }

    /**
     * Create a new instantiation hierarchy that starts with the given top-level reactor.
     *
     * @param reactor The top-level reactor.
     * @param reporter The error reporter.
     */
    public ReactorInstance(Reactor reactor, MessageReporter reporter) {
        this(ASTUtils.createInstantiation(reactor), null, reporter, -1, List.of());
    }

    /**
     * Create a new instantiation hierarchy that starts with the given top-level reactor but only
     * creates contained reactors up to the specified depth.
     *
     * @param reactor The top-level reactor.
     * @param reporter The error reporter.
     * @param desiredDepth The depth to which to go, or -1 to construct the full hierarchy.
     */
    public ReactorInstance(Reactor reactor, MessageReporter reporter, int desiredDepth) {
        this(ASTUtils.createInstantiation(reactor), null, reporter, desiredDepth, List.of());
    }

    /**
     * Create a new instantiation with the specified parent. This constructor is here to allow for
     * unit tests. It should not be used for any other purpose.
     *
     * @param reactor The top-level reactor.
     * @param parent The parent reactor instance.
     * @param reporter The error reporter.
     */
    public ReactorInstance(Reactor reactor, ReactorInstance parent, MessageReporter reporter) {
        this(ASTUtils.createInstantiation(reactor), parent, reporter, -1, List.of());
    }

    //////////////////////////////////////////////////////
    //// Public fields.
    /**
     * The action instances belonging to this reactor instance.
     */
    public final List<ActionInstance> actions = new ArrayList<>();

    /**
     * The contained reactor instances, in order of declaration. For banks of reactors, this includes
     * both the bank definition Reactor (which has bankIndex == -2) followed by each of the bank
     * members (which have bankIndex >= 0).
     */
    public final List<ReactorInstance> children = new ArrayList<>();

    /**
     * The input port instances belonging to this reactor instance.
     */
    public final List<PortInstance> inputs = new ArrayList<>();

    /**
     * The output port instances belonging to this reactor instance.
     */
    public final List<PortInstance> outputs = new ArrayList<>();

    /**
     * The state variable instances belonging to this reactor instance.
     */
    public final List<StateVariableInstance> states = new ArrayList<>();

    /**
     * The parameters of this instance.
     */
    public final List<ParameterInstance> parameters = new ArrayList<>();

    /**
     * List of reaction instances for this reactor instance.
     */
    public final List<ReactionInstance> reactions = new ArrayList<>();

    /**
     * List of watchdog instances for this reactor instance.
     */
    public final List<WatchdogInstance> watchdogs = new ArrayList<>();

    /**
     * The timer instances belonging to this reactor instance.
     */
    public final List<TimerInstance> timers = new ArrayList<>();

    /**
     * The mode instances belonging to this reactor instance.
     */
    public final List<ModeInstance> modes = new ArrayList<>();

    /**
     * The reactor declaration in the AST. This is either an import or Reactor declaration.
     */
    public final ReactorDecl reactorDeclaration;

    /**
     * The nearest containing reactor instance that is an enclave.
     */
    public final ReactorInstance containingEnclaveReactor;

    /**
     * @brief The enclave instance corresponding to the containing reactor that is an enclave.
     */
    public CEnclaveInstance containingEnclave;

    /**
     * The reactor after imports are resolve.
     */
    public final Reactor reactorDefinition;

    /**
     * Indicator that this reactor has itself as a parent, an error condition.
     */
    public final boolean recursive;

    /**
     * FIXME: What is this?
     */
    public TypeParameterizedReactor tpr;

    /**
     * The Total Port Order level with which `this` was annotated, or `null` if there is
     * no TPO annotation. TPO is total port order. See
     * https://github.com/icyphy/lf-pubs/blob/54af48a97cc95058dbfb3333b427efb70294f66c/federated/TOMACS/paper.tex#L1353
     */
    public final Integer tpoLevel;

    //////////////////////////////////////////////////////
    //// Public methods.
    public ReactionInstanceGraph assignLevels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReactorInstance getChildReactorInstance(Instantiation definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearCaches() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearCaches(boolean includingRuntimes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<NamedInstance<?>> getCycles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PortInstance getInput(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String uniqueID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PortInstance getOutput(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParameterInstance getParameter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TriggerInstance<BuiltinTriggerVariable> getStartupTrigger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TriggerInstance<BuiltinTriggerVariable> getShutdownTrigger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTotalWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTotalWidth(int atDepth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<TriggerInstance<? extends Variable>> getTriggers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<TriggerInstance<? extends Variable>> getTriggersAndReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCycles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer initialIntParameterValue(Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Expression resolveParameters(Expression e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class ParameterInliner extends LfExpressionVisitor.LfExpressionDeepCopyVisitor<ReactorInstance> {

        static final ParameterInliner INSTANCE = new ParameterInliner();

        @Override
        public Expression visitParameterRef(ParameterReference expr, ReactorInstance instance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public List<Instantiation> instantiations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMainOrFederated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isParent(ReactorInstance r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////////////////////////////////////////////
    //// Methods for finding instances in this reactor given an AST node.
    public ActionInstance lookupActionInstance(Action action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParameterInstance lookupParameterInstance(Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PortInstance lookupPortInstance(Port port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PortInstance lookupPortInstance(VarRef reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReactionInstance lookupReactionInstance(Reaction reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReactorInstance lookupReactorInstance(Instantiation instantiation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimerInstance lookupTimerInstance(Timer timer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModeInstance lookupModeInstance(Mode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WatchdogInstance lookupWatchdogInstance(Watchdog watchdog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue getTimeValue(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////
    //// Protected fields.
    /**
     * The generator that created this reactor instance.
     */
    // FIXME: This accumulates a lot of redundant references
    protected MessageReporter reporter;

    /**
     * The map of used built-in triggers.
     */
    protected Map<BuiltinTrigger, TriggerInstance<BuiltinTriggerVariable>> builtinTriggers = new HashMap<>();

    /**
     * The nested list of instantiations that created this reactor instance.
     */
    protected List<Instantiation> _instantiations;

    //////////////////////////////////////////////////////
    //// Protected methods.
    protected void createReactionInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TriggerInstance<BuiltinTriggerVariable> getOrCreateBuiltinTrigger(BuiltinTriggerRef trigger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createWatchdogInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////
    //// Private constructors
    /**
     * Create a runtime instance from the specified definition and with the specified parent that
     * instantiated it.
     *
     * @param definition The instantiation statement in the AST.
     * @param parent The parent, or null for the main rector.
     * @param reporter An error reporter.
     * @param desiredDepth The depth to which to expand the hierarchy.
     * @param reactors The list of all reactors in the program.
     */
    public ReactorInstance(Instantiation definition, ReactorInstance parent, MessageReporter reporter, int desiredDepth, List<Reactor> reactors) {
        super(definition, parent);
        this.tpoLevel = definition.getAttributes().stream().filter(it -> it.getAttrName().equals("_tpoLevel")).map(it -> it.getAttrParms().stream().findAny().orElseThrow()).map(it -> Integer.parseInt(it.getValue())).findFirst().orElse(null);
        this.reporter = reporter;
        this.reactorDeclaration = definition.getReactorClass();
        this.reactorDefinition = ASTUtils.toDefinition(reactorDeclaration);
        this.tpr = parent == null ? new TypeParameterizedReactor(definition, reactors) : new TypeParameterizedReactor(definition, parent.tpr);
        // Set the enclave field to point to the top-level instance of the current enclave
        if (parent == null || isEnclave(definition)) {
            containingEnclaveReactor = this;
        } else {
            containingEnclaveReactor = parent.containingEnclaveReactor;
        }
        // check for recursive instantiation
        var currentParent = parent;
        var foundSelfAsParent = false;
        do {
            if (currentParent != null) {
                if (currentParent.reactorDefinition == this.reactorDefinition) {
                    foundSelfAsParent = true;
                    // break
                    currentParent = null;
                } else {
                    currentParent = currentParent.parent;
                }
            }
        } while (currentParent != null);
        this.recursive = foundSelfAsParent;
        if (recursive) {
            reporter.at(definition).error("Recursive reactor instantiation.");
        }
        // If the reactor definition is null, give up here. Otherwise, diagram generation
        // will fail an NPE.
        if (reactorDefinition == null) {
            reporter.at(definition).error("Reactor instantiation has no matching reactor definition.");
            return;
        }
        setInitialWidth();
        // Apply overrides and instantiate parameters for this reactor instance.
        for (Parameter parameter : ASTUtils.allParameters(reactorDefinition)) {
            this.parameters.add(new ParameterInstance(parameter, this));
        }
        // Instantiate inputs for this reactor instance.
        for (Input inputDecl : ASTUtils.allInputs(reactorDefinition)) {
            this.inputs.add(new PortInstance(inputDecl, this, reporter));
        }
        // Instantiate outputs for this reactor instance.
        for (Output outputDecl : ASTUtils.allOutputs(reactorDefinition)) {
            this.outputs.add(new PortInstance(outputDecl, this, reporter));
        }
        // Instantiate state variables for this reactor instance.
        for (StateVar state : ASTUtils.allStateVars(reactorDefinition)) {
            this.states.add(new StateVariableInstance(state, this, reporter));
        }
        // Do not process content (except interface above) if recursive.
        if (!recursive && (desiredDepth < 0 || this.depth < desiredDepth)) {
            // Instantiate children for this reactor instance.
            // While doing this, assign an index offset to each.
            for (Instantiation child : ASTUtils.allInstantiations(reactorDefinition)) {
                var childInstance = new ReactorInstance(child, this, reporter, desiredDepth, reactors);
                this.children.add(childInstance);
            }
            // Instantiate timers for this reactor instance
            for (Timer timerDecl : ASTUtils.allTimers(reactorDefinition)) {
                this.timers.add(new TimerInstance(timerDecl, this));
            }
            // Instantiate actions for this reactor instance
            for (Action actionDecl : ASTUtils.allActions(reactorDefinition)) {
                this.actions.add(new ActionInstance(actionDecl, this));
            }
            createWatchdogInstances();
            establishPortConnections();
            // Create the reaction instances in this reactor instance.
            // This also establishes all the implied dependencies.
            // Note that this can only happen _after_ the children,
            // port, action, and timer instances have been created.
            createReactionInstances();
            // Instantiate modes for this reactor instance
            // This must come after the child elements (reactions, etc) of this reactor
            // are created in order to allow their association with modes
            for (Mode modeDecl : ASTUtils.allModes(reactorDefinition)) {
                this.modes.add(new ModeInstance(modeDecl, this));
            }
            for (ModeInstance mode : this.modes) {
                mode.setupTranstions();
            }
        }
    }

    //////////////////////////////////////////////////////
    //// Private methods.
    public static void connectPortInstances(RuntimeRange<PortInstance> src, RuntimeRange<PortInstance> dst, Connection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Populate connectivity information in the port instances. Note that this can only happen _after_
     * the children and port instances have been created. Unfortunately, we have to do some
     * complicated things here to support multiport-to-multiport, multiport-to-bank, and
     * bank-to-multiport communication. The principle being followed is: in each connection statement,
     * for each port instance on the left, connect to the next available port on the right.
     */
    private void establishPortConnections() {
        for (Connection connection : ASTUtils.allConnections(reactorDefinition)) {
            List<RuntimeRange<PortInstance>> leftPorts = listPortInstances(connection.getLeftPorts(), connection);
            Iterator<RuntimeRange<PortInstance>> srcRanges = leftPorts.iterator();
            List<RuntimeRange<PortInstance>> rightPorts = listPortInstances(connection.getRightPorts(), connection);
            Iterator<RuntimeRange<PortInstance>> dstRanges = rightPorts.iterator();
            // Check for empty lists.
            if (!srcRanges.hasNext()) {
                if (dstRanges.hasNext()) {
                    reporter.at(connection).warning("No sources to provide inputs.");
                }
                return;
            } else if (!dstRanges.hasNext()) {
                reporter.at(connection).warning("No destination. Outputs will be lost.");
                return;
            }
            RuntimeRange<PortInstance> src = srcRanges.next();
            RuntimeRange<PortInstance> dst = dstRanges.next();
            while (true) {
                if (dst.width <= -1 || src.width <= -1) {
                    // The width on one side or the other is not known.  Make all possible connections.
                    connectPortInstances(src, dst, connection);
                    if (dstRanges.hasNext()) {
                        dst = dstRanges.next();
                    } else if (srcRanges.hasNext()) {
                        src = srcRanges.next();
                    } else {
                        break;
                    }
                } else if (dst.width == src.width) {
                    connectPortInstances(src, dst, connection);
                    if (!dstRanges.hasNext()) {
                        if (srcRanges.hasNext()) {
                            // Should not happen (checked by the validator).
                            reporter.at(connection).warning("Source is wider than the destination. Outputs will be lost.");
                        }
                        break;
                    }
                    if (!srcRanges.hasNext()) {
                        if (connection.isIterated()) {
                            srcRanges = leftPorts.iterator();
                        } else {
                            if (dstRanges.hasNext()) {
                                // Should not happen (checked by the validator).
                                reporter.at(connection).warning("Destination is wider than the source. Inputs will be missing.");
                            }
                            break;
                        }
                    }
                    dst = dstRanges.next();
                    src = srcRanges.next();
                } else if (dst.width < src.width) {
                    // Split the left (src) range in two.
                    connectPortInstances(src.head(dst.width), dst, connection);
                    src = src.tail(dst.width);
                    if (!dstRanges.hasNext()) {
                        // Should not happen (checked by the validator).
                        reporter.at(connection).warning("Source is wider than the destination. Outputs will be lost.");
                        break;
                    }
                    dst = dstRanges.next();
                } else if (src.width < dst.width) {
                    // Split the right (dst) range in two.
                    connectPortInstances(src, dst.head(src.width), connection);
                    dst = dst.tail(src.width);
                    if (!srcRanges.hasNext()) {
                        if (connection.isIterated()) {
                            srcRanges = leftPorts.iterator();
                        } else {
                            reporter.at(connection).warning("Destination is wider than the source. Inputs will be missing.");
                            break;
                        }
                    }
                    src = srcRanges.next();
                }
            }
        }
    }

    /**
     * If path exists from the specified port to any reaction in the specified set of reactions, then
     * add the specified port and all ports along the path to the specified set of ports.
     *
     * @return True if the specified port was added.
     */
    private boolean findPaths(PortInstance port, Set<ReactionInstance> reactions, Set<PortInstance> ports) {
        if (ports.contains(port))
            return false;
        boolean result = false;
        for (ReactionInstance d : port.getDependentReactions()) {
            if (reactions.contains(d))
                ports.add(port);
            result = true;
        }
        // Perform a depth-first search.
        for (SendRange r : port.dependentPorts) {
            for (RuntimeRange<PortInstance> p : r.destinations) {
                boolean added = findPaths(p.instance, reactions, ports);
                if (added) {
                    result = true;
                    ports.add(port);
                }
            }
        }
        return result;
    }

    /**
     * Given a list of port references, as found on either side of a connection, return a list of the
     * port instance ranges referenced. These may be multiports, and may be ports of a contained bank
     * (a port representing ports of the bank members) so the returned list includes ranges of banks
     * and channels.
     *
     * <p>If a given port reference has the form `interleaved(b.m)`, where `b` is a bank
     * and `m` is a multiport, then the corresponding range in the returned list is marked
     * interleaved.
     *
     * <p>For example, if `b` and `m` have width 2, without the interleaved keyword, the
     * returned range represents the sequence `[b0.m0, b0.m1, b1.m0, b1.m1]`. With the
     * interleaved marking, the returned range represents the sequence `[b0.m0, b1.m0, b0.m1,
     * b1.m1]`. Both ranges will have width 4.
     *
     * @param references The variable references on one side of the connection.
     * @param connection The connection.
     */
    private List<RuntimeRange<PortInstance>> listPortInstances(List<VarRef> references, Connection connection) {
        List<RuntimeRange<PortInstance>> result = new ArrayList<>();
        List<RuntimeRange<PortInstance>> tails = new LinkedList<>();
        int count = 0;
        for (VarRef portRef : references) {
            // Simple error checking first.
            if (!(portRef.getVariable() instanceof Port)) {
                reporter.at(portRef).error("Not a port.");
                return result;
            }
            // First, figure out which reactor we are dealing with.
            // The reactor we want is the container of the port.
            // If the port reference has no container, then the reactor is this one.
            var reactor = this;
            if (portRef.getContainer() != null) {
                reactor = getChildReactorInstance(portRef.getContainer());
            }
            // The reactor can be null only if there is an error in the code.
            // Skip this portRef so that diagram synthesis can complete.
            if (reactor != null) {
                PortInstance portInstance = reactor.lookupPortInstance((Port) portRef.getVariable());
                Set<ReactorInstance> interleaved = new LinkedHashSet<>();
                if (portRef.isInterleaved()) {
                    // NOTE: Here, we are assuming that the interleaved()
                    // keyword is only allowed on the multiports contained by
                    // contained reactors.
                    interleaved.add(portInstance.parent);
                }
                RuntimeRange<PortInstance> range = new RuntimeRange.Port(portInstance, interleaved);
                // If this portRef is not the last one in the references list
                // then we have to check whether the range can be incremented at
                // the lowest two levels (port and container).  If not,
                // split the range and add the tail to list to iterate over again.
                // The reason for this is that the connection has only local visibility,
                // but the range width may be reflective of bank structure higher
                // in the hierarchy.
                if (count < references.size() - 1) {
                    int portWidth = portInstance.width;
                    int portParentWidth = portInstance.parent.width;
                    // If the port is being connected on the inside and there is
                    // more than one port in the list, then we can only connect one
                    // bank member at a time.
                    if (reactor == this && references.size() > 1) {
                        portParentWidth = 1;
                    }
                    int widthBound = portWidth * portParentWidth;
                    // If either of these widths cannot be determined, assume infinite.
                    if (portWidth < 0)
                        widthBound = Integer.MAX_VALUE;
                    if (portParentWidth < 0)
                        widthBound = Integer.MAX_VALUE;
                    if (widthBound < range.width) {
                        // Need to split the range.
                        tails.add(range.tail(widthBound));
                        range = range.head(widthBound);
                    }
                }
                result.add(range);
            }
        }
        // Iterate over the tails.
        while (tails.size() > 0) {
            List<RuntimeRange<PortInstance>> moreTails = new LinkedList<>();
            count = 0;
            for (RuntimeRange<PortInstance> tail : tails) {
                if (count < tails.size() - 1) {
                    int widthBound = tail.instance.width;
                    if (tail._interleaved.contains(tail.instance.parent)) {
                        widthBound = tail.instance.parent.width;
                    }
                    // If the width cannot be determined, assume infinite.
                    if (widthBound < 0)
                        widthBound = Integer.MAX_VALUE;
                    if (widthBound < tail.width) {
                        // Need to split the range again
                        moreTails.add(tail.tail(widthBound));
                        tail = tail.head(widthBound);
                    }
                }
                result.add(tail);
            }
            tails = moreTails;
        }
        return result;
    }

    /**
     * If this is a bank of reactors, set the width. It will be set to -1 if it cannot be determined.
     */
    private void setInitialWidth() {
        WidthSpec widthSpec = definition.getWidthSpec();
        if (widthSpec != null) {
            // We need the instantiations list of the containing reactor,
            // not this one.
            width = ASTUtils.width(widthSpec, parent.instantiations());
        }
    }

    //////////////////////////////////////////////////////
    //// Private fields.
    /**
     * Cached set of reactions and ports that form a causality loop.
     */
    private Set<NamedInstance<?>> cachedCycles;

    /**
     * Cached reaction graph containing reactions that form a causality loop.
     */
    private ReactionInstanceGraph cachedReactionLoopGraph = null;

    public boolean isGeneratedDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
