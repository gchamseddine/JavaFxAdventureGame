package adventuretextui.commands.help;

public class HelpCommandController extends mvc.Controller {

    private final HelpCommandModel model;
    private final HelpCommandView view;

    public HelpCommandController(HelpCommandModel model, HelpCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public HelpCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public HelpCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute() {
        // Print help.
        view.showHelp();
    }
}

