package adventuretextui.commands.use;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;

public class UseCommandController extends mvc.Controller {

    private final UseCommandModel model;
    private final UseCommandView view;

    public UseCommandController(UseCommandModel model, UseCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public UseCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public UseCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero) {
        // Utilise un objet depuis le sac.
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

