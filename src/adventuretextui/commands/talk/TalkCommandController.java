package adventuretextui.commands.talk;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import domain.character.npcs.Creatures;
import domain.location.Location;

public class TalkCommandController extends mvc.Controller {

    private final TalkCommandModel model;
    private final TalkCommandView view;

    public TalkCommandController(TalkCommandModel model, TalkCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public TalkCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public TalkCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Talk to one npc in the room.
        if (hero == null) return;

        String targetName = model.getTargetName();
        if (targetName.isBlank()) {
            view.showTalkToWhom();
            return;
        }

        Location current = hero.getModel().getCurrentLocation();
        if (current == null) {
            view.showNoOne(targetName);
            return;
        }

        Creatures targetNPC = current.getNPCs().stream()
                .filter(npc -> npc.getName().equalsIgnoreCase(targetName))
                .findFirst()
                .orElse(null);

        if (targetNPC == null) {
            view.showNoOne(targetName);
            return;
        }

        // Domain interaction may print; later you can wrap it the same way.
        targetNPC.interact(hero.getModel().domainHero());
    }
}

