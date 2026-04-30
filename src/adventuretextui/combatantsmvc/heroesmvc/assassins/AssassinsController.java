package adventuretextui.combatantsmvc.heroesmvc.assassins;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;

public class AssassinsController extends HeroesController {

    public AssassinsController(AssassinsModel model, HeroesView view) {
        // Utilise le controller de base avec un modele d'assassin.
        super(model, view);
    }

    @Override
    public void attack(CombatantModel target) {
        // Affiche le texte assassin, puis attaque.
        view.showAssassinAttack();
        super.attack(target);
    }

    @Override
    public void specialAction() {
        // Affiche le texte assassin, puis prepare le special.
        view.showAssassinSpecial();
        super.specialAction();
    }
}

