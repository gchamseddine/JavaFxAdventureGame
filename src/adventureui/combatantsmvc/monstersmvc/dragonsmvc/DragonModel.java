package adventureui.combatantsmvc.monstersmvc.dragonsmvc;

import java.util.Objects;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import oldgame.domain.character.combatants.monsters.Dragon;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.image.Image;

public class DragonModel extends MonstersModel {

    private final Dragon dragon;
    private final BooleanProperty specialReadyProperty = new SimpleBooleanProperty(false);

    public DragonModel(Dragon dragon) {
        super(dragon);
        this.dragon = dragon;

        setImage(
            new Image(
                Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/dragons.png")
                )
            )
        );

        syncDragonProps();
    }

    private void syncDragonProps() {
        // for now only local model state
    }

    @Override
    public void attack(CombatantModel target) {
        if (target == null || !target.isAlive()) {
            return;
        }

        int damage = dragon.getBaseAttack();

        if (specialReadyProperty.get()) {
            damage += 25; // same bonus as useFireBreath() in domain Dragon
            specialReadyProperty.set(false);
        }

        dealDamage(target, damage);

        syncFromDomain();
        syncMonsterProps();
        syncDragonProps();
        target.syncFromDomain();
    }

    @Override
    public void specialAction() {
        specialReadyProperty.set(true);

        syncFromDomain();
        syncMonsterProps();
        syncDragonProps();
    }

    public boolean isSpecialReady() {
        return specialReadyProperty.get();
    }

    public void setSpecialReady(boolean specialReady) {
        specialReadyProperty.set(specialReady);
        syncDragonProps();
    }

    public BooleanProperty specialReadyProperty() {
        return specialReadyProperty;
    }
}