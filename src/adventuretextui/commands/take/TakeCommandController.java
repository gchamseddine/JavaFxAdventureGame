package adventuretextui.commands.take;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import domain.items.Item;
import domain.location.Location;

public class TakeCommandController extends mvc.Controller {

    private final TakeCommandModel model;
    private final TakeCommandView view;

    public TakeCommandController(TakeCommandModel model, TakeCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public TakeCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public TakeCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Pick up an item from the room.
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

