package adventureui.combatantsmvc.heroesmvc.assassins;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import oldgame.domain.character.combatants.heroes.Assassins;
import javafx.scene.image.Image;


public class AssassinsModel extends HeroesModel {

    private final Assassins assassin;

    public AssassinsModel(Assassins assassin) {
        super(assassin);
        this.assassin = assassin;


        setImage(
        new Image(
            java.util.Objects.requireNonNull(
                getClass().getResourceAsStream("/ressources/images/assassin.jpg")
            )
        )
    );
    }

   @Override
    public void attack(CombatantModel target) {
        if (target == null || !target.isAlive()) {
            return;
        }

        if (assassin.isSpecialReady()) {
            useBackstab(target);
            assassin.setSpecialReady(false);

            syncFromDomain();
            syncHeroProps();
            target.syncFromDomain();
            return;
        }

        if (!spendResource(8)) {
            syncFromDomain();
            syncHeroProps();
            return;
        }

        int damage = assassin.getTotalAttack() + 4;
        dealDamage(target, damage);

        syncFromDomain();
        syncHeroProps();
        target.syncFromDomain();
    }

    @Override
    public boolean spendResource(int amount) {
        boolean ok = assassin.spendResource(amount);
        syncHeroProps();
        return ok;
    }

    @Override
    public void recoverResource(int amount) {
        if (amount <= 0) {
            return;
        }

        int newValue = Math.min(
                assassin.getCurrentResource() + amount,
                assassin.getMaxResource()
        );
        assassin.setCurrentResource(newValue);

        syncHeroProps();
    }

    @Override
    public int getRegenRate() {
        return assassin.getRegenRate();
    }

    @Override
    public void specialAction() {
        if (!spendResource(12)) {
            syncFromDomain();
            syncHeroProps();
            return;
        }

        assassin.setSpecialReady(true);

        syncFromDomain();
        syncHeroProps();
    }

//remove act no useful here

    public void useBackstab(CombatantModel target) {
        if (target == null || !target.isAlive()) {
            return;
        }

        int damage = (assassin.getTotalAttack() + 10) * 2;
        dealDamage(target, damage);

        syncFromDomain();
        syncHeroProps();
        target.syncFromDomain();
    }

    public boolean isSpecialReady() {
        return assassin.isSpecialReady();
    }

    public void setSpecialReady(boolean ready) {
        assassin.setSpecialReady(ready);
        syncFromDomain();
        syncHeroProps();
    }

}