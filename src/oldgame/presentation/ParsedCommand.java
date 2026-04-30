package oldgame.presentation;


//Cette classe sert à représenter une commande analysée par le parser.
//Elle sépare la commande principale et ses arguments
//facilitant ainsi la communication entre la couche de présentation et le moteur du jeu.

public class ParsedCommand {
    private final String command;
    private final String[] args;

    //Constructeur : initialise la commande et ses arguments
    public ParsedCommand(String command, String[] args) {
        this.command = command;
        this.args = args;
    }

    public String getCommand() {
        return command;
    }

    public String[] getArgs() {
        return args;
    }
    
    public boolean isEmpty() {
        return command == null || command.isEmpty();
    }
}
