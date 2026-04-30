package oldgame.domain.character.combatants;
import oldgame.domain.character.Character;
import oldgame.domain.location.Location;
import oldgame.domain.util.GameLog;

public abstract class Combatants extends Character {

	public static final int DEFAULT_HEALTH = 100;
    public static final int DEFAULT_ATTACK = 10;
    
	private int maxhealth;
	private int currenthealth;
	private int  baseAttack ;
	protected boolean specialReady = false;
	
	 public Combatants(String name, String description, Location startingRoom, int maxHealth, int baseAttack) {
		super(name, description, startingRoom);
		this.maxhealth = maxHealth;
		this.currenthealth = maxHealth;
		this.baseAttack = baseAttack;
	}
	 
	 public Combatants(String name, String description, Location startingRoom) {
		    this(name, description, startingRoom, DEFAULT_HEALTH, DEFAULT_ATTACK);
		}
	 
	 public abstract void specialAction();
	 public abstract void attack(Combatants target);
	 

	 public void dealDamage(Combatants target, int damage) {
	        if (target == null || !target.isAlive()) {
	            GameLog.log("No valid target to attack.");
	            return;
	        }

	        GameLog.log(getName() + " deals " + damage + " damage to " + target.getName() + "!");
	        target.takeDamage(damage);
	    }

	 public void takeDamage(int amount) {
		    if (amount <= 0) return;
		    currenthealth = Math.max(0, currenthealth - amount);
		    GameLog.log(String.format("%s takes %d damage (%d/%d HP)", getName(), amount, currenthealth, maxhealth));
		    if (!isAlive()) GameLog.log(getName() + " has fallen!");
		}

	
	public boolean isAlive() {
	return this.currenthealth > 0 ;
		}

	// --- GETTERS ---
    public int getCurrentHealth() { return currenthealth; }
    public int getMaxHealth() { return maxhealth; }
    public int getBaseAttack() { return baseAttack; }

    // --- SETTERS (NEW, REQUESTED) ---
    public void setCurrentHealth(int hp) {
        this.currenthealth = Math.max(0, Math.min(hp, maxhealth));
    }

    public void setMaxHealth(int max) {
        this.maxhealth = max;
        if (currenthealth > maxhealth) currenthealth = maxhealth;
    }

    public void setBaseAttack(int atk) {
        this.baseAttack = atk;
    }
    
    public boolean isSpecialReady() {
        return specialReady;
    }

    public void setSpecialReady(boolean ready) {
        this.specialReady = ready;
    }
}

