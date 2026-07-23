package org.lflang.diagram.lsp;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Lingua Franca (LF) file. This file can contain multiple ReactorNode elements, with
 * each node potentially having zero or more of these reactors.
 *
 * @ingroup LSP
 */
public class LibraryFile {

    // The label (name) associated with the LF file.
    private String label;

    // The URI specifying the location of the LF file.
    private String uri;

    // The list of reactors included within the LF file.
    private List<ReactorNode> children;

    /**
     * Constructs a new LibraryFile with the specified URI.
     *
     * @param uri The URI specifying the location of the LF file.
     */
    public LibraryFile(String uri) {
        this.uri = uri;
        String[] splits = uri.split("/");
        this.label = splits[splits.length - 1];
        this.children = new ArrayList<>();
    }

    public String getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ReactorNode> getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
