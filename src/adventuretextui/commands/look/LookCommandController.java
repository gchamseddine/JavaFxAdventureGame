package adventuretextui.commands.look;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import oldgame.domain.location.Location;

public class LookCommandController extends mvc.Controller {

    private final LookCommandModel model;
    private final LookCommandView view;

    public LookCommandController(LookCommandModel model, LookCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public LookCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public LookCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero) {
        // Affiche tout ce qu'il y a dans la salle actuelle.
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

