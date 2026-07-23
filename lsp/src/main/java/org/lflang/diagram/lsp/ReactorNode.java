package org.lflang.diagram.lsp;

/**
 * Represents a node in a hierarchical structure where each node has a label, a URI, and positional
 * information. This node typically represents a reactor within a Lingua Franca (LF) file.
 *
 * @see LibraryFile
 * @ingroup LSP
 */
public class ReactorNode {

    // The name or label of the reactor.
    private String label;

    // The URI indicating the location of the LF file that contains the reactor.
    private String uri;

    // The position of the reactor within the LF file.
    private NodePosition position;

    /**
     * Constructs a new ReactorNode with the specified label, URI, and position.
     *
     * @param label The label or name of the reactor.
     * @param uri The URI that specifies the location of the LF file containing the reactor.
     * @param position The position of the reactor within the LF file.
     */
    public ReactorNode(String label, String uri, NodePosition position) {
        this.label = label;
        this.uri = uri;
        this.position = position;
    }

    public String getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodePosition getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
