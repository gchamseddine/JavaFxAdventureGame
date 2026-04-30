package adventuretextui.combatantsmvc.heroesmvc.mages;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;

public class MagesController extends HeroesController {

    public MagesController(MagesModel model, HeroesView view) {
        // Utilise le controller de base avec un modele de mage.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Affiche le texte mage, puis attaque.
        view.showMageAttack();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Affiche le texte mage, puis prepare le special.
        view.showMageSpecial();
        super.specialAction();
    }
}

