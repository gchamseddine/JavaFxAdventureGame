package adventuretextui.combatantsmvc.heroesmvc.warriors;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import domain.character.combatants.heroes.Warriors;

public class WarriorsModel extends HeroesModel {

    private final Warriors warrior;

    public WarriorsModel(Warriors warrior) {
        // Keep a typed link to the domain warrior.
        super(warrior);
        this.warrior = warrior;
    }

    @Override
    public void attack(CombatantModel target) {
        // Normal hit, or rage strike if special is ready.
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
        // Prepare the next hit.
        if (!spendResource(15)) return;
        warrior.setSpecialReady(true);
    }

    private void useRageStrike(CombatantModel target) {
        // Big hit used when special is ready.
        if (target == null || !target.isAlive()) return;
        int damage = (warrior.getTotalAttack() + 10) * 2;
        dealDamage(target, damage);
    }

    @Override
    public boolean spendResource(int amount) {
        // Spend stamina if possible.
        if (amount <= 0) return true;
        if (warrior.getCurrentResource() < amount) return false;
        warrior.setCurrentResource(warrior.getCurrentResource() - amount);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        // Add stamina up to max.
        if (amount <= 0) return;
        int newValue = Math.min(warrior.getCurrentResource() + amount, warrior.getMaxResource());
        warrior.setCurrentResource(newValue);
    }

    @Override
    public int getRegenRate() {
        // Slow regen.
        return 3;
    }
}

