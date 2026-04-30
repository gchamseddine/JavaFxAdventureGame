package adventuretextui.combatantsmvc.heroesmvc.warriors;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import oldgame.domain.character.combatants.heroes.Warriors;

public class WarriorsModel extends HeroesModel {

    private final Warriors warrior;

    public WarriorsModel(Warriors warrior) {
        // Garde un lien type vers le guerrier du domaine.
        super(warrior);
        this.warrior = warrior;
    }

    @Override
    public void attack(CombatantModel target) {
        // Coup normal, ou rage strike si le special est pret.
        if (target == null || !target.isAlive()) return;

        if (warrior.isSpecialReady()) {
            useRageStrike(target);
            warrior.setSpecialReady(false);
            return;
        }

        if (!spendResource(10)) return;

        int damage = warrior.getTotalAttack() + 5;
        dealDamage(target, damage);
    }

    @Override
    public void specialAction() {
        // Prepare le prochain coup.
        if (!spendResource(15)) return;
        warrior.setSpecialReady(true);
    }

    private void useRageStrike(CombatantModel target) {
        // Gros coup quand le special est pret.
        if (target == null || !target.isAlive()) return;
        int damage = (warrior.getTotalAttack() + 10) * 2;
        dealDamage(target, damage);
    }

    @Override
    public boolean spendResource(int amount) {
        // Depense de l'endurance si possible.
        if (amount <= 0) return true;
        if (warrior.getCurrentResource() < amount) return false;
        warrior.setCurrentResource(warrior.getCurrentResource() - amount);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        // Ajoute de l'endurance sans depasser le max.
        if (amount <= 0) return;
        int newValue = Math.min(warrior.getCurrentResource() + amount, warrior.getMaxResource());
        warrior.setCurrentResource(newValue);
    }

    @Override
    public int getRegenRate() {
        // Regen lente.
        return 3;
    }
}

