package adventuretextui.combatantsmvc.heroesmvc.assassins;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;

public class AssassinsController extends HeroesController {

    public AssassinsController(AssassinsModel model, HeroesView view) {
        // Use the base hero controller with an assassin model.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Print assassin-style text, then attack.
        view.showAssassinAttack();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Print assassin-style text, then prepare special.
        view.showAssassinSpecial();
        super.specialAction();
    }
}

