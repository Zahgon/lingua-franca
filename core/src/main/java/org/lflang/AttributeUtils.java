package org.lflang;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.eclipse.emf.ecore.EObject;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.*;
import org.lflang.util.StringUtil;
import org.lflang.validation.AttributeSpec;

/**
 * A helper class for processing attributes in the AST.
 *
 * <p>An attribute is an annotation using the `@` syntax. For example, `@label("My Label")` is an
 * attribute. It is associated with whatever node comes immediately after it.
 *
 * @author Shaokai Lin
 * @author Clément Fournier
 * @author Alexander Schulz-Rosengarten
 * @ingroup Utilities
 */
public class AttributeUtils {

    public static List<Attribute> getAttributes(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Attribute findAttributeByName(EObject node, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Attribute> findAttributesByName(EObject node, String name) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getFirstArgumentValue(Attribute attr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getAttributeValue(EObject node, String attrName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AttrParm getAttributeParameter(Attribute attribute, String parameterName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean getBooleanAttributeParameter(Attribute attribute, String parameterName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSparse(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFederate(Reactor reactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasCBody(Reaction reaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getLabel(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getIconPath(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getPortSide(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> getLayoutOption(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Attribute getEnclaveAttribute(Instantiation node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEnclave(Instantiation node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEnclaveConnection(Instantiation node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getEnclaveNumWorkersFromAttribute(Instantiation node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue getMaxWait(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeValue getAbsentAfter(EObject node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
