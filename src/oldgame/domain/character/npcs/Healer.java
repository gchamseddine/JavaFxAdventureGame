package oldgame.domain.character.npcs;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.heroes.Heroes;

public class Healer extends Creatures {

    private int healAmount;

    public Healer(String name, String description, Location startingRoom, int healAmount) {
        super(name, description, startingRoom, true); // healer is always friendly
        this.healAmount = healAmount;
    }

    @Override
    public void act() {
        System.out.println(getName() + " is chanting healing spells quietly.");
    }
    
    @Override
    public void interact(Heroes hero) {
        System.out.println(getName() + ": Let me heal your wounds.");
        hero.heal(healAmount);
    }
}
