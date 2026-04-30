package adventuretextui.combatantsmvc.monstersmvc.monstersmodel;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import oldgame.domain.character.combatants.monsters.Monsters;

public abstract class MonstersModel extends CombatantModel {

    protected final Monsters monster;

    public MonstersModel(Monsters monster) {
        // Keep a link to the domain monster.
        super(monster);
        this.monster = monster;
    }

    public int getXpReward() {
        // XP granted when this monster is defeated.
        return monster.getXpReward();
    }

    public void setXpReward(int xpReward) {
        // Set XP reward on the domain object.
        monster.setXpReward(xpReward);
    }
}
