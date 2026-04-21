package adventuretextui.commands.restart;

import adventuretextui.gameenginemvc.gameenginemodel.TextGameEngineModel;

public class RestartCommandController extends mvc.Controller {

    private final RestartCommandModel model;
    private final RestartCommandView view;

    public RestartCommandController(RestartCommandModel model, RestartCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public RestartCommandModel getModel() {
        // Get model.
        return model;
    }

    @Override
    public RestartCommandView getView() {
        // Get view.
        return view;
    }

    public void execute(TextGameEngineModel engineModel) {
        // Signal the main loop to start a new session.
        if (engineModel == null) return;
        view.showRestarting();
        engineModel.requestRestart();
    }
}
