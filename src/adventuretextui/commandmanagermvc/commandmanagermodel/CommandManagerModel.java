package adventuretextui.commandmanagermvc.commandmanagermodel;

import java.util.HashMap;
import java.util.Map;

public class CommandManagerModel implements mvc.Model {

    private final Map<String, Command> commands = new HashMap<>();

    public CommandManagerModel() {
        // Demarre vide.
    }

    @Override
    public void run() {
        // Rien a lancer.
    }

    public void register(Command command) {
        // Ajoute une commande.
        if (command == null) return;
        String name = command.getName();
        if (name == null || name.isBlank()) return;
        commands.put(name.toLowerCase(), command);
    }

    public Command find(String verb) {
        // Recupere une commande par nom.
        if (verb == null) return null;
        return commands.get(verb.toLowerCase());
    }
}

