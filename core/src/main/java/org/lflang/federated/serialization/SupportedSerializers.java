package org.lflang.federated.serialization;

/**
 * The supported serializers.
 *
 * @author Soroush Bateni
 * @ingroup Federated
 */
public enum SupportedSerializers {

    // Dangerous: just copies the memory layout of the sender
    NATIVE("native"),
    ROS2("ros2"),
    PROTO("proto"),
    CUSTOM("");

    private String serializer;

    SupportedSerializers(String serializer) {
        this.serializer = serializer;
    }

    public String getSerializer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSerializer(String serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SupportedSerializers fromCustomString(String serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
