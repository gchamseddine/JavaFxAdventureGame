package adventuretextui.commandmanagermvc.commandmanagercontroller;

import adventuretextui.commandmanagermvc.commandmanagermodel.Command;
import adventuretextui.commandmanagermvc.commandmanagermodel.CommandManagerModel;
import adventuretextui.commandmanagermvc.commandmanagerview.CommandManagerView;
import adventuretextui.parser.ParsedCommand;

public class CommandManagerController extends mvc.Controller {

    private final CommandManagerModel model;
    private final CommandManagerView view;

    public CommandManagerController(CommandManagerModel model, CommandManagerView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public CommandManagerModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public CommandManagerView getView() {
        // Get the view.
        return view;
    }

    public void register(Command command) {
        // Register a command.
        model.register(command);
    }

    public boolean handle(ParsedCommand parsed) {
        // Run a command. Return true to quit.
        if (parsed == null || parsed.isEmpty()) return false;

        Command command = model.find(parsed.getVerb());
        if (command == null) {
            view.showUnknownCommand();
            return false;
        }

        return command.execute(parsed.getArgs());
    }
}

