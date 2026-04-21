package adventuretextui.combatantsmvc.heroesmvc.mages;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;

public class MagesController extends HeroesController {

    public MagesController(MagesModel model, HeroesView view) {
        // Use the base hero controller with a mage model.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Print mage-style text, then attack.
        view.showMageAttack();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Print mage-style text, then prepare special.
        view.showMageSpecial();
        super.specialAction();
    }
}

