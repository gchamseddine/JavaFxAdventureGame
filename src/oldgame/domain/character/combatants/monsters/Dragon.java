package oldgame.domain.character.combatants.monsters;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.location.Location;

public class Dragon extends Monsters {
	private boolean specialReady = false;

	public Dragon(String name, String description, Location startingRoom) {
        super(name, description, startingRoom, 50, 25, 150);
    }
    @Override
    public void act() {
        System.out.println(getName() + " spreads its massive wings and roars!");
    }

    @Override
    public void attack(Combatants target) {
        if (specialReady) {
            useFireBreath(target);
            specialReady = false;
            return;
        }
        System.out.println(getName() + " slashes with its razor-sharp claws!");
        dealDamage(target, getBaseAttack());
    }

    @Override
    public void specialAction() {
        System.out.println(getName() + " inhales deeply... FIRE BREATH is ready!");
        specialReady = true;
    }

    private void useFireBreath(Combatants target) {
        System.out.println(getName() + "unleashes a DEVASTATING FIRE BREATH!");
        int damage = getBaseAttack() + 25;
        dealDamage(target, damage);
    }

    @Override
    public void takeDamage(int amount) {
        super.takeDamage(amount);
        if (!isAlive()) {
            System.out.println("dragon " + getName() + " collapses with a thunderous crash!");
            System.out.println(" You have slain the Final Boss ");
        }
    }
}
