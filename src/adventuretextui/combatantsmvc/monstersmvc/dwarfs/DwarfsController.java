package adventuretextui.combatantsmvc.monstersmvc.dwarfs;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class DwarfsController extends MonstersController {

    public DwarfsController(DwarfsModel model, MonstersView view) {
        // Utilise le controller de base avec un modele de nain.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Texte d'attaque (nain).
        view.showDwarfSwingAxe();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Texte special (nain).
        view.showDwarfDefensiveStance();
        super.specialAction();
    }
}

