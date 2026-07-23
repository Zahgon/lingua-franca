package org.lflang;

import com.google.inject.Inject;
import java.util.Set;
import java.util.stream.Collectors;
import org.antlr.runtime.RecognitionException;
import org.antlr.runtime.Token;
import org.eclipse.xtext.GrammarUtil;
import org.eclipse.xtext.IGrammarAccess;
import org.eclipse.xtext.nodemodel.SyntaxErrorMessage;
import org.eclipse.xtext.parser.antlr.SyntaxErrorMessageProvider;

/**
 * Custom error message provider that intercepts syntax errors.
 *
 * @author Marten Lohstroh
 * @ingroup Validation
 */
public class LFSyntaxErrorMessageProvider extends SyntaxErrorMessageProvider {

    /**
     * Issue code for syntax error due to misused keyword.
     */
    public static String USED_RESERVED_KEYWORD = "USED_RESERVED_KEYWORD";

    /**
     * Issue code for syntax error due to misused single quotes.
     */
    public static String SINGLY_QUOTED_STRING = "SINGLE_QUOTED_STRING";

    /**
     * Helper that provides access to the grammar.
     */
    @Inject
    IGrammarAccess grammarAccess;

    /**
     * Set of keywords that otherwise would be valid identifiers. For example, 'reaction' is part of
     * this set, but '{=' is not.
     */
    public Set<String> keywords;

    @Override
    public SyntaxErrorMessage getSyntaxErrorMessage(IParserErrorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
