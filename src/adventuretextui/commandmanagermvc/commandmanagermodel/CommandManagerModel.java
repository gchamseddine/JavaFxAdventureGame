package adventuretextui.commandmanagermvc.commandmanagermodel;

import java.util.HashMap;
import java.util.Map;

public class CommandManagerModel implements mvc.Model {

    private final Map<String, Command> commands = new HashMap<>();

    public CommandManagerModel() {
        // Start empty.
    }

    @Override
    public void run() {
        // Nothing to run.
    }

    public void register(Command command) {
        // Add one command.
        if (command == null) return;
        String name = command.getName();
        if (name == null || name.isBlank()) return;
        commands.put(name.toLowerCase(), command);
    }

    public Command find(String verb) {
        // Get a command by name.
        if (verb == null) return null;
        return commands.get(verb.toLowerCase());
    }
}

