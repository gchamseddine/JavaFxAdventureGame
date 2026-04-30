package adventureui.combatantsmvc.monstersmvc.trollsmvc;


import java.util.Objects;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import oldgame.domain.character.combatants.monsters.Trolls;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.image.Image;

public class TrollsModel extends MonstersModel {

    private final Trolls troll;
    private final BooleanProperty enragedProperty = new SimpleBooleanProperty(false);

    public TrollsModel(Trolls troll) {
        super(troll);
        this.troll = troll;

        setImage(
            new Image(
                Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/troll.jpg")
                )
            )
        );

        syncTrollProps();
    }

    private void syncTrollProps() {
        // currently only local model state
    }

    @Override
    public void attack(CombatantModel target) {
        if (target == null || !target.isAlive()) {
            return;
        }

        int damage = troll.getBaseAttack();

        if (enragedProperty.get()) {
            damage *= 2;
            enragedProperty.set(false);
        }

        dealDamage(target, damage);

        syncFromDomain();
        syncMonsterProps();
        syncTrollProps();
        target.syncFromDomain();
    }

    @Override
    public void specialAction() {
        enragedProperty.set(true);

        syncFromDomain();
        syncMonsterProps();
        syncTrollProps();
    }

    public boolean isEnraged() {
        return enragedProperty.get();
    }

    public void setEnraged(boolean enraged) {
        enragedProperty.set(enraged);
        syncTrollProps();
    }

    public BooleanProperty enragedProperty() {
        return enragedProperty;
    }
}