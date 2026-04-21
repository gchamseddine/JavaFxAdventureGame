package adventuretextui.combatantsmvc.heroesmvc.mages;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import domain.character.combatants.heroes.Mages;

public class MagesModel extends HeroesModel {

    private final Mages mage;

    public MagesModel(Mages mage) {
        // Keep a typed link to the domain mage.
        super(mage);
        this.mage = mage;
    }

    @Override
    public void attack(CombatantModel target) {
        // Normal spell, or arcane burst if special is ready.
        if (target == null || !target.isAlive()) return;

        if (mage.isSpecialReady()) {
            useArcaneBurst(target);
            mage.setSpecialReady(false);
            return;
        }

        if (!spendResource(12)) return;

        int damage = mage.getTotalAttack() + 12;
        dealDamage(target, damage);
    }

    @Override
    public void specialAction() {
        // Prepare the next spell.
        if (!spendResource(20)) return;
        mage.setSpecialReady(true);
    }

    private void useArcaneBurst(CombatantModel target) {
        // Big spell used when special is ready.
        if (target == null || !target.isAlive()) return;
        int damage = (mage.getTotalAttack() + 20) * 2;
        dealDamage(target, damage);
    }

    @Override
    public boolean spendResource(int amount) {
        // Spend mana if possible.
        if (amount <= 0) return true;
        if (mage.getCurrentResource() < amount) return false;
        mage.setCurrentResource(mage.getCurrentResource() - amount);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        // Add mana up to max.
        if (amount <= 0) return;
        int newValue = Math.min(mage.getCurrentResource() + amount, mage.getMaxResource());
        mage.setCurrentResource(newValue);
    }

    @Override
    public int getRegenRate() {
        // Fast regen.
        return 8;
    }
}

