package adventureui.combatantsmvc.monstersmvc.monstersmodel;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import oldgame.domain.character.combatants.monsters.Monsters;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class MonstersModel extends CombatantModel {

    protected final Monsters monster;

    private final IntegerProperty xpRewardProperty = new SimpleIntegerProperty();

    public MonstersModel(Monsters monster) {
        super(monster);
        this.monster = monster;
        syncMonsterProps();
    }

    public void syncMonsterProps() {
        xpRewardProperty.set(monster.getXpReward());
    }

    public String getName() {
        return monster.getName();
    }

    public int getXpReward() {
        return monster.getXpReward();
    }

    public void setXpReward(int xpReward) {
        monster.setXpReward(xpReward);
        syncMonsterProps();
    }


    public IntegerProperty xpRewardProperty() {
        return xpRewardProperty;
    }


}