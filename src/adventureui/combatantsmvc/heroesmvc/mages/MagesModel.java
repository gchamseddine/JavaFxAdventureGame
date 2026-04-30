package adventureui.combatantsmvc.heroesmvc.mages;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import oldgame.domain.character.combatants.heroes.Mages;
import javafx.scene.image.Image;

public class MagesModel extends HeroesModel {

    private final Mages mage;

    public MagesModel(Mages mage) {
        super(mage);
        this.mage = mage;

        // Petite image du heros (affichee dans le panneau de combat).
        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/mages.png")
                )
            )
        );
    }

    @Override
    public void attack(CombatantModel target) {
        // Attaque \"standard\", avec une version plus forte si le special est pret.
        if (target == null || !target.isAlive()) {
            return;
        }

        if (mage.isSpecialReady()) {
            useArcaneBurst(target);
            mage.setSpecialReady(false);

            syncFromDomain();
            syncHeroProps();
            target.syncFromDomain();
            return;
        }

        if (!spendResource(12)) {
            syncFromDomain();
            syncHeroProps();
            return;
        }

        int damage = mage.getTotalAttack() + 12;
        dealDamage(target, damage);

        syncFromDomain();
        syncHeroProps();
        target.syncFromDomain();
    }

    @Override
    public boolean spendResource(int amount) {
        boolean ok = mage.spendResource(amount);
        syncHeroProps();
        return ok;
    }

    @Override
    public void recoverResource(int amount) {
        mage.recoverResource(amount);
        syncHeroProps();
    }

    @Override
    public int getRegenRate() {
        return mage.getRegenRate();
    }

    @Override
    public void specialAction() {
        // Prepare l'action speciale (cote domaine).
        mage.specialAction();

        syncFromDomain();
        syncHeroProps();
    }

    private void useArcaneBurst(CombatantModel target) {
        // Gros sort utilise quand le special est deja pret.
        if (target == null || !target.isAlive()) {
            return;
        }

        int damage = (mage.getTotalAttack() + 20) * 2;
        dealDamage(target, damage);
    }
}

