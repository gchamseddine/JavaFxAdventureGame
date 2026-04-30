package adventuretextui.combatantsmvc.monstersmvc.dragons;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class DragonController extends MonstersController {

    public DragonController(DragonModel model, MonstersView view) {
        // Utilise le controller de base avec un modele de dragon.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Texte d'attaque (dragon).
        view.showDragonStrike();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Texte special (dragon).
        view.showDragonPrepareFire();
        super.specialAction();
    }
}

