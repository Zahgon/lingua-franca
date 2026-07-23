package org.lflang.generator.python;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.lflang.AttributeUtils;
import org.lflang.FileConfig;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.CodeBuilder;
import org.lflang.generator.CodeMap;
import org.lflang.generator.GeneratorResult;
import org.lflang.generator.IntegratedBuilder;
import org.lflang.generator.LFGeneratorContext;
import org.lflang.generator.ReactorInstance;
import org.lflang.generator.SubContext;
import org.lflang.generator.TargetTypes;
import org.lflang.generator.c.CCmakeGenerator;
import org.lflang.generator.c.CGenerator;
import org.lflang.generator.c.CUtil;
import org.lflang.generator.c.TypeParameterizedReactor;
import org.lflang.generator.docker.PythonDockerGenerator;
import org.lflang.lf.Action;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.Model;
import org.lflang.lf.Output;
import org.lflang.lf.Port;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.VarRef;
import org.lflang.lf.WidthSpec;
import org.lflang.target.Target;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.CmakeArgsProperty;
import org.lflang.target.property.DockerProperty;
import org.lflang.target.property.ProtobufsProperty;
import org.lflang.target.property.PythonVersionProperty;
import org.lflang.util.FileUtil;
import org.lflang.util.LFCommand;

/**
 * Generator for Python target. This class generates Python code defining each reactor class given
 * in the input .lf file and imported .lf files.
 *
 * <p>Each class will contain all the reaction functions defined by the user in order, with the
 * necessary ports/actions given as parameters. Moreover, each class will contain all state
 * variables in native Python format.
 *
 * <p>A backend is also generated using the CGenerator that interacts with the C code library (see
 * CGenerator.xtend). The backend is responsible for passing arguments to the Python reactor
 * functions.
 *
 * @author Soroush Bateni
 * @ingroup Generator
 */
public class PythonGenerator extends CGenerator implements CCmakeGenerator.SetUpMainTarget {

    // Used to add statements that come before reactor classes and user code
    private final CodeBuilder pythonPreamble = new CodeBuilder();

    // Used to add module requirements to setup.py (delimited with ,)
    private final List<String> pythonRequiredModules = new ArrayList<>();

    /**
     * Indicator that we have already generated top-level preambles.
     */
    private Set<Model> generatedTopLevelPreambles = new HashSet<Model>();

    private final PythonTypes types;

    public PythonGenerator(LFGeneratorContext context) {
        this(context, new PythonTypes(), new CCmakeGenerator(context.getFileConfig(), List.of("lib/python_action.c", "lib/python_port.c", "lib/python_tag.c", "lib/python_time.c", "lib/pythontarget.c"), // Temporarily, because can't pass this.
        null, generateCmakeInstall(context.getFileConfig(), context.getTargetConfig())));
        cmakeGenerator.setCmakeGenerator(this);
    }

    private PythonGenerator(LFGeneratorContext context, PythonTypes types, CCmakeGenerator cmakeGenerator) {
        super(context, false, types, cmakeGenerator, new PythonDelayBodyGenerator(types));
        this.types = types;
    }

    /**
     * Generic struct for ports with primitive types and statically allocated arrays in Lingua Franca.
     * This template is defined as typedef struct { bool is_present; lf_sparse_io_record_t*
     * sparse_record; // NULL if there is no sparse record. int destination_channel; // -1 if there is
     * no destination. PyObject* value; int num_destinations; lf_token_t* token; int length; void
     * (*destructor) (void* value); void* (*copy_constructor) (void* value);
     * FEDERATED_GENERIC_EXTENSION } generic_port_instance_struct;
     *
     * <p>See reactor-c/python/lib/pythontarget.h for details.
     */
    String genericPortType = "generic_port_instance_struct";

    /**
     * Generic struct for actions. This template is defined as typedef struct { trigger_t* trigger;
     * PyObject* value; bool is_present; bool has_value; lf_token_t* token;
     * FEDERATED_CAPSULE_EXTENSION } generic_action_instance_struct;
     *
     * <p>See reactor-c/python/lib/pythontarget.h for details.
     */
    String genericActionType = "generic_action_instance_struct";

    @Override
    public Target getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Set<String> protoNames = new HashSet<>();

    // //////////////////////////////////////////
    // // Public methods
    @Override
    public TargetTypes getTargetTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // //////////////////////////////////////////
    // // Protected methods
    public String generatePythonReactorClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String generatePythonCode(String pyModuleName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Path, CodeMap> generatePythonFiles(String lfModuleName, String pyModuleName, String pyFileName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String generateDirectives() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String generateTopLevelPreambles(Reactor ignored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add the Model for the given reactor and all its superclasses to the set.
     */
    private void addModelAndSuperClassModels(Reactor reactor, Set<Model> models) {
        models.add((Model) reactor.eContainer());
        var superClasses = ASTUtils.superClasses(reactor);
        if (superClasses != null) {
            for (var superClass : superClasses) {
                models.add((Model) superClass.eContainer());
            }
        }
    }

    @Override
    protected void handleProtoFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void processProtoFile(String filename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void generateAuxiliaryStructs(CodeBuilder builder, TypeParameterizedReactor tpr, boolean userFacing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void generateAuxiliaryStructsForPort(CodeBuilder builder, TypeParameterizedReactor tpr, Port port) {
        boolean isTokenType = CUtil.isTokenType(ASTUtils.getInferredType(port));
        builder.pr(PythonPortGenerator.generateAliasTypeDef(tpr, port, isTokenType, genericPortType));
    }

    private void generateAuxiliaryStructsForAction(CodeBuilder builder, TypeParameterizedReactor tpr, Action action) {
        builder.pr(PythonActionGenerator.generateAliasTypeDef(tpr, action, genericActionType));
    }

    @Override
    public boolean isOSCompatible() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doGenerate(Resource resource, LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected PythonDockerGenerator getDockerGenerator(LFGeneratorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateReaction(CodeBuilder src, Reaction reaction, TypeParameterizedReactor tpr, int reactionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateStateVariableInitializations(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateParameterInitialization(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean supportsNativeParameterReferences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateMethods(CodeBuilder src, TypeParameterizedReactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateUserPreamblesForReactor(Reactor reactor, CodeBuilder src) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateReactorClassHeaders(TypeParameterizedReactor tpr, String headerName, CodeBuilder header, CodeBuilder src) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateReactorInstanceExtension(ReactorInstance instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateSelfStructExtension(CodeBuilder selfStructBody, Reactor reactor, CodeBuilder constructorCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getConflictingConnectionsInModalReactorsBody(VarRef sourceRef, VarRef destRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean setUpGeneralParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void additionalPostProcessingForModes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCmakeCode(boolean hasMain, String executableName, Stream<String> cSources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Escape a string for embedding in a CMake double-quoted string literal.
     */
    private static String escapeForCmakeDoubleQuotedString(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    /**
     * CMake {@code set(LF_USER_PYTHON_LAUNCHER ...)} line: non-empty when the user set {@code
     * Python_EXECUTABLE} in {@code cmake-args}, so install scripts keep that exact command (e.g.
     * {@code mjpython}) instead of whatever path FindPython canonicalizes to.
     */
    private static String cmakeUserPythonLauncherLine(TargetConfig targetConfig) {
        String userPy = targetConfig.getOrDefault(CmakeArgsProperty.INSTANCE).get("Python_EXECUTABLE");
        if (userPy != null && !userPy.isBlank()) {
            return "set(LF_USER_PYTHON_LAUNCHER \"" + escapeForCmakeDoubleQuotedString(userPy.strip()) + "\")";
        }
        return "set(LF_USER_PYTHON_LAUNCHER \"\")";
    }

    private static String generateCmakeInstall(FileConfig fileConfig, TargetConfig targetConfig) {
        final var pyMainPath = fileConfig.getSrcGenPath().resolve(fileConfig.name + ".py").toAbsolutePath();
        // need to replace '\' with '\\' on Windwos for proper escaping in cmake
        final var pyMainName = pyMainPath.toString().replace("\\", "\\\\");
        final var userLauncherLine = cmakeUserPythonLauncherLine(targetConfig);
        return """
              if (NOT DEFINED CMAKE_INSTALL_BINDIR)
                set(CMAKE_INSTALL_BINDIR "bin")
              endif()
              <userLauncherLine>
              if(LF_USER_PYTHON_LAUNCHER STREQUAL "")
                set(LF_PY_FOR_LAUNCHER "${Python_EXECUTABLE}")
              else()
                set(LF_PY_FOR_LAUNCHER "${LF_USER_PYTHON_LAUNCHER}")
              endif()
              if(WIN32)
                file(GENERATE OUTPUT <fileName>.bat CONTENT
                  "@echo off
            \
                  ${LF_PY_FOR_LAUNCHER} <pyMainName> %*"
                )
                install(PROGRAMS ${CMAKE_CURRENT_BINARY_DIR}/<fileName>.bat DESTINATION ${CMAKE_INSTALL_BINDIR})
              else()
                file(GENERATE OUTPUT <fileName> CONTENT
                    "#!/bin/sh\\n\\
                    ${LF_PY_FOR_LAUNCHER} <pyMainName> \\"$@\\""
                )
                install(PROGRAMS ${CMAKE_CURRENT_BINARY_DIR}/<fileName> DESTINATION ${CMAKE_INSTALL_BINDIR})
              endif()
            """.replace("<userLauncherLine>", userLauncherLine).replace("<fileName>", fileConfig.name).replace("<pyMainName>", pyMainName);
    }

    /**
     * Generate the name of the python module.
     *
     * <p>Ideally, this function would belong in a class like `PyFileConfig` that specifies all
     * the paths to the generated code.
     *
     * @param lfModuleName The name of the LF module.
     * @return The name of the python module.
     */
    private static String generatePythonModuleName(String lfModuleName) {
        return "LinguaFranca" + lfModuleName;
    }

    /**
     * Generate the python file name given an `lfModuleName`.
     *
     * <p>Ideally, this function would belong in a class like `PyFileConfig` that specifies all
     * the paths to the generated code.
     *
     * @param lfModuleName The name of the LF module
     * @return The name of the generated python file.
     */
    private static String generatePythonFileName(String lfModuleName) {
        return lfModuleName + ".py";
    }

    @Override
    protected void copyTargetFiles() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
