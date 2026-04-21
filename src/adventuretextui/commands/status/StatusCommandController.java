package adventuretextui.commands.status;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;

public class StatusCommandController extends mvc.Controller {

    private final StatusCommandModel model;
    private final StatusCommandView view;

    public StatusCommandController(StatusCommandModel model, StatusCommandView view) {
        // Connect the model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public StatusCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public StatusCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Print hero status.
        view.showHeader();
        if (hero != null) hero.render();
    }
}

