package org.lflang.generator;

import com.google.common.base.Objects;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.eclipse.core.resources.IMarker;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.lsp4j.DiagnosticSeverity;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.IteratorExtensions;
import org.lflang.AttributeUtils;
import org.lflang.FileConfig;
import org.lflang.MainConflictChecker;
import org.lflang.MessageReporter;
import org.lflang.analyses.uclid.UclidGenerator;
import org.lflang.ast.ASTUtils;
import org.lflang.ast.AstTransformation;
import org.lflang.generator.docker.DockerComposeGenerator;
import org.lflang.generator.docker.DockerGenerator;
import org.lflang.graph.InstantiationGraph;
import org.lflang.lf.Attribute;
import org.lflang.lf.Connection;
import org.lflang.lf.Instantiation;
import org.lflang.lf.LfFactory;
import org.lflang.lf.Mode;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.VarRef;
import org.lflang.target.Target;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.FilesProperty;
import org.lflang.target.property.SingleThreadedProperty;
import org.lflang.target.property.VerifyProperty;
import org.lflang.util.FileUtil;
import org.lflang.validation.AbstractLFValidator;

/**
 * Generator base class for specifying core functionality that all code generators should have.
 *
 * @author Edward A. Lee
 * @author Marten Lohstroh
 * @author Christian Menard
 * @author Matt Weber
 * @author Soroush Bateni
 * @ingroup Generator
 */
public abstract class GeneratorBase extends AbstractLFValidator {

    /**
     * The main (top-level) reactor instance.
     */
    public ReactorInstance main;

    /**
     * An error reporter for reporting any errors or warnings during the code generation
     */
    public MessageReporter messageReporter;

    /**
     * The current target configuration.
     */
    protected final TargetConfig targetConfig;

    public TargetConfig getTargetConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final LFGeneratorContext context;

    /**
     * A factory for compiler commands.
     */
    protected GeneratorCommandFactory commandFactory;

    public GeneratorCommandFactory getCommandFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Definition of the main (top-level) reactor. This is an automatically generated AST node for the
     * top-level reactor.
     */
    protected Instantiation mainDef;

    public Instantiation getMainDef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A list of Reactor definitions in the main resource, including non-main reactors defined in
     * imported resources. These are ordered in the list in such a way that each reactor is preceded
     * by any reactor that it instantiates using a command like `foo = new Foo();`
     */
    protected List<Reactor> reactors = new ArrayList<>();

    /**
     * Graph that tracks dependencies between instantiations. This is a graph where each node is a
     * Reactor (not a ReactorInstance) and an arc from Reactor A to Reactor B means that B contains an
     * instance of A, constructed with a statement like `a = new A();` After creating the graph,
     * sort the reactors in topological order and assign them to the reactors class variable. Hence,
     * after this method returns, `this.reactors` will be a list of Reactors such that any
     * reactor is preceded in the list by reactors that it instantiates.
     */
    protected InstantiationGraph instantiationGraph;

    /**
     * Map from reactions to bank indices
     */
    protected Map<Reaction, Integer> reactionBankIndices = null;

    /**
     * Indicates whether the current Lingua Franca program contains model reactors.
     */
    public boolean hasModalReactors = false;

    /**
     * Indicates whether the program has any watchdogs. This is used to check for support.
     */
    public boolean hasWatchdogs = false;

    /**
     * A list ot AST transformations to apply before code generation
     */
    private final List<AstTransformation> astTransformations = new ArrayList<>();

    /**
     * Create a new GeneratorBase object.
     */
    public GeneratorBase(LFGeneratorContext context) {
        this.context = context;
        this.targetConfig = context.getTargetConfig();
        this.messageReporter = context.getErrorReporter();
        this.commandFactory = new GeneratorCommandFactory(messageReporter, context.getFileConfig());
    }

    protected void registerTransformation(AstTransformation transformation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the given reactor is defined in another file, process its target properties so that they are
     * reflected in the target configuration.
     */
    private void loadTargetProperties(Resource resource) {
        var mainFileConfig = this.context.getFileConfig();
        if (resource != mainFileConfig.resource) {
            this.context.getTargetConfig().mergeImportedConfig(LFGenerator.createFileConfig(resource, mainFileConfig.getSrcGenBasePath(), mainFileConfig.useHierarchicalBin).resource, mainFileConfig.resource, p -> p.loadFromImport(), this.messageReporter);
        }
    }

    public void doGenerate(Resource resource, LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createMainInstantiation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setReactorsAndInstantiationGraph(LFGeneratorContext.Mode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void copyUserFiles(TargetConfig targetConfig, FileConfig fileConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean errorsOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
   * Return the TargetTypes instance associated with this.
   */
    public abstract TargetTypes getTargetTypes();

    public void setReactionBankIndex(Reaction reaction, int bankIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getReactionBankIndex(Reaction reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // //////////////////////////////////////////
    // // Protected methods.
    protected void checkModalReactorSupport(boolean isSupported) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkWatchdogSupport(boolean isSupported) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds and transforms connections into forwarding reactions iff the connections have the same
     * destination as other connections or reaction in mutually exclusive modes.
     */
    private void transformConflictingConnectionsInModalReactors(Set<Resource> resources) {
        for (Resource r : resources) {
            var transform = ASTUtils.findConflictingConnectionsInModalReactors(r);
            if (!transform.isEmpty()) {
                var factory = LfFactory.eINSTANCE;
                for (Connection connection : transform) {
                    // Currently only simple transformations are supported
                    if (connection.isPhysical() || connection.getDelay() != null || connection.isIterated() || connection.getLeftPorts().size() > 1 || connection.getRightPorts().size() > 1) {
                        messageReporter.at(connection).error("Cannot transform connection in modal reactor. Connection uses currently not" + " supported features.");
                    } else {
                        var reaction = factory.createReaction();
                        ((Mode) connection.eContainer()).getReactions().add(reaction);
                        var sourceRef = connection.getLeftPorts().get(0);
                        var destRef = connection.getRightPorts().get(0);
                        reaction.getTriggers().add(sourceRef);
                        reaction.getEffects().add(destRef);
                        var code = factory.createCode();
                        code.setBody(getConflictingConnectionsInModalReactorsBody(sourceRef, destRef));
                        reaction.setCode(code);
                        EcoreUtil.remove(connection);
                    }
                }
            }
        }
    }

    protected String getConflictingConnectionsInModalReactorsBody(VarRef source, VarRef dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void additionalPostProcessingForModes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parsed error message from a compiler is returned here.
     */
    public static class ErrorFileAndLine {

        public String filepath = null;

        public String line = "1";

        public String character = "0";

        public String message = "";

        // false for a warning.
        public boolean isError = true;

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected ErrorFileAndLine parseCommandOutput(String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reportCommandErrors(String stderr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void cleanIfNeeded(LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a `DockerGenerator` instance suitable for the target.
     */
    protected abstract DockerGenerator getDockerGenerator(LFGeneratorContext context);

    protected boolean buildUsingDocker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if `@property` is used. If so, instantiate a UclidGenerator. The verification model needs
     * to be generated before the target code since code generation changes LF program (desugar
     * connections, etc.).
     */
    private void runVerifierIfPropertiesDetected(Resource resource, LFGeneratorContext lfContext) {
        Optional<Reactor> mainOpt = ASTUtils.getMainReactor(resource);
        if (mainOpt.isEmpty())
            return;
        Reactor main = mainOpt.get();
        final MessageReporter messageReporter = lfContext.getErrorReporter();
        List<Attribute> properties = AttributeUtils.getAttributes(main).stream().filter(attr -> attr.getAttrName().equals("property")).collect(Collectors.toList());
        if (properties.size() > 0) {
            // Provide a warning.
            messageReporter.nowhere().warning("Verification using \"@property\" and \"--verify\" is an experimental feature. Use" + " with caution.");
            // Generate uclid files.
            UclidGenerator uclidGenerator = new UclidGenerator(lfContext, properties);
            uclidGenerator.doGenerate(resource, lfContext);
            // Check the generated uclid files.
            if (uclidGenerator.targetConfig.get(VerifyProperty.INSTANCE)) {
                // Check if Uclid5 and Z3 are installed.
                if (commandFactory.createCommand("uclid", List.of()) == null || commandFactory.createCommand("z3", List.of()) == null) {
                    messageReporter.nowhere().error("Fail to check the generated verification models because Uclid5 or Z3 is not" + " installed.");
                } else {
                    // Run the Uclid tool.
                    uclidGenerator.runner.run();
                }
            } else {
                messageReporter.nowhere().warning("The \"verify\" target property is set to false. Skip checking the verification" + " model. To check the generated verification models, set the \"verify\"" + " target property to true or pass \"--verify\" to the lfc command");
            }
        }
    }

    private void reportIssue(StringBuilder message, Integer lineNumber, Path path, int severity) {
        DiagnosticSeverity convertedSeverity = severity == IMarker.SEVERITY_ERROR ? DiagnosticSeverity.Error : DiagnosticSeverity.Warning;
        messageReporter.atNullableLine(path, lineNumber).report(convertedSeverity, message.toString());
    }

    // //////////////////////////////////////////////////
    // // Private functions
    public void printInfo(LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the Targets enum for the current target
     */
    public abstract Target getTarget();
}
