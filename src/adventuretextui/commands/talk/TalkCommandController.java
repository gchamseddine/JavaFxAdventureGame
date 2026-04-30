package adventuretextui.commands.talk;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import oldgame.domain.character.npcs.Creatures;
import oldgame.domain.location.Location;

public class TalkCommandController extends mvc.Controller {

    private final TalkCommandModel model;
    private final TalkCommandView view;

    public TalkCommandController(TalkCommandModel model, TalkCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public TalkCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public TalkCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero) {
        // Lance l'interaction avec un PNJ present dans la salle.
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

        // Le domaine ecrit directement en console (pour l'instant).
        targetNPC.interact(hero.getModel().domainHero());
    }
}

