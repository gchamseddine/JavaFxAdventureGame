package oldgame.domain.items.magic;

import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.Item;

/**
 * Objet magique (baguette, talisman...) qui applique un effet magique.
 */
public abstract class MagicItem extends Item {

    private final int power;

    protected MagicItem(String name, String description, int power) {
        super(name, description);
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    @Override
    public final void use(Heroes hero) {
        cast(hero);
    }

    /**
     * Chaque objet magique définit comment il applique son pouvoir.
     */
    public abstract void cast(Heroes hero);
}
