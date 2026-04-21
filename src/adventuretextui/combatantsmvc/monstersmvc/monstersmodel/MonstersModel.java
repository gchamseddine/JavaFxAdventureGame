package adventuretextui.combatantsmvc.monstersmvc.monstersmodel;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import domain.character.combatants.monsters.Monsters;

public abstract class MonstersModel extends CombatantModel {

    protected final Monsters monster;

    public MonstersModel(Monsters monster) {
        // Keep a link to the domain monster.
        super(monster);
        this.monster = monster;
    }

    public int getXpReward() {
        // XP given when this monster dies.
        return monster.getXpReward();
    }

    public void setXpReward(int xpReward) {
        // Change XP reward.
        monster.setXpReward(xpReward);
    }
}

