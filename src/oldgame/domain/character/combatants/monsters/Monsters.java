package oldgame.domain.character.combatants.monsters;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.location.Location;

public abstract class Monsters extends Combatants {

	private int xpReward;
	
	
	public Monsters(String name, String description, Location startingRoom,
            int maxHealth, int baseAttack, int xpReward) {

		super(name, description, startingRoom, maxHealth, baseAttack);
		this.xpReward = xpReward;
		}

    public Monsters(String name, String description , Location startingRoom) {
        this(name, description , startingRoom , DEFAULT_HEALTH, DEFAULT_ATTACK, 50);
    }
    
    public int getXpReward() {
        return xpReward;
    }

    public void setXpReward(int xpReward) {
        this.xpReward = xpReward;
    }
}

// il faut dans le game engine lorsque le combat se deroule lorsque le monstre est !alive 
// il est mort on fait un gain d experience pour le hero