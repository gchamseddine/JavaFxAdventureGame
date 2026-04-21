package adventuretextui.combatantsmvc.heroesmvc.warriors;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;

public class WarriorsController extends HeroesController {

    public WarriorsController(WarriorsModel model, HeroesView view) {
        // Use the base hero controller with a warrior model.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Print warrior-style text, then attack.
        view.showWarriorAttack();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Print warrior-style text, then prepare special.
        view.showWarriorSpecial();
        super.specialAction();
    }
}

