package adventuretextui.commands.status;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;

public class StatusCommandController extends mvc.Controller {

    private final StatusCommandModel model;
    private final StatusCommandView view;

    public StatusCommandController(StatusCommandModel model, StatusCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public StatusCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public StatusCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero) {
        // Affiche l'etat du heros.
        view.showHeader();
        if (hero != null) hero.render();
    }
}

