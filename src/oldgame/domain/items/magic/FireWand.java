package oldgame.domain.items.magic;

import oldgame.domain.character.combatants.heroes.Heroes;

public class FireWand extends MagicItem {

    public FireWand() {
        super("FireWand", "Une baguette qui dégage une chaleur intense.", 20);
    }

    @Override
    public String getEffect() {
        return "Restores " + getPower() + " resources";
    }

    @Override
    public void cast(Heroes hero) {
        hero.recoverResource(getPower()); // par ex : récupère du mana
        System.out.println(hero.getName()
                + " canalise " + getName()
                + " et récupère " + getPower() + " points de mana.");
    }
}
