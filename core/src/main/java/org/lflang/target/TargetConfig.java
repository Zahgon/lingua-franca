/**
 * **********
 *  Copyright (c) 2019, The University of California at Berkeley.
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
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON
 *  ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 * *************
 */
package org.lflang.target;

import static org.lflang.ast.ASTUtils.convertToEmptyListIfNull;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.eclipse.emf.ecore.resource.Resource;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.GeneratorArguments;
import org.lflang.generator.GeneratorUtils;
import org.lflang.lf.KeyValuePair;
import org.lflang.lf.KeyValuePairs;
import org.lflang.lf.LfFactory;
import org.lflang.lf.LfPackage.Literals;
import org.lflang.lf.TargetDecl;
import org.lflang.target.property.FastProperty;
import org.lflang.target.property.FedSetupProperty;
import org.lflang.target.property.FileListProperty;
import org.lflang.target.property.LoggingProperty;
import org.lflang.target.property.NoCompileProperty;
import org.lflang.target.property.TargetProperty;
import org.lflang.target.property.TimeOutProperty;
import org.lflang.target.property.type.TargetPropertyType;
import org.lflang.util.FileUtil;

/**
 * A class for keeping the current target configuration.
 *
 * <p>Class members of type String are initialized as empty strings, unless otherwise stated.
 *
 * @author Marten Lohstroh
 */
public class TargetConfig {

    /**
     * Error message to use when a target property does not exist in LF syntax.
     */
    public static final String NOT_IN_LF_SYNTAX_MESSAGE = "There is no representation of this property in the LF target property syntax";

    /**
     * The target of this configuration (e.g., C, TypeScript, Python).
     */
    public final Target target;

    /**
     * Additional sources to add to the compile command if appropriate.
     */
    public final List<String> compileAdditionalSources = new ArrayList<>();

    /**
     * Map of target properties
     */
    protected final Map<TargetProperty<?, ?>, Object> properties = new HashMap<>();

    /**
     * Map from
     */
    protected final Map<TargetProperty<?, ?>, KeyValuePair> keyValuePairs = new HashMap<>();

    /**
     * Set of target properties that have been assigned a value
     */
    private final Set<TargetProperty<?, ?>> setProperties = new HashSet<>();

    /**
     * The main resource that is under compilation.
     */
    protected Resource mainResource;

    public static TargetConfig getMockInstance(Target target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new target configuration based on the given target declaration AST node only.
     *
     * @param target AST node of a target declaration.
     */
    protected TargetConfig(Target target) {
        this.target = target;
        // Register target-specific properties
        target.initialize(this);
        // Register target properties for internal use.
        this.register(FedSetupProperty.INSTANCE);
        // Register general-purpose properties
        this.register(FastProperty.INSTANCE, LoggingProperty.INSTANCE, NoCompileProperty.INSTANCE, TimeOutProperty.INSTANCE);
    }

    protected void load(Resource resource, MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new target configuration based on the given target declaration AST node and the
     * arguments passed to the code generator.
     *
     * @param resource The main resource.
     * @param args The arguments passed to the code generator.
     * @param reporter An error reporter.
     */
    public TargetConfig(Resource resource, GeneratorArguments args, MessageReporter reporter) {
        this(Target.fromDecl(GeneratorUtils.findTargetDecl(resource)));
        this.mainResource = resource;
        load(resource, reporter);
        load(args, reporter);
        // Validate to ensure consistency
        validate(reporter);
    }

    public void mergeImportedConfig(Resource importedResource, Resource mainResource, Predicate<TargetProperty> loadOrNot, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(TargetConfig config, List<KeyValuePair> pairs, Path relativePath, Predicate<TargetProperty> loadOrNot, MessageReporter err) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void load(JsonObject jsonObject, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSupported(TargetProperty p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reportUnsupportedTargetProperty(String name, MessageReporter.Stage2 stage2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Resource getMainResource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void register(TargetProperty<?, ?>... properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset(TargetProperty<?, ?> property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T, S extends TargetPropertyType> T get(TargetProperty<T, S> property) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, S extends TargetPropertyType> T getOrDefault(TargetProperty<T, S> property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSet(TargetProperty<?, ?> property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String listOfRegisteredProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TargetProperty<?, ?>> getAssignedProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TargetProperty<?, ?>> getRegisteredProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TargetProperty<?, ?>> forName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void load(GeneratorArguments args, MessageReporter err) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, S extends TargetPropertyType> void set(TargetProperty<T, S> property, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String settings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, S extends TargetPropertyType> KeyValuePair lookup(TargetProperty<T, S> targetProperty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFederated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<KeyValuePair> extractProperties(TargetConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TargetProperty<?, ?>> loaded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TargetDecl extractTargetDecl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validate(MessageReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
