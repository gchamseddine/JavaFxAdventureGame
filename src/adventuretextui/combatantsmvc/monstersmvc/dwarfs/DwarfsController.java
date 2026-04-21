package adventuretextui.combatantsmvc.monstersmvc.dwarfs;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class DwarfsController extends MonstersController {

    public DwarfsController(DwarfsModel model, MonstersView view) {
        // Use the base monster controller with a dwarf model.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Dwarf attack text.
        view.showDwarfSwingAxe();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Dwarf special text.
        view.showDwarfDefensiveStance();
        super.specialAction();
    }
}

