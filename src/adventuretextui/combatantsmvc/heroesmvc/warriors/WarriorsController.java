package adventuretextui.combatantsmvc.heroesmvc.warriors;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;

public class WarriorsController extends HeroesController {

    public WarriorsController(WarriorsModel model, HeroesView view) {
        // Utilise le controller de base avec un modele de guerrier.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Affiche le texte guerrier, puis attaque.
        view.showWarriorAttack();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Affiche le texte guerrier, puis prepare le special.
        view.showWarriorSpecial();
        super.specialAction();
    }
}

