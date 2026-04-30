package adventuretextui.combatantsmvc.monstersmvc.trolls;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class TrollsController extends MonstersController {

    public TrollsController(TrollsModel model, MonstersView view) {
        // Utilise le controller de base avec un modele de troll.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Texte d'attaque (troll).
        view.showTrollSwing();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Texte special (troll).
        view.showTrollAngry();
        super.specialAction();
    }
}

