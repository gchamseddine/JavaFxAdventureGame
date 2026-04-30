package adventuretextui.parser;

public class ParsedCommand {

    private final String verb;
    private final String[] args;

    public ParsedCommand(String verb, String[] args) {
        // Stocke le verbe et les arguments.
        this.verb = verb == null ? "" : verb;
        this.args = args == null ? new String[0] : args;
    }

    public String getVerb() {
        // Mot de la commande.
        return verb;
    }

    public String[] getArgs() {
        // Arguments de la commande.
        return args;
    }

    public boolean isEmpty() {
        // Vrai si le verbe est vide.
        return verb.isBlank();
    }
}

