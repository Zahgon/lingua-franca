package org.lflang.generator;

import static org.lflang.generator.c.CMixedRadixGenerator.*;
import static org.lflang.util.StringUtil.joinObjects;
import java.io.IOException;
import java.nio.file.Path;
import org.eclipse.emf.common.CommonPlugin;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.lflang.ast.ASTUtils;
import org.lflang.generator.c.CUtil;
import org.lflang.lf.Code;
import org.lflang.util.FileUtil;

/**
 * Helper class for printing code with indentation. This class is backed by a StringBuilder and is
 * used to accumulate code to be printed to a file. Its main function is to handle indentation.
 *
 * @author Edward A. Lee
 * @author Peter Donovan
 * @ingroup Utilities
 */
public class CodeBuilder {

    private static final String END_SOURCE_LINE_NUMBER_TAG = "/* END PR SOURCE LINE NUMBER 9sD0aiwE01RcMWl */";

    /**
     * Construct a new empty code emitter.
     */
    public CodeBuilder() {
    }

    /**
     * Construct a new code emitter with the text and indentation of the specified code emitter.
     *
     * @param model The model code emitter.
     */
    public CodeBuilder(CodeBuilder model) {
        indentation = model.indentation;
        code.append(model);
    }

    /////////////////////////////////////////////
    ///// Public methods.
    public String getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void indent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(int position, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void newLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pr(String format, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pr(CharSequence text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void prSourceLineNumber(EObject eObject, boolean suppress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void prEndSourceLineNumber(boolean suppress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void prComment(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CodeBuilder removeLines(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startScopedBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startScopedBlock(ReactorInstance reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startChannelIteration(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startScopedBankChannelIteration(PortInstance port, String count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startScopedRangeBlock(RuntimeRange<PortInstance> range, String runtimeIndex, String bankIndex, String channelIndex, boolean nested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startScopedRangeBlock(SendRange srcRange, RuntimeRange<PortInstance> dstRange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endScopedBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endChannelIteration(PortInstance port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endScopedBankChannelIteration(PortInstance port, String count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endScopedRangeBlock(RuntimeRange<PortInstance> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endScopedRangeBlock(SendRange srcRange, RuntimeRange<PortInstance> dstRange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unindent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CodeMap writeToFile(String path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////
    //// Private fields.
    /**
     * Place to store the code.
     */
    private final StringBuilder code = new StringBuilder();

    /**
     * Current indentation.
     */
    private String indentation = "";
}
