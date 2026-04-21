package adventuretextui.combatantsmvc.monstersmvc.trolls;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class TrollsController extends MonstersController {

    public TrollsController(TrollsModel model, MonstersView view) {
        // Use the base monster controller with a troll model.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Troll attack text.
        view.showTrollSwing();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Troll special text.
        view.showTrollAngry();
        super.specialAction();
    }
}

