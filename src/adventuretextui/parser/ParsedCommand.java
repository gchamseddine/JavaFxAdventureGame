package adventuretextui.parser;

public class ParsedCommand {

    private final String verb;
    private final String[] args;

    public ParsedCommand(String verb, String[] args) {
        // Store verb and args.
        this.verb = verb == null ? "" : verb;
        this.args = args == null ? new String[0] : args;
    }

    public String getVerb() {
        // Command word.
        return verb;
    }

    public String[] getArgs() {
        // Command args.
        return args;
    }

    public boolean isEmpty() {
        // True when verb is empty.
        return verb.isBlank();
    }
}

