package oldgame.domain.character.combatants.monsters;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.location.Location;

public class Dwarfs extends Monsters {
	private boolean inCounterStance = false;
	 
	public Dwarfs(String name, String description, Location startingRoom) {
		super(name, description, startingRoom, 120, 15, 60);
		}
	
	    @Override
	    public void act() {
	        System.out.println(getName() + " grumbles and readies his axe...");
	    }
	    
	    @Override
	    public void attack(Combatants target) {
	        System.out.println(getName() + " swings his heavy war axe!");
	        dealDamage(target, getBaseAttack());
	    }
	    
	    @Override
	    public void specialAction() {
	        System.out.println(getName() + " enters a DEFENSIVE STANCE!");
	        inCounterStance = true;
	    }

	    @Override
	    public void takeDamage(int amount) {
	        if (inCounterStance) {
	            if (Math.random() < 0.3) { //30 pourcent d arreter l attack completly
	                System.out.println(getName() + " blocks the attack completely!");
	                inCounterStance = false;
	                return;
	            } else {
	                System.out.println(getName() + " tries to block but fails!");
	            }
	            inCounterStance = false;
	        }
	        super.takeDamage(amount);
	    }

}
