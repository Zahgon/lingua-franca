/**
 * **********
 *  Copyright (c) 2021, The University of California at Berkeley.
 *
 *  Redistribution and use in source and binary forms, with or without modification,
 *  are permitted provided that the following conditions are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice,
 *  this list of conditions and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice,
 *  this list of conditions and the following disclaimer in the documentation
 *  and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND ANY
 *  EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF
 *  MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL
 *  THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 *  SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 *  PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 *  INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT,
 *  STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF
 *  THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 * *************
 */
package org.lflang.analyses.uclid;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.eclipse.emf.ecore.resource.Resource;
import org.lflang.TimeUnit;
import org.lflang.TimeValue;
import org.lflang.analyses.c.AstUtils;
import org.lflang.analyses.c.BuildAstParseTreeVisitor;
import org.lflang.analyses.c.CAst;
import org.lflang.analyses.c.CToUclidVisitor;
import org.lflang.analyses.c.IfNormalFormAstVisitor;
import org.lflang.analyses.c.VariablePrecedenceVisitor;
import org.lflang.analyses.statespace.StateSpaceDiagram;
import org.lflang.analyses.statespace.StateSpaceExplorer;
import org.lflang.analyses.statespace.StateSpaceNode;
import org.lflang.analyses.statespace.Tag;
import org.lflang.ast.ASTUtils;
import org.lflang.dsl.CLexer;
import org.lflang.dsl.CParser;
import org.lflang.dsl.CParser.BlockItemListContext;
import org.lflang.dsl.MTLLexer;
import org.lflang.dsl.MTLParser;
import org.lflang.dsl.MTLParser.MtlContext;
import org.lflang.generator.ActionInstance;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.GeneratorBase;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.generator.NamedInstance;
import org.lflang.generator.PortInstance;
import org.lflang.generator.ReactionInstance;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.RuntimeRange;
import org.lflang.generator.SendRange;
import org.lflang.generator.StateVariableInstance;
import org.lflang.generator.TargetTypes;
import org.lflang.generator.TimerInstance;
import org.lflang.generator.TriggerInstance;
import org.lflang.generator.docker.DockerGenerator;
import org.lflang.lf.AttrParm;
import org.lflang.lf.Attribute;
import org.lflang.lf.Connection;
import org.lflang.lf.Expression;
import org.lflang.lf.Time;
import org.lflang.target.Target;
import org.lflang.util.StringUtil;

/**
 * (EXPERIMENTAL) Generator for Uclid5 models.
 */
public class UclidGenerator extends GeneratorBase {

    ////////////////////////////////////////////
    //// Public fields
    /**
     * A list of reaction runtime instances.
     */
    public List<ReactionInstance.Runtime> reactionInstances = new ArrayList<ReactionInstance.Runtime>();

    /**
     * A list of action instances
     */
    public List<ActionInstance> actionInstances = new ArrayList<ActionInstance>();

    /**
     * Joint lists of the lists above.
     */
    // Triggers = ports + actions + timers
    public List<TriggerInstance> triggerInstances;

    // Named instances = triggers + state variables
    public List<NamedInstance> namedInstances;

    /**
     * A list of paths to the uclid files generated
     */
    public List<Path> generatedFiles = new ArrayList<>();

    public Map<Path, String> expectations = new HashMap<>();

    /**
     * The directory where the generated files are placed
     */
    public Path outputDir;

    /**
     * A runner for the generated Uclid files
     */
    public UclidRunner runner;

    /**
     * Completeness threshold
     */
    public int CT = 0;

    ////////////////////////////////////////////
    //// Private fields
    /**
     * A list of reactor runtime instances.
     */
    private List<ReactorInstance> reactorInstances = new ArrayList<ReactorInstance>();

    /**
     * State variables in the system
     */
    private List<StateVariableInstance> stateVariables = new ArrayList<StateVariableInstance>();

    /**
     * A list of input port instances
     */
    private List<PortInstance> inputInstances = new ArrayList<PortInstance>();

    /**
     * A list of output port instances
     */
    private List<PortInstance> outputInstances = new ArrayList<PortInstance>();

    /**
     * A list of input AND output port instances
     */
    private List<PortInstance> portInstances = new ArrayList<PortInstance>();

    /**
     * A list of timer instances
     */
    private List<TimerInstance> timerInstances = new ArrayList<TimerInstance>();

    /**
     * A list of MTL properties represented in Attributes.
     */
    private List<Attribute> properties;

    /**
     * The main place to put generated code.
     */
    private CodeBuilder code = new CodeBuilder();

    /**
     * Strings from the property attribute
     */
    private String name;

    /**
     * A tactic used to verify properties. Currently, only BMC (bounded model checking) is functional.
     * FIXME: For a future version that supports multiple tactics, the tactics should be stored in a
     * list.
     */
    enum Tactic {

        BMC, INDUCTION
    }

    private Tactic tactic;

    /**
     * Safety MTL property to be verified
     */
    private String spec;

    /**
     * A property's ground truth value, for debugging the verifier
     */
    private String expect;

    /**
     * The horizon (the total time interval required for evaluating an MTL property, which is derived
     * from the MTL spec), the completeness threshold (CT) (the number of transitions required for
     * evaluating the FOL spec in the trace), and the transpiled FOL spec.
     */
    // in nanoseconds
    private long horizon = 0;

    /**
     * First-Order Logic formula matching the Safety MTL property
     */
    private String FOLSpec = "";

    /**
     * Maximum CT supported. This is a hardcoded value.
     */
    private static final int CT_MAX_SUPPORTED = 100;

    /**
     * If true, use logical time-based semantics; otherwise, use event-based semantics, as described
     * in Sirjani et. al (2020). This is currently always false and serves as a placeholder for a
     * future version that supports logical time-based semantics.
     */
    private boolean logicalTimeBased = false;

    /**
     * Constructor
     */
    public UclidGenerator(LFGeneratorContext context, List<Attribute> properties) {
        super(context);
        this.properties = properties;
        this.runner = new UclidRunner(this);
    }

    ////////////////////////////////////////////////////////////
    //// Public methods
    public void doGenerate(Resource resource, LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////
    //// Protected methods
    protected void generateUclidFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateUclidCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateTimingSemantics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateTraceDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateReactionIdsAndStateVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateReactorSemantics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateTriggersAndReactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateConnectionAxioms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateActionAxioms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateTimerAxioms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateReactionTriggerAxioms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateInitialConditions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateReactionAxioms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateControlBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////
    //// Private methods
    private void setupDirectories() {
        // Make sure the target directory exists.
        Path modelGenDir = context.getFileConfig().getModelGenPath();
        this.outputDir = Paths.get(modelGenDir.toString());
        try {
            Files.createDirectories(outputDir);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("The models will be located in: " + outputDir);
    }

    /**
     * Populate the data structures.
     */
    private void populateDataStructures() {
        // Populate lists of reactor/reaction instances,
        // state variables, actions, ports, and timers.
        populateLists(this.main);
        // Join actions, ports, and timers into a list of triggers.
        this.triggerInstances = new ArrayList<TriggerInstance>(this.actionInstances);
        this.triggerInstances.addAll(portInstances);
        this.triggerInstances.addAll(timerInstances);
        // Join state variables and triggers
        this.namedInstances = new ArrayList<NamedInstance>(this.stateVariables);
        namedInstances.addAll(this.triggerInstances);
    }

    private void populateLists(ReactorInstance reactor) {
        // Reactor and reaction instances
        this.reactorInstances.add(reactor);
        for (var reaction : reactor.reactions) {
            this.reactionInstances.addAll(reaction.getRuntimeInstances());
        }
        // State variables, actions, ports, timers.
        for (var state : reactor.states) {
            this.stateVariables.add(state);
        }
        for (var action : reactor.actions) {
            this.actionInstances.add(action);
        }
        for (var port : reactor.inputs) {
            this.inputInstances.add(port);
            this.portInstances.add(port);
        }
        for (var port : reactor.outputs) {
            this.outputInstances.add(port);
            this.portInstances.add(port);
        }
        for (var timer : reactor.timers) {
            this.timerInstances.add(timer);
        }
        // Recursion
        for (var child : reactor.children) {
            populateLists(child);
        }
    }

    /**
     * Compute a completeness threadhold for each property by simulating a worst-case execution by
     * traversing the reactor instance graph and building a state space diagram.
     */
    private void computeCT() {
        StateSpaceExplorer explorer = new StateSpaceExplorer(this.main);
        explorer.explore(// findLoop
        new Tag(this.horizon, 0, false), // findLoop
        true);
        StateSpaceDiagram diagram = explorer.diagram;
        diagram.display();
        // Generate a dot file.
        try {
            CodeBuilder dot = diagram.generateDot();
            Path file = this.outputDir.resolve(this.tactic + "_" + this.name + ".dot");
            String filename = file.toString();
            dot.writeToFile(filename);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //// Compute CT
        if (!explorer.loopFound) {
            if (this.logicalTimeBased)
                this.CT = diagram.nodeCount();
            else {
                // FIXME: This could be much more efficient with
                // a linkedlist implementation. We can go straight
                // to the next node.
                StateSpaceNode node = diagram.head;
                this.CT = diagram.head.getReactionsInvoked().size();
                while (node != diagram.tail) {
                    node = diagram.getDownstreamNode(node);
                    this.CT += node.getReactionsInvoked().size();
                }
            }
        } else // Over-approximate CT by estimating the number of loop iterations required.
        {
            // Subtract the non-periodic logical time
            // interval from the total horizon.
            long horizonRemained = Math.subtractExact(this.horizon, diagram.loopNode.getTag().timestamp);
            // Check how many loop iteration is required
            // to check the remaining horizon.
            int loopIterations = 0;
            if (diagram.loopPeriod == 0 && horizonRemained != 0)
                throw new RuntimeException("ERROR: Zeno behavior detected while the horizon is non-zero. The program has no" + " finite CT.");
            else if (diagram.loopPeriod == 0 && horizonRemained == 0) {
                // Handle this edge case.
                throw new RuntimeException("Unhandled case: both the horizon and period are 0!");
            } else {
                loopIterations = (int) Math.ceil((double) horizonRemained / diagram.loopPeriod);
            }
            if (this.logicalTimeBased) {
                /*
        CT = steps required for the non-periodic part
             + steps required for the periodic part

        this.CT = (diagram.loopNode.index + 1)
            + (diagram.tail.index - diagram.loopNode.index + 1) * loopIterations;

        An overflow-safe version of the line above
        */
                int t0 = Math.addExact(diagram.loopNode.getIndex(), 1);
                int t1 = Math.subtractExact(diagram.tail.getIndex(), diagram.loopNode.getIndex());
                int t2 = Math.addExact(t1, 1);
                int t3 = Math.multiplyExact(t2, loopIterations);
                this.CT = Math.addExact(t0, t3);
            } else {
                // Get the number of events before the loop starts.
                // This stops right before the loopNode is encountered.
                StateSpaceNode node = diagram.head;
                int numReactionInvocationsBeforeLoop = 0;
                while (node != diagram.loopNode) {
                    numReactionInvocationsBeforeLoop += node.getReactionsInvoked().size();
                    node = diagram.getDownstreamNode(node);
                }
                // Account for the loop node in numReactionInvocationsBeforeLoop.
                numReactionInvocationsBeforeLoop += node.getReactionsInvoked().size();
                // Count the events from the loop node until
                // loop node is reached again.
                int numReactionInvocationsInsideLoop = 0;
                do {
                    node = diagram.getDownstreamNode(node);
                    numReactionInvocationsInsideLoop += node.getReactionsInvoked().size();
                } while (node != diagram.loopNode);
                /*
        CT = steps required for the non-periodic part
             + steps required for the periodic part

        this.CT = numReactionInvocationsBeforeLoop
            + numReactionInvocationsInsideLoop * loopIterations;

        An overflow-safe version of the line above
        */
                // System.out.println("DEBUG: numReactionInvocationsBeforeLoop: " +
                // numReactionInvocationsBeforeLoop);
                // System.out.println("DEBUG: numReactionInvocationsInsideLoop: " +
                // numReactionInvocationsInsideLoop);
                // System.out.println("DEBUG: loopIterations: " + loopIterations);
                int t0 = Math.multiplyExact(numReactionInvocationsInsideLoop, loopIterations);
                this.CT = Math.addExact(numReactionInvocationsBeforeLoop, t0);
            }
        }
    }

    /**
     * Process an MTL property.
     */
    private void processMTLSpec() {
        MTLLexer lexer = new MTLLexer(CharStreams.fromString(this.spec));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MTLParser parser = new MTLParser(tokens);
        MtlContext mtlCtx = parser.mtl();
        MTLVisitor visitor = new MTLVisitor(this.tactic);
        // The visitor transpiles the MTL into a Uclid axiom.
        this.FOLSpec = visitor.visitMtl(mtlCtx, "i", 0, "0", 0);
        this.horizon = visitor.getHorizon();
    }

    /////////////////////////////////////////////////
    //// Functions from generatorBase
    @Override
    public Target getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TargetTypes getTargetTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected DockerGenerator getDockerGenerator(LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
