package adventuretextui.commands.take;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import oldgame.domain.items.Item;
import oldgame.domain.location.Location;

public class TakeCommandController extends mvc.Controller {

    private final TakeCommandModel model;
    private final TakeCommandView view;

    public TakeCommandController(TakeCommandModel model, TakeCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public TakeCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public TakeCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero) {
        // Ramasse un objet present dans la salle.
        if (hero == null) return;

        String itemName = model.getItemName();
        if (itemName.isBlank()) {
            view.showTakeWhat();
            return;
        }

        Location current = hero.getModel().getCurrentLocation();
        if (current == null) {
            view.showNoItem();
            return;
        }

        Item target = current.getObjects().stream()
                .filter(i -> i.getName().equalsIgnoreCase(itemName))
                .findFirst()
                .orElse(null);

        if (target == null) {
            view.showNoItem();
            return;
        }

        hero.getModel().pickUp(target);
        current.getObjects().remove(target);
        view.showTaken(target.getName());
    }
}

