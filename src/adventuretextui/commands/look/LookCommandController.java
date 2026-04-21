package adventuretextui.commands.look;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import domain.location.Location;

public class LookCommandController extends mvc.Controller {

    private final LookCommandModel model;
    private final LookCommandView view;

    public LookCommandController(LookCommandModel model, LookCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public LookCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public LookCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Print what is in the current room.
        if (hero == null) return;
        Location current = hero.getModel().getCurrentLocation();
        if (current == null) return;

        view.showLocation(current);
        view.showExits(current.getExits());
        view.showItems(current.getObjects());
        view.showMonsters(current.getMonsters());
        view.showNPCs(current.getNPCs());
    }
}

