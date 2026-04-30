
package oldgame.domain.items.magic;

import oldgame.domain.character.combatants.heroes.Heroes;

public class IceWand extends MagicItem {

    public IceWand() {
        super("IceWand", "Une baguette glaciale qui refroidit l'air.", 15);
    }

    @Override
    public String getEffect() {
        return "Restores " + getPower() + " resources";
    }

    @Override
    public void cast(Heroes hero) {
        hero.recoverResource(getPower());
        System.out.println(hero.getName()
                + " se concentre avec " + getName()
                + " et récupère " + getPower() + " ressources magiques.");
    }
}
