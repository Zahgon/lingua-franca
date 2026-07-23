package org.lflang.generator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.eclipse.emf.ecore.EObject;

/**
 * Base class for compile-time instances with names in Lingua Franca. An instance of concrete
 * subclasses of this class represents one or more runtime instances of a reactor, port, reaction,
 * etc. There will be more than one runtime instance if the object or any of its parents is a bank
 * of reactors.
 *
 * @author Marten Lohstroh
 * @author Edward A. Lee
 * @ingroup Instances
 */
public abstract class NamedInstance<T extends EObject> {

    /**
     * Construct a new instance with the specified definition and parent. E.g., for a reactor
     * instance, the definition is Instantiation, and for a port instance, it is Port. These are nodes
     * in the AST. This is protected because only subclasses should be constructed.
     *
     * @param definition The definition in the AST for this instance.
     * @param parent The reactor instance that creates this instance.
     */
    protected NamedInstance(T definition, ReactorInstance parent) {
        this.definition = definition;
        this.parent = parent;
        // Calculate the depth.
        this.depth = 0;
        ReactorInstance p = parent;
        while (p != null) {
            p = p.parent;
            this.depth++;
        }
    }

    //////////////////////////////////////////////////////
    //// Public fields.
    /**
     * A limit on the number of characters returned by uniqueID.
     */
    public static int identifierLengthLimit = 40;

    //////////////////////////////////////////////////////
    //// Public methods.
    public T getDefinition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullNameWithJoiner(String joiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the name of this instance as given in its definition. Note that this is unique only
     * relative to other instances with the same parent.
     *
     * @return The name of this instance within its parent.
     */
    public abstract String getName();

    public ReactorInstance getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReactorInstance getParent(int d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasParent(ReactorInstance container) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ReactorInstance> parents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReactorInstance root() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWidth(int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String uniqueID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModeInstance getMode(boolean direct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////////////////////////////
    //// Protected fields.
    /**
     * The Instantiation AST object from which this was created.
     */
    T definition;

    /**
     * The reactor instance that creates this instance.
     */
    ReactorInstance parent;

    /**
     * Map from a name of the form a_b_c to the number of unique IDs with that prefix that have been
     * already assigned. If none have been assigned, then there is no entry in this map. This map
     * should be non-null only for the main reactor (the top level).
     */
    HashMap<String, Integer> uniqueIDCount;

    /**
     * The width of this instance. This is 1 for everything except a PortInstance representing a
     * multiport and a ReactorInstance representing a bank.
     */
    int width = 1;

    //////////////////////////////////////////////////////
    //// Protected fields.
    /**
     * The depth in the hierarchy of this instance. This is 0 for main or federated, 1 for the
     * reactors immediately contained, etc.
     */
    protected int depth = 0;

    //////////////////////////////////////////////////////
    //// Private fields.
    /**
     * The full name of this instance.
     */
    private String _fullName = null;

    /**
     * Unique ID for this instance. This is null until uniqueID() is called.
     */
    private String _uniqueID = null;
}
