package oldgame.domain.character.combatants.monsters;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.location.Location;
import oldgame.domain.util.GameLog;

public class Dwarfs extends Monsters {
	private boolean inCounterStance = false;
	 
	public Dwarfs(String name, String description, Location startingRoom) {
		super(name, description, startingRoom, 120, 15, 60);
		}
	
	    @Override
	    public void act() {
	        GameLog.log(getName() + " grumbles and readies his axe...");
	    }
	    
	    @Override
	    public void attack(Combatants target) {
	        GameLog.log(getName() + " swings his heavy war axe!");
	        dealDamage(target, getBaseAttack());
	    }
	    
	    @Override
	    public void specialAction() {
	        GameLog.log(getName() + " enters a DEFENSIVE STANCE!");
	        inCounterStance = true;
	    }

	    @Override
	    public void takeDamage(int amount) {
	        if (inCounterStance) {
	            if (Math.random() < 0.3) { //30 pourcent d arreter l attack completly
	                GameLog.log(getName() + " blocks the attack completely!");
	                inCounterStance = false;
	                return;
	            } else {
	                GameLog.log(getName() + " tries to block but fails!");
	            }
	            inCounterStance = false;
	        }
	        super.takeDamage(amount);
	    }

}
