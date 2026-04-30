package adventureui.combatantsmvc.heroesmvc.warriors;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import oldgame.domain.character.combatants.heroes.Warriors;
import javafx.scene.image.Image;

public class WarriorsModel extends HeroesModel {

    private final Warriors warrior;

    public WarriorsModel(Warriors warrior) {
        super(warrior);
        this.warrior = warrior;

        // Petite image du heros (affichee dans le panneau de combat).
        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/warriors.png")
                )
            )
        );
    }

    @Override
    public void attack(CombatantModel target) {
        // Attaque \"standard\", avec un coup plus violent si le special est pret.
        if (target == null || !target.isAlive()) {
            return;
        }

        if (warrior.isSpecialReady()) {
            useRageStrike(target);
            warrior.setSpecialReady(false);

            syncFromDomain();
            syncHeroProps();
            target.syncFromDomain();
            return;
        }

        if (!spendResource(10)) {
            syncFromDomain();
            syncHeroProps();
            return;
        }

        int damage = warrior.getTotalAttack() + 5;
        dealDamage(target, damage);

        syncFromDomain();
        syncHeroProps();
        target.syncFromDomain();
    }

    @Override
    public boolean spendResource(int amount) {
        boolean ok = warrior.spendResource(amount);
        syncHeroProps();
        return ok;
    }

    @Override
    public void recoverResource(int amount) {
        warrior.recoverResource(amount);
        syncHeroProps();
    }

    @Override
    public int getRegenRate() {
        return warrior.getRegenRate();
    }

    @Override
    public void specialAction() {
        // Prepare l'action speciale (cote domaine).
        warrior.specialAction();

        syncFromDomain();
        syncHeroProps();
    }

    private void useRageStrike(CombatantModel target) {
        // Gros coup utilise quand le special est deja pret.
        if (target == null || !target.isAlive()) {
            return;
        }

        int damage = (warrior.getTotalAttack() + 10) * 2;
        dealDamage(target, damage);
    }
}

