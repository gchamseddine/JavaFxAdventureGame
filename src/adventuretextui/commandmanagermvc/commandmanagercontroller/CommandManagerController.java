package adventuretextui.commandmanagermvc.commandmanagercontroller;

import adventuretextui.commandmanagermvc.commandmanagermodel.Command;
import adventuretextui.commandmanagermvc.commandmanagermodel.CommandManagerModel;
import adventuretextui.commandmanagermvc.commandmanagerview.CommandManagerView;
import adventuretextui.parser.ParsedCommand;

public class CommandManagerController extends mvc.Controller {

    private final CommandManagerModel model;
    private final CommandManagerView view;

    public CommandManagerController(CommandManagerModel model, CommandManagerView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public CommandManagerModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public CommandManagerView getView() {
        // Acces type a la vue.
        return view;
    }

    public void register(Command command) {
        // Enregistre une commande dans le gestionnaire.
        model.register(command);
    }

    public boolean handle(ParsedCommand parsed) {
        // Execute une commande. Renvoie true si on doit quitter.
        if (parsed == null || parsed.isEmpty()) return false;

        Command command = model.find(parsed.getVerb());
        if (command == null) {
            view.showUnknownCommand();
            return false;
        }

        return command.execute(parsed.getArgs());
    }
}

