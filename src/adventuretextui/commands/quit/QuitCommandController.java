package adventuretextui.commands.quit;

public class QuitCommandController extends mvc.Controller {

    private final QuitCommandModel model;
    private final QuitCommandView view;

    public QuitCommandController(QuitCommandModel model, QuitCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public QuitCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public QuitCommandView getView() {
        // Get the view.
        return view;
    }

    public boolean execute() {
        // Print bye and return stop flag.
        view.showBye();
        return true;
    }
}

