package adventuretextui.combatantsmvc.heroesmvc.assassins;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import oldgame.domain.character.combatants.heroes.Assassins;

public class AssassinsModel extends HeroesModel {

    private final Assassins assassin;

    public AssassinsModel(Assassins assassin) {
        // Garde un lien type vers l'assassin du domaine.
        super(assassin);
        this.assassin = assassin;
    }

    @Override
    public void attack(CombatantModel target) {
        // Coup normal, ou backstab si le special est pret.
        if (target == null || !target.isAlive()) return;

        if (assassin.isSpecialReady()) {
            useBackstab(target);
            assassin.setSpecialReady(false);
            return;
        }

        if (!spendResource(8)) return;

        int damage = assassin.getTotalAttack() + 4;
        dealDamage(target, damage);
    }

    @Override
    public void specialAction() {
        // Prepare le prochain coup.
        if (!spendResource(12)) return;
        assassin.setSpecialReady(true);
    }

    public void useBackstab(CombatantModel target) {
        // Gros coup quand le special est pret.
        if (target == null || !target.isAlive()) return;
        int damage = (assassin.getTotalAttack() + 10) * 2;
        dealDamage(target, damage);
    }

    @Override
    public boolean spendResource(int amount) {
        // Depense de l'energie si possible.
        if (amount <= 0) return true;
        if (assassin.getCurrentResource() < amount) return false;
        assassin.setCurrentResource(assassin.getCurrentResource() - amount);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        // Ajoute de l'energie sans depasser le max.
        if (amount <= 0) return;
        int newValue = Math.min(assassin.getCurrentResource() + amount, assassin.getMaxResource());
        assassin.setCurrentResource(newValue);
    }

    @Override
    public int getRegenRate() {
        // Regen rapide.
        return 5;
    }
}

