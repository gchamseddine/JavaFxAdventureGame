package domain.character.npcs;
import domain.location.Location;
import domain.character.combatants.heroes.Heroes;
import domain.items.Item;

public class Trader extends Creatures {

    private final Item itemToGive;

    public Trader(String name, String description, Location startingRoom, Item itemToGive) {
        super(name, description, startingRoom, true); // Trader is always friendly
        this.itemToGive = itemToGive;
    }

    @Override
    public void act() {
        System.out.println(getName() + " is arranging items on a small table.");
    }

    @Override
    public void interact(Heroes hero) {
        System.out.println(getName() + ": \"Looking for supplies? Take this, traveler.\"");

        hero.pickUp(itemToGive);

        System.out.println(hero.getName() + " receives: " + itemToGive.getName());
    }
}
