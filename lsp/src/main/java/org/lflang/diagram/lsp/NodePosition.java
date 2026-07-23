package org.lflang.diagram.lsp;

/**
 * Position of a node within a text document or code file.
 *
 * <p>A position is a pair of integers representing the starting and ending line numbers.
 *
 * @ingroup LSP
 */
public class NodePosition {

    // The starting position of the node.
    private int start;

    // The ending position of the node.
    private int end;

    /**
     * Constructs a new NodePosition with the specified start and end positions.
     *
     * @param start The starting position of the node.
     * @param end The ending position of the node.
     */
    public NodePosition(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
