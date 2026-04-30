package oldgame.domain.items.weapons;

import oldgame.domain.character.combatants.heroes.Heroes;

public class IronSword extends Weapon {

    public IronSword() {
        super("IronSword", "Épée en fer solide.", 10);
    }

    @Override
    public void equip(Heroes hero) {
    	 hero.equipWeapon(this);
        System.out.println(hero.getName()
                + " équipe " + getName()
                + " et gagne +" + getAttackBonus() + " en attaque.");
    }
}
