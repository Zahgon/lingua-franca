package org.lflang.analyses.uclid;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.lflang.MessageReporter;
import org.lflang.analyses.statespace.StateInfo;
import org.lflang.analyses.statespace.Tag;
import org.lflang.generator.GeneratorCommandFactory;
import org.lflang.util.LFCommand;

/**
 * (EXPERIMENTAL) Runner for Uclid5 models.
 */
public class UclidRunner {

    /**
     * A factory for compiler commands.
     */
    GeneratorCommandFactory commandFactory;

    /**
     * A UclidGenerator instance
     */
    UclidGenerator generator;

    MessageReporter reporter;

    // Constructor
    public UclidRunner(UclidGenerator generator) {
        this.generator = generator;
        this.reporter = generator.context.getErrorReporter();
        this.commandFactory = new GeneratorCommandFactory(generator.context.getErrorReporter(), generator.context.getFileConfig());
    }

    public StateInfo parseStateInfo(String smtStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
