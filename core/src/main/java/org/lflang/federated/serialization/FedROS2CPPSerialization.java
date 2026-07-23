package org.lflang.federated.serialization;

import org.lflang.generator.GeneratorBase;
import org.lflang.target.Target;
import org.lflang.target.property.CompilerProperty;

/**
 * Enables support for ROS 2 serialization in C/C++ code.
 *
 * @author Soroush Bateni
 * @ingroup Federated
 */
public class FedROS2CPPSerialization implements FedSerialization {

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

    @Override
    public StringBuilder generateNetworkSerializerCode(String varName, String originalType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringBuilder generateNetworkSerializerCode(String varName, String originalType, boolean isSharedPtrType) {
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
