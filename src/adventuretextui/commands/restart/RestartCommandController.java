package adventuretextui.commands.restart;

import adventuretextui.gameenginemvc.gameenginemodel.TextGameEngineModel;

public class RestartCommandController extends mvc.Controller {

    private final RestartCommandModel model;
    private final RestartCommandView view;

    public RestartCommandController(RestartCommandModel model, RestartCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public RestartCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public RestartCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(TextGameEngineModel engineModel) {
        // On dit a la boucle principale qu'il faut relancer une session.
        if (engineModel == null) return;
        view.showRestarting();
        engineModel.requestRestart();
    }
}
