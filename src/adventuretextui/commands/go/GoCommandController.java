package adventuretextui.commands.go;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import domain.location.Location;

public class GoCommandController extends mvc.Controller {

    private final GoCommandModel model;
    private final GoCommandView view;

    public GoCommandController(GoCommandModel model, GoCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public GoCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public GoCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Move in a direction.
        if (hero == null) return;

        String dir = model.getDirection();
        if (dir.isBlank()) {
            view.showGoWhere();
            return;
        }

        Location loc = hero.getModel().getCurrentLocation();
        if (loc == null) {
            view.showNoRoom();
            return;
        }

        var exit = loc.getExit(dir);
        if (exit == null) {
            view.showNoExit(dir);
            return;
        }

        boolean ok = hero.tryMove(exit);
        if (!ok) return;

        Location newLoc = hero.getModel().getCurrentLocation();
        view.showMoved(newLoc == null ? "None" : newLoc.getName());
        hero.render();
    }
}

