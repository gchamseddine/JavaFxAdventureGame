package adventuretextui.commands.bag;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;

public class BagCommandController extends mvc.Controller {

    private final BagCommandModel model;
    private final BagCommandView view;

    public BagCommandController(BagCommandModel model, BagCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public BagCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public BagCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero) {
        // Affiche le contenu du sac.
        if (hero == null) return;
        view.showHeader();
        hero.renderBag();
    }
}

