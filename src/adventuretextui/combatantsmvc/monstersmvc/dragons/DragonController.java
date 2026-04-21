package adventuretextui.combatantsmvc.monstersmvc.dragons;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class DragonController extends MonstersController {

    public DragonController(DragonModel model, MonstersView view) {
        // Use the base monster controller with a dragon model.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Dragon attack text.
        view.showDragonStrike();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Dragon special text.
        view.showDragonPrepareFire();
        super.specialAction();
    }
}

