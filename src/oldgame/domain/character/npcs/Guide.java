package oldgame.domain.character.npcs;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.heroes.Heroes;

public class Guide extends Creatures {

    private String hint;

    public Guide(String name, String description, Location startingRoom, String hint) {
        super(name, description, startingRoom, true); // Guides are friendly
        this.hint = hint;
    }

    @Override
    public void act() {
        System.out.println(getName() + " studies the surroundings, looking wise.");
    }
    
    public void interact(Heroes hero) {
        System.out.println(getName() + ": \"A word of advice, " + hero.getName() + ".\"");
        System.out.println("Beware of the dragon… Its fire breath can kill instantly");
    }
}
