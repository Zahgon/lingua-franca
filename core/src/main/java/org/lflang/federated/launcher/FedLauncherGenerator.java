package org.lflang.federated.launcher;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.lflang.MessageReporter;
import org.lflang.federated.generator.FederateInstance;
import org.lflang.federated.generator.FederationFileConfig;
import org.lflang.target.TargetConfig;
import org.lflang.target.property.AuthProperty;
import org.lflang.target.property.ClockSyncModeProperty;
import org.lflang.target.property.ClockSyncOptionsProperty;
import org.lflang.target.property.DNETProperty;
import org.lflang.target.property.TracingProperty;
import org.lflang.target.property.type.ClockSyncModeType.ClockSyncMode;

/**
 * Utility class that can be used to create a launcher for federated LF programs.
 *
 * @author Edward A. Lee
 * @author Soroush Bateni
 * @ingroup Federated
 */
public class FedLauncherGenerator {

    protected TargetConfig targetConfig;

    protected FederationFileConfig fileConfig;

    protected MessageReporter messageReporter;

    private static final String ANSI_INFO = "\033[36m";

    private static final String ANSI_ERROR = "\033[31m";

    private static final String ANSI_RESET = "\033[0m";

    private static final String TMUX_TITLE_BG_COLOR = "colour25";

    /**
     * @param targetConfig The current target configuration.
     * @param fileConfig The current file configuration.
     * @param messageReporter A error reporter for reporting any errors or warnings during the code
     *     generation
     */
    public FedLauncherGenerator(TargetConfig targetConfig, FederationFileConfig fileConfig, MessageReporter messageReporter) {
        this.targetConfig = targetConfig;
        this.fileConfig = fileConfig;
        this.messageReporter = messageReporter;
    }

    public void doGenerate(List<FederateInstance> federates, RtiConfig rtiConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getSetupCode() {
        return String.join("\n", "#!/bin/bash -l", "# Launcher for federated " + fileConfig.name + ".lf Lingua Franca program.", "# Uncomment to specify to behave as close as possible to the POSIX standard.", "# set -o posix", "", "# Enable job control", "set -m", "shopt -s huponexit", "", "# Parse launcher arguments.", "LOG_TO_FILE=false", "USE_TMUX=false", "SLEEP_TIME=1", "SLEEP_TIME_SET=false", "REMAINING_ARGS=()", "NEXT_IS_SLEEP=false", "for arg in \"$@\"; do", "    if [ \"$NEXT_IS_SLEEP\" = true ]; then", "        SLEEP_TIME=\"$arg\"", "        SLEEP_TIME_SET=true", "        NEXT_IS_SLEEP=false", "    elif [ \"$arg\" = \"--help\" ] || [ \"$arg\" = \"-h\" ]; then", "        echo \"Usage: $0 [-l] [-x|--tmux] [-s|--sleep N] [-h|--help]" + " [FEDERATE_ARGS...]\"", "        echo \"\"", "        echo \"Launcher options:\"", "        echo \"  -l              Log federate output to files instead of stdout\"", "        echo \"  -x, --tmux      Launch federates and RTI in a tmux session\"", "        echo \"  -s, --sleep N   Seconds to sleep after launching RTI (default: 1," + " tmux: 2)\"", "        echo \"  -h, --help      Show this help message\"", "        echo \"\"", "        echo \"All other arguments are forwarded to each federate.\"", "        echo \"For available federate parameters, run a federate binary with --help.\"", "        exit 0", "    elif [ \"$arg\" = \"-l\" ]; then", "        LOG_TO_FILE=true", "    elif [ \"$arg\" = \"--tmux\" ] || [ \"$arg\" = \"-x\" ]; then", "        USE_TMUX=true", "    elif [ \"$arg\" = \"--sleep\" ] || [ \"$arg\" = \"-s\" ]; then", "        NEXT_IS_SLEEP=true", "    else", "        REMAINING_ARGS+=(\"$arg\")", "    fi", "done", "", "# Set a trap to kill all background jobs on error or control-C", "# Use two distinct traps so we can see which signal causes this.", "cleanup() {", "    if [ \"$EXITED_SUCCESSFULLY\" = true ] ; then", "        exit 0", "    else", "        printf \"Killing federate %s.\\n\" ${pids[*]}", "        # The || true clause means this is not an error if kill fails.", "        kill ${pids[@]} || true", "        printf \"#### Killing RTI %s.\\n\" ${RTI}", "        kill ${RTI} || true", "        exit 1", "    fi", "}", "", "trap 'cleanup; exit' EXIT", "", "# Create a random 48-byte text ID for this federation.", "# The likelihood of two federations having the same ID is 1/16,777,216 (1/2^24).", "FEDERATION_ID=`openssl rand -hex 24`", "echo \"" + ANSI_INFO + "Federation " + fileConfig.name + " with Federation ID '$FEDERATION_ID'." + ANSI_RESET + "\"");
    }

    private String getDistHeader() {
        return String.join("\n", "#!/bin/bash", "# Distributor for federated " + fileConfig.name + ".lf Lingua Franca program.", "# Uncomment to specify to behave as close as possible to the POSIX standard.", "# set -o posix");
    }

    private String getRtiCommand(String rtiBinPath, List<FederateInstance> federates, boolean isRemote) {
        List<String> commands = new ArrayList<>();
        if (isRemote) {
            commands.add(rtiBinPath + " -i '${FEDERATION_ID}' \\");
        } else {
            commands.add(rtiBinPath + " -i ${FEDERATION_ID} \\");
        }
        if (targetConfig.getOrDefault(AuthProperty.INSTANCE)) {
            commands.add("                        -a \\");
        }
        if (targetConfig.getOrDefault(TracingProperty.INSTANCE).isEnabled()) {
            commands.add("                        -t \\");
        }
        if (!targetConfig.getOrDefault(DNETProperty.INSTANCE)) {
            commands.add("                        -d \\");
        }
        commands.addAll(List.of("                        -n " + federates.size() + " \\", "                        -c " + targetConfig.getOrDefault(ClockSyncModeProperty.INSTANCE).toString() + " \\"));
        if (targetConfig.getOrDefault(ClockSyncModeProperty.INSTANCE).equals(ClockSyncMode.ON)) {
            commands.add("period " + targetConfig.getOrDefault(ClockSyncOptionsProperty.INSTANCE).period.toNanoSeconds() + " \\");
        }
        if (targetConfig.getOrDefault(ClockSyncModeProperty.INSTANCE).equals(ClockSyncMode.ON) || targetConfig.getOrDefault(ClockSyncModeProperty.INSTANCE).equals(ClockSyncMode.INIT)) {
            commands.add("exchanges-per-interval " + targetConfig.getOrDefault(ClockSyncOptionsProperty.INSTANCE).trials + " \\");
        }
        return String.join("\n", commands);
    }

    private String getLaunchCode(String rtiLaunchCode) {
        String launchCodeWithLogging = String.join(" ", rtiLaunchCode, ">& RTI.log &");
        String launchCodeWithoutLogging = String.join(" ", rtiLaunchCode, "&");
        return String.join("\n", "echo \"" + ANSI_INFO + "#### Launching the runtime infrastructure (RTI)." + ANSI_RESET + "\"", "# The RTI is started first to allow proper boot-up", "# before federates will try to connect.", "# The RTI will be brought back to foreground", "# to be responsive to user inputs after all federates", "# are launched.", "if [ \"$LOG_TO_FILE\" = true ]; then", launchCodeWithLogging, "else", launchCodeWithoutLogging, "fi", "# Store the PID of the RTI", "RTI=$!", "# Wait for the RTI to boot up before", "# starting federates (this could be done by waiting for a specific output", "# from the RTI, but here we use sleep)", "sleep $SLEEP_TIME");
    }

    private String getRemoteLaunchCode(Object host, Object target, String logFileName, String rtiLaunchString) {
        return String.join("\n", "echo \"" + ANSI_INFO + "#### Launching the runtime infrastructure (RTI) on remote host " + host + "." + ANSI_RESET + "\"", "# FIXME: Killing this ssh does not kill the remote process.", "# A double -t -t option to ssh forces creation of a virtual terminal, which", "# fixes the problem, but then the ssh command does not execute. The remote", "# federate does not start!", "ssh " + target + " 'mkdir -p log; \\", "    echo \"" + ANSI_INFO + "-------------- Federation ID: \"${FEDERATION_ID}\"" + ANSI_RESET + "\" >> " + logFileName + "; \\", "    date >> " + logFileName + "; \\", "    echo \"" + ANSI_INFO + "Executing RTI: " + rtiLaunchString + "\n" + ANSI_RESET + "\" 2>&1 | tee -a " + logFileName + "; \\", "    # First, check if the RTI is on the PATH", "    if ! command -v RTI &> /dev/null", "    then", "        echo \"" + ANSI_ERROR + "RTI could not be found." + ANSI_RESET + "\"", "        echo \"" + ANSI_ERROR + "The source code can be found in org.lflang/src/lib/core/federated/RTI" + ANSI_RESET + "\"", "        exit 1", "    fi", "    " + rtiLaunchString + " 2>&1 | tee -a " + logFileName + "' &", "# Store the PID of the channel to RTI", "RTI=$!", "# Wait for the RTI to boot up before", "# starting federates (this could be done by waiting for a specific output", "# from the RTI, but here we use sleep)", "sleep 5");
    }

    /**
     * Return the shell commands that copy the generated source files for the specified federate onto
     * the remote host and compiles them on that host. When the shell script is executed on the local
     * machine, the source files will be put in `remoteBase/programName/federateName`. Also, a
     * `build.sh` script will be put in `remoteBase/programName/bin`. This script will be executed,
     * and its output will be put into a log file in `remoteBase/programName/log`.
     *
     * @param remoteBase The root directory on the remote machine.
     * @param federate The federate to distribute.
     */
    private String getDistCode(Path remoteBase, String name, String user, String host) {
        String binDirectory = "~/" + remoteBase + "/" + fileConfig.name + "/bin";
        String logDirectory = "~/" + remoteBase + "/" + fileConfig.name + "/log";
        String remoteBuildLogFileName = logDirectory + "/build.log";
        String buildShellFileName = "build_" + name + ".sh";
        String tarFileName = name + ".tar.gz";
        return String.join("\n", "echo \"" + ANSI_INFO + "------ Making directory " + remoteBase + " and subdirectories federate_name, bin, and log on host " + getUserHost(user, host) + ANSI_RESET + "\"", "ssh " + getUserHost(user, host) + " '\\", "    mkdir -p " + binDirectory + " " + logDirectory + "; \\", "    echo \"------Build of " + fileConfig.name + " " + name + "\" >> " + remoteBuildLogFileName + "; \\", "    date >> " + remoteBuildLogFileName + ";", "'", "pushd " + fileConfig.getSrcGenPath() + " > /dev/null", "echo \"" + ANSI_INFO + "**** Bundling source files into " + tarFileName + ANSI_RESET + "\"", "tar -czf " + tarFileName + " --exclude build " + name, "echo \"" + ANSI_INFO + "**** Copying tarfile to host " + getUserHost(user, host) + ANSI_RESET + "\"", "scp -r " + tarFileName + " " + getUserHost(user, host) + ":" + remoteBase + "/" + fileConfig.name + "/" + tarFileName, "rm " + tarFileName, "ssh " + getUserHost(user, host) + " '\\", "    cd ~/" + remoteBase + "/" + fileConfig.name + "; \\", "    tar -xzf " + tarFileName + "; \\", "    rm " + tarFileName + ";", "'", "popd > /dev/null", "echo \"" + ANSI_INFO + "**** Generating and executing compile.sh on host " + getUserHost(user, host) + ANSI_RESET + "\"", "ssh " + getUserHost(user, host) + " '" + "cd " + remoteBase + "/" + fileConfig.name + "/bin; " + "rm -rf " + buildShellFileName + "; " + // -l option ensures that the script runs as a login shell, getting PATh, etc.
        "echo \"#!/bin/bash -l\" >> " + buildShellFileName + "; " + "chmod +x " + buildShellFileName + "; " + "echo \"# Build commands for " + fileConfig.name + " " + name + "\" >> " + buildShellFileName + "; " + "echo \"cd ~/" + remoteBase + "/" + fileConfig.name + "/" + name + "\" >> " + buildShellFileName + "; " + // The >> syntax appends stdout to a file. The 2>&1 appends stderr to the same file. tee
        // sens to stdout and file.
        "echo \"rm -rf build && mkdir -p build && cd build && cmake .. && make 2>&1 | tee -a " + remoteBuildLogFileName + "\" >> " + buildShellFileName + "; " + "echo \"mv " + name + " " + binDirectory + "\" >>  " + buildShellFileName + "; " + binDirectory + "/" + buildShellFileName + "'");
    }

    private String getUserHost(Object user, Object host) {
        if (user == null) {
            return host.toString();
        }
        return user + "@" + host;
    }

    /**
     * Return shell script code that launches the federate and captures its output to a log file.
     *
     * @param remoteBase The root directory on the remote machine.
     * @param federate The federate to distribute.
     * @param federateIndex The index of the federate in the order of launch.
     */
    private String getFedRemoteLaunchCode(Path remoteBase, FederateInstance federate, int federateIndex) {
        String logDirectory = "~/" + remoteBase + "/" + fileConfig.name + "/log";
        String runLogFileName = logDirectory + "/" + federate.name + ".log";
        String binDirectory = "~/" + remoteBase + "/" + fileConfig.name + "/bin";
        String executeCommand = binDirectory + "/" + federate.name + " -i '$FEDERATION_ID'";
        return String.join("\n", "echo \"" + ANSI_INFO + "#### Launching the federate " + federate.name + " on host " + getUserHost(federate.user, federate.host) + ANSI_RESET + "\"", "# FIXME: Killing this ssh does not kill the remote process.", "# A double -t -t option to ssh forces creation of a virtual terminal, which", "# fixes the problem, but then the ssh command does not execute. The remote", "# federate does not start!", "ssh " + getUserHost(federate.user, federate.host) + " '", "    cd " + remoteBase + "; \\", "    echo \"Executing: " + executeCommand + "\" 2>&1 | tee -a " + runLogFileName + "; ", "    " + executeCommand + " 2>&1 | tee -a " + runLogFileName + "' &", "pids[" + federateIndex + "]=$!");
    }

    private String getFedLocalLaunchCode(FederateInstance federate, String executeCommand, int federateIndex) {
        return String.join("\n", "echo \"" + ANSI_INFO + "#### Launching the federate " + federate.name + "." + ANSI_RESET + "\"", "if [ \"$LOG_TO_FILE\" = true ]; then", "    " + executeCommand + " \"${REMAINING_ARGS[@]}\" >& " + federate.name + ".log &", "else", "    " + executeCommand + " \"${REMAINING_ARGS[@]}\" &", "fi", "pids[" + federateIndex + "]=$!");
    }

    /**
     * Return the RTI launch command as a single line (no line-continuation backslashes). This is used
     * in the tmux launch code where the command is sent as keystrokes to a tmux pane.
     */
    private String getRtiCommandOneLine(String rtiBinPath, List<FederateInstance> federates) {
        return getRtiCommand(rtiBinPath, federates, false).replaceAll(" \\\\\\n\\s*", " ").replaceAll(" \\\\\\s*$", "");
    }

    /**
     * Return shell script code that launches the federation in a tmux session when the USE_TMUX
     * variable is set. The RTI gets a narrow pane at the top of the window, and the federates are
     * arranged in a tiled grid below it. The block is wrapped in an {@code if} conditional so that
     * the non-tmux code path is skipped when tmux mode is active.
     */
    private String getTmuxLaunchCode(List<FederateInstance> federates, RtiConfig rtiConfig) {
        String host = rtiConfig.getHost();
        boolean rtiIsLocal = host.equals("localhost") || host.equals("0.0.0.0");
        int numFeds = federates.size();
        String rtiCmd;
        if (rtiIsLocal) {
            rtiCmd = getRtiCommandOneLine(fileConfig.getRtiBinPath().toString(), federates);
        } else {
            String target = (rtiConfig.getUser() != null) ? rtiConfig.getUser() + "@" + host : host;
            rtiCmd = "ssh " + target + " '" + getRtiCommandOneLine(rtiConfig.getRtiBinPath(fileConfig), federates) + "'";
        }
        List<String> lines = new ArrayList<>();
        lines.add("if [ \"$USE_TMUX\" = true ]; then");
        // Check that tmux is installed.
        lines.add("    if ! command -v tmux &> /dev/null; then");
        lines.add("        echo \"tmux is not installed. Install it using one of the following:\"");
        lines.add("        echo \"  macOS:          brew install tmux\"");
        lines.add("        echo \"  Ubuntu/Debian:  sudo apt-get install tmux\"");
        lines.add("        echo \"  Fedora:         sudo dnf install tmux\"");
        lines.add("        echo \"  Arch Linux:     sudo pacman -S tmux\"");
        lines.add("        exit 1");
        lines.add("    fi");
        lines.add("");
        lines.add("    if [ \"$SLEEP_TIME_SET\" = false ]; then SLEEP_TIME=2; fi");
        lines.add("");
        // Create a tmux session with a name derived from the program and federation ID.
        lines.add("    SESSION_NAME=\"" + fileConfig.name + "_${FEDERATION_ID:0:8}\"");
        lines.add("    tmux kill-session -t \"$SESSION_NAME\" 2>/dev/null || true");
        lines.add("");
        // Create tmux session. The initial pane will become the first federate.
        lines.add("    FED_PANE_0=$(tmux new-session -d -s \"$SESSION_NAME\" -P -F '#{pane_id}')");
        // Arrange federate panes in a grid: up to 3 columns per row.
        int maxCols = 3;
        int rows = (numFeds + maxCols - 1) / maxCols;
        // Split into rows (horizontal bands of equal height).
        if (rows > 1) {
            lines.add("    ROW_TARGET=$FED_PANE_0");
            for (int r = 0; r < rows - 1; r++) {
                int pct = (int) Math.round(100.0 * (rows - r - 1) / (rows - r));
                lines.add("    ROW_" + r + "=$ROW_TARGET");
                lines.add("    ROW_TARGET=$(tmux split-window -v -l " + pct + "% -t \"$ROW_TARGET\" -P -F '#{pane_id}')");
            }
            lines.add("    ROW_" + (rows - 1) + "=$ROW_TARGET");
        } else {
            lines.add("    ROW_0=$FED_PANE_0");
        }
        // Split each row into equally-sized columns.
        for (int r = 0; r < rows; r++) {
            int fedStart = r * maxCols;
            int colsInRow = Math.min(numFeds - fedStart, maxCols);
            if (colsInRow == 1) {
                lines.add("    FED_PANE_" + fedStart + "=$ROW_" + r);
            } else {
                lines.add("    COL_TARGET=$ROW_" + r);
                for (int c = 0; c < colsInRow - 1; c++) {
                    int pct = (int) Math.round(100.0 * (colsInRow - c - 1) / (colsInRow - c));
                    lines.add("    FED_PANE_" + (fedStart + c) + "=$COL_TARGET");
                    lines.add("    COL_TARGET=$(tmux split-window -h -l " + pct + "% -t \"$COL_TARGET\" -P -F '#{pane_id}')");
                }
                lines.add("    FED_PANE_" + (fedStart + colsInRow - 1) + "=$COL_TARGET");
            }
        }
        lines.add("");
        // Create a narrow full-width RTI pane at the very top of the window.
        lines.add("    RTI_PANE=$(tmux split-window -f -v -b -l 5 -t \"$SESSION_NAME:0\"" + " -P -F '#{pane_id}')");
        lines.add("");
        // Style pane title bars with a blue background and white text.
        lines.add("    tmux set-option -t \"$SESSION_NAME\" pane-border-status top");
        lines.add("    tmux set-option -t \"$SESSION_NAME\" pane-border-format \" #{pane_title} \"");
        lines.add("    tmux set-option -t \"$SESSION_NAME\" pane-border-style" + " 'fg=white,bg=" + TMUX_TITLE_BG_COLOR + "'");
        lines.add("    tmux set-option -t \"$SESSION_NAME\" pane-active-border-style" + " 'fg=white,bg=" + TMUX_TITLE_BG_COLOR + ",bold'");
        lines.add("    tmux set-option -t \"$SESSION_NAME\" status off");
        lines.add("    tmux set-option -t \"$SESSION_NAME\" mouse on");
        lines.add("");
        // Assign pane titles. The RTI title doubles as an instruction banner.
        lines.add("    tmux select-pane -t \"$RTI_PANE\" -T" + " \"RTI — Ctrl+C to stop | Ctrl+B d to detach and kill\"");
        for (int i = 0; i < numFeds; i++) {
            lines.add("    tmux select-pane -t \"$FED_PANE_" + i + "\" -T \"" + federates.get(i).name + "\"");
        }
        lines.add("");
        // Launch the RTI and federates. Each federate command sleeps briefly
        // to give the RTI time to start listening before federates connect.
        lines.add("    tmux send-keys -t \"$RTI_PANE\" \"" + rtiCmd + "\" C-m");
        for (int i = 0; i < numFeds; i++) {
            FederateInstance fed = federates.get(i);
            String fedCmd;
            if (fed.isRemote) {
                String fedTarget = getUserHost(fed.user, fed.host);
                String binDir = "~/" + rtiConfig.getDirectory() + "/" + fileConfig.name + "/bin";
                fedCmd = "sleep $SLEEP_TIME && ssh " + fedTarget + " 'cd ~/" + rtiConfig.getDirectory() + "/" + fileConfig.name + " && " + binDir + "/" + fed.name + " -i $FEDERATION_ID'";
            } else {
                var buildConfig = getBuildConfig(fed, fileConfig, messageReporter);
                fedCmd = "sleep $SLEEP_TIME && " + buildConfig.localExecuteCommand() + " ${REMAINING_ARGS[*]}";
            }
            lines.add("    tmux send-keys -t \"$FED_PANE_" + i + "\" \"" + fedCmd + "\" C-m");
        }
        lines.add("");
        // Focus the RTI pane and attach to the session.
        lines.add("    tmux select-pane -t \"$RTI_PANE\"");
        lines.add("    tmux attach-session -t \"$SESSION_NAME\"");
        lines.add("    tmux kill-session -t \"$SESSION_NAME\" 2>/dev/null || true");
        lines.add("    EXITED_SUCCESSFULLY=true");
        lines.add("    exit 0");
        lines.add("fi");
        return String.join("\n", lines);
    }

    /**
     * Create a build configuration of the appropriate target.
     *
     * @param federate The federate to which the build configuration applies.
     * @param fileConfig The file configuration of the federation to which the federate belongs.
     */
    private BuildConfig getBuildConfig(FederateInstance federate, FederationFileConfig fileConfig, MessageReporter messageReporter) {
        return switch(federate.targetConfig.target) {
            case C, CCPP ->
                new CBuildConfig(federate, fileConfig, messageReporter);
            case Python ->
                new PyBuildConfig(federate, fileConfig, messageReporter);
            case TS ->
                new TsBuildConfig(federate, fileConfig, messageReporter);
            case CPP, Rust, UC ->
                throw new UnsupportedOperationException();
        };
    }
}
