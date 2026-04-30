package domain.items.weapons;

import domain.character.combatants.heroes.Heroes;
import domain.items.Item;

/**
 * Arme qui donne un bonus d'attaque lorsqu'elle est équipée.
 */
public abstract class Weapon extends Item {

    private final int attackBonus;

    protected Weapon(String name, String description, int attackBonus) {
        super(name, description);
        this.attackBonus = attackBonus;
    }

    public int getAttackBonus() {
        return attackBonus;
    }

    @Override
    public String getEffect() {
        return "Adds " + getAttackBonus() + " attack";
    }

    @Override
    public final void use(Heroes hero) {
        equip(hero);
    }

    /**
     * Chaque arme définit comment elle s'équipe sur le héros.
     */
    public abstract void equip(Heroes hero);
}
