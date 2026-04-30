package oldgame.domain.items.food;

import oldgame.domain.character.combatants.heroes.Heroes;

public class CookedMeat extends Food {

    public CookedMeat() {
        super("Viandecuite", "Viande cuite qui redonne de la force.", 25);
    }

    @Override
    public void eat(Heroes hero) {
        hero.heal(getHealAmount());
        System.out.println(hero.getName()
                + " mange de la " + getName()
                + " et récupère " + getHealAmount() + " PV.");
    }
}
