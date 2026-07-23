package org.lflang.federated.serialization;

import org.lflang.generator.GeneratorBase;
import org.lflang.target.Target;

/**
 * Enables support for custom serialization.
 *
 * @author Shulu Li
 * @ingroup Federated
 */
public class FedCustomPythonSerialization implements FedSerialization {

    String customSerializerPackage;

    public FedCustomPythonSerialization(String customSerializerPackage) {
        this.customSerializerPackage = customSerializerPackage;
    }

    @Override
    public boolean isCompatible(GeneratorBase generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String serializedBufferLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String serializedBufferVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String initializeCustomSerializer() {
        return "if (self->custom_serializer == NULL) \n" + "self->custom_serializer = load_serializer(\"%s\");\n".formatted(customSerializerPackage);
    }

    @Override
    public StringBuilder generateNetworkSerializerCode(String varName, String originalType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringBuilder generateNetworkDeserializerCode(String varName, String targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringBuilder generatePreambleForSupport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StringBuilder generateCompilerExtensionForSupport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
