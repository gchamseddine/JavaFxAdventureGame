
package oldgame.domain.items.food;

import oldgame.domain.character.combatants.heroes.Heroes;

public class Apple extends Food {

    public Apple() {
        super("Pomme", "Une petite pomme juteuse.", 10);
    }

    @Override
    public void eat(Heroes hero) {
        hero.heal(getHealAmount());
        System.out.println(hero.getName()
                + " mange une " + getName()
                + " et récupère " + getHealAmount() + " PV.");
    }
}
