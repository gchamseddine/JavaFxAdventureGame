package domain.items;

import domain.character.combatants.heroes.Heroes;

public abstract class Item {

    private final String name;
    private final String description;

    protected Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getEffect() {
        return "";
    }

    public String getName()        { return name; }
    public String getDescription() { return description; }

    public abstract void use(Heroes  hero);
}
