package oldgame.domain.character.combatants.monsters;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.util.GameLog;

public class Trolls extends Monsters {

    private boolean enraged = false;

    public Trolls(String name, String description, Location startingRoom) {
    	super(name, description, startingRoom, 150, 20, 80);
    }

    @Override
    public void act() {
        GameLog.log(getName() + " growls angrily and stomps around...");
    }

    @Override
    public void attack(Combatants target) {
        int damage = getBaseAttack();

        if (enraged) {
            damage *= 2;
            GameLog.log(getName() + " unleashes a RAGING SMASH!");
            enraged = false; 
        } else {
            GameLog.log(getName() + " swings a heavy club!");
        }

        dealDamage(target, damage);
    }

    @Override
    public void specialAction() {
        GameLog.log(getName() + " enters a RAGE!");
        enraged = true;
    }
}
