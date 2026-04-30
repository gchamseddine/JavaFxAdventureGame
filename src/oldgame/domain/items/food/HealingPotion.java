package oldgame.domain.items.food;

import oldgame.domain.character.combatants.heroes.Heroes;

public class HealingPotion extends Food {

    public HealingPotion() {
        super("Potiondesoin", "Une forte potion de soin.", 50);
    }

    @Override
    public void eat(Heroes hero) {
        hero.heal(getHealAmount());
        System.out.println(hero.getName()
                + " boit une " + getName()
                + " et récupère " + getHealAmount() + " PV !");
    }
}
