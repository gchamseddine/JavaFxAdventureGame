package adventuretextui.commands.bag;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;

public class BagCommandController extends mvc.Controller {

    private final BagCommandModel model;
    private final BagCommandView view;

    public BagCommandController(BagCommandModel model, BagCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public BagCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public BagCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Show bag contents.
        if (hero == null) return;
        view.showHeader();
        hero.renderBag();
    }
}

