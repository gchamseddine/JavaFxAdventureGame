package oldgame.domain.character.combatants.monsters;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.Combatants;

public class Trolls extends Monsters {

    private boolean enraged = false;

    public Trolls(String name, String description, Location startingRoom) {
    	super(name, description, startingRoom, 150, 20, 80);
    }

    @Override
    public void act() {
        System.out.println(getName() + " growls angrily and stomps around...");
    }

    @Override
    public void attack(Combatants target) {
        int damage = getBaseAttack();

        if (enraged) {
            damage *= 2;
            System.out.println(getName() + " unleashes a RAGING SMASH!");
            enraged = false; 
        } else {
            System.out.println(getName() + " swings a heavy club!");
        }

        dealDamage(target, damage);
    }

    @Override
    public void specialAction() {
        System.out.println(getName() + " enters a RAGE!");
        enraged = true;
    }
}
