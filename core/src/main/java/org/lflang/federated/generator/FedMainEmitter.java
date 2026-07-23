package org.lflang.federated.generator;

import java.util.function.Function;
import java.util.stream.Collectors;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.ast.FormattingUtil;
import org.lflang.lf.LfFactory;
import org.lflang.lf.Reactor;

/**
 * Helper class to generate a main reactor.
 *
 * @ingroup Federated
 */
public class FedMainEmitter {

    String generateMainReactor(FederateInstance federate, Reactor originalMainReactor, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate the signature of the main reactor.
     *
     * @param federate The federate.
     * @param originalMainReactor The original main reactor of the original .lf file.
     * @param renderer Used to render EObjects (in String representation).
     */
    private CharSequence generateMainSignature(FederateInstance federate, Reactor originalMainReactor, Function<EObject, String> renderer) {
        var paramList = ASTUtils.allParameters(originalMainReactor).stream().filter(federate::references).map(renderer).collect(Collectors.joining(",", "(", ")"));
        return """
            @_fed_config()
            main reactor %s {
            """.formatted(paramList.equals("()") ? "" : paramList);
    }
}
