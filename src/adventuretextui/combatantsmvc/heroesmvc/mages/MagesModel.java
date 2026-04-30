package adventuretextui.combatantsmvc.heroesmvc.mages;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import oldgame.domain.character.combatants.heroes.Mages;

public class MagesModel extends HeroesModel {

    private final Mages mage;

    public MagesModel(Mages mage) {
        // Garde un lien type vers le mage du domaine.
        super(mage);
        this.mage = mage;
    }

    @Override
    public void attack(CombatantModel target) {
        // Sort normal, ou arcane burst si le special est pret.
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
        // Prepare le prochain sort.
        if (!spendResource(20)) return;
        mage.setSpecialReady(true);
    }

    private void useArcaneBurst(CombatantModel target) {
        // Gros sort quand le special est pret.
        if (target == null || !target.isAlive()) return;
        int damage = (mage.getTotalAttack() + 20) * 2;
        dealDamage(target, damage);
    }

    @Override
    public boolean spendResource(int amount) {
        // Depense du mana si possible.
        if (amount <= 0) return true;
        if (mage.getCurrentResource() < amount) return false;
        mage.setCurrentResource(mage.getCurrentResource() - amount);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        // Ajoute du mana sans depasser le max.
        if (amount <= 0) return;
        int newValue = Math.min(mage.getCurrentResource() + amount, mage.getMaxResource());
        mage.setCurrentResource(newValue);
    }

    @Override
    public int getRegenRate() {
        // Regen rapide.
        return 8;
    }
}

