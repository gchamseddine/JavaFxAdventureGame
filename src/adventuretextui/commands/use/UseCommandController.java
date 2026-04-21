package adventuretextui.commands.use;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;

public class UseCommandController extends mvc.Controller {

    private final UseCommandModel model;
    private final UseCommandView view;

    public UseCommandController(UseCommandModel model, UseCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public UseCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public UseCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Use an item from the bag.
        if (hero == null) return;

        String itemName = model.getItemName();
        if (itemName.isBlank()) {
            view.showUseWhat();
            return;
        }

        boolean ok = hero.getModel().useItem(itemName);
        if (!ok) {
            view.showNoItem();
            return;
        }

        view.showUsed(itemName);
    }
}

