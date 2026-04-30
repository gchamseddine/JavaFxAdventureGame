package domain.items.food;

import domain.character.combatants.heroes.Heroes;
import domain.items.Item;

/**
 * Nourriture / potions qui soignent le héros.
 */
public abstract class Food extends Item {

    private final int healAmount;

    protected Food(String name, String description, int healAmount) {
        super(name, description);
        this.healAmount = healAmount;
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public String getEffect() {
        return "Restores " + getHealAmount() + " HP";
    }

    @Override
    public final void use(Heroes hero) {
        eat(hero);
    }

    /**
     * Chaque type de nourriture définit sa manière de soigner le héros.
     */
    public abstract void eat(Heroes hero);
}
