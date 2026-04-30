
package oldgame.domain.items.equipment;

import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.Item;

/**
 * Équipement défensif (armures, boucliers...).
 */
public abstract class Equipment extends Item {

    private final int defenseBonus;

    protected Equipment(String name, String description, int defenseBonus) {
        super(name, description);
        this.defenseBonus = defenseBonus;
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    @Override
    public String getEffect() {
        return "Adds " + getDefenseBonus() + " defense";
    }

    @Override
    public final void use(Heroes hero) {
        equip(hero);
    }

    /**
     * Chaque équipement défensif définit comment il s'équipe.
     */
    public abstract void equip(Heroes hero);
}
