package adventuretextui.commands.help;

public class HelpCommandController extends mvc.Controller {

    private final HelpCommandModel model;
    private final HelpCommandView view;

    public HelpCommandController(HelpCommandModel model, HelpCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public HelpCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public HelpCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute() {
        // Affiche l'aide.
        view.showHelp();
    }
}

