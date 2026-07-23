package org.lflang.federated.validation;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.lflang.MessageReporter;
import org.lflang.ast.ASTUtils;
import org.lflang.lf.Input;
import org.lflang.lf.Instantiation;
import org.lflang.lf.Output;
import org.lflang.lf.Reaction;
import org.lflang.lf.Reactor;
import org.lflang.lf.VarRef;

/**
 * Helper class that is used to validate a federated reactor.
 *
 * @ingroup Federated
 */
public class FedValidator {

    public static void validateFederatedReactor(Reactor reactor, MessageReporter messageReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if this federate contains all the `varRefs`. If not, report an error using `errorReporter`.
     */
    private static void containsAllVarRefs(List<VarRef> varRefs, MessageReporter messageReporter) {
        var referencesFederate = false;
        Instantiation instantiation = null;
        for (VarRef varRef : varRefs) {
            if (instantiation == null) {
                instantiation = varRef.getContainer();
                referencesFederate = true;
            } else if (!varRef.getContainer().equals(instantiation)) {
                messageReporter.at(varRef).error("Mixed triggers and effects from" + " different federates. This is not permitted");
            }
        }
    }
}
