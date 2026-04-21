package adventuretextui.combatantsmvc.heroesmvc.assassins;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import domain.character.combatants.heroes.Assassins;

public class AssassinsModel extends HeroesModel {

    private final Assassins assassin;

    public AssassinsModel(Assassins assassin) {
        // Keep a typed link to the domain assassin.
        super(assassin);
        this.assassin = assassin;
    }

    @Override
    public void attack(CombatantModel target) {
        // Normal hit, or backstab if special is ready.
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
        // Prepare the next hit.
        if (!spendResource(12)) return;
        assassin.setSpecialReady(true);
    }

    public void useBackstab(CombatantModel target) {
        // Strong hit used when special is ready.
        if (target == null || !target.isAlive()) return;
        int damage = (assassin.getTotalAttack() + 10) * 2;
        dealDamage(target, damage);
    }

    @Override
    public boolean spendResource(int amount) {
        // Spend energy if possible.
        if (amount <= 0) return true;
        if (assassin.getCurrentResource() < amount) return false;
        assassin.setCurrentResource(assassin.getCurrentResource() - amount);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        // Add energy up to max.
        if (amount <= 0) return;
        int newValue = Math.min(assassin.getCurrentResource() + amount, assassin.getMaxResource());
        assassin.setCurrentResource(newValue);
    }

    @Override
    public int getRegenRate() {
        // Fast regen.
        return 5;
    }
}

