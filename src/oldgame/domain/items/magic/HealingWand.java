
package oldgame.domain.items.magic;

import oldgame.domain.character.combatants.heroes.Heroes;

public class HealingWand extends MagicItem {

    public HealingWand() {
        super("HealingWand", "Une baguette qui irradie une douce lumière.", 25);
    }

    @Override
    public String getEffect() {
        return "Restores " + getPower() + " HP";
    }

    @Override
    public void cast(Heroes hero) {
        hero.heal(getPower());
        System.out.println(hero.getName()
                + " se soigne grâce à " + getName()
                + " et récupère " + getPower() + " PV.");
    }
}
