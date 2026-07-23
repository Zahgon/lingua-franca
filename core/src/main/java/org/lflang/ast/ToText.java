package org.lflang.ast;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.nodemodel.ICompositeNode;
import org.eclipse.xtext.nodemodel.ILeafNode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.lflang.lf.BracedListExpression;
import org.lflang.lf.BracketListExpression;
import org.lflang.lf.CStyleArraySpec;
import org.lflang.lf.Code;
import org.lflang.lf.CodeExpr;
import org.lflang.lf.Host;
import org.lflang.lf.Literal;
import org.lflang.lf.ParameterReference;
import org.lflang.lf.Time;
import org.lflang.lf.Type;
import org.lflang.lf.TypeParm;
import org.lflang.lf.VarRef;
import org.lflang.lf.util.LfSwitch;
import org.lflang.util.StringUtil;

/**
 * Switch class for converting AST nodes to some textual representation that seems likely to be
 * useful for as many code generators as possible.
 *
 * @ingroup Utilities
 */
public class ToText extends LfSwitch<String> {

    /// public instance initialized when loading the class
    public static final ToText instance = new ToText();

    // private constructor
    private ToText() {
        super();
    }

    @Override
    public String caseCStyleArraySpec(CStyleArraySpec spec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseCodeExpr(CodeExpr object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseCode(Code code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseBracedListExpression(BracedListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseBracketListExpression(BracketListExpression object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseHost(Host host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseLiteral(Literal l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseParameterReference(ParameterReference p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseTime(Time t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseTypeParm(TypeParm t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String caseVarRef(VarRef v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String defaultCase(EObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
