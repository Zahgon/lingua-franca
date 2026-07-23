package org.lflang.federated.generator;

import org.lflang.federated.serialization.SupportedSerializers;
import org.lflang.generator.PortInstance;
import org.lflang.generator.RuntimeRange;
import org.lflang.generator.SendRange;
import org.lflang.lf.Connection;

/**
 * Class representing a federated connection.
 *
 * <p>This is an undocumented class written by a previous contributor who is no longer active. It
 * merely serves as a record, presumably to make it easier to pass around information around.
 *
 * @author Soroush Bateni
 * @ingroup Federated
 */
public class FedConnectionInstance {

    SendRange srcRange;

    RuntimeRange<PortInstance> dstRange;

    int srcChannel;

    int srcBank;

    int dstChannel;

    int dstBank;

    FederateInstance srcFederate;

    FederateInstance dstFederate;

    SupportedSerializers serializer;

    public FedConnectionInstance(SendRange srcRange, RuntimeRange<PortInstance> dstRange, int srcChannel, int srcBank, int dstChannel, int dstBank, FederateInstance srcFederate, FederateInstance dstFederate, SupportedSerializers serializer) {
        this.srcRange = srcRange;
        this.srcChannel = srcChannel;
        this.srcBank = srcBank;
        this.dstChannel = dstChannel;
        this.dstBank = dstBank;
        this.srcFederate = srcFederate;
        this.dstFederate = dstFederate;
        this.dstRange = dstRange;
        this.serializer = serializer;
        this.srcFederate.connections.add(this);
        this.dstFederate.connections.add(this);
    }

    public int getSrcChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSrcBank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDstChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDstBank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FederateInstance getSrcFederate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FederateInstance getDstFederate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SupportedSerializers getSerializer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Connection getDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PortInstance getSourcePortInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PortInstance getDestinationPortInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
