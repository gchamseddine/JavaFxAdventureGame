 package oldgame.domain.items.weapons;

import oldgame.domain.character.combatants.heroes.Heroes;

public class LongBow extends Weapon {

    public LongBow() {
        super("LongBow", "Arc long puissant.", 12);
    }

    @Override
    public void equip(Heroes hero) {
    	 hero.equipWeapon(this);
        System.out.println(hero.getName()
                + " bande son " + getName()
                + " et gagne +" + getAttackBonus() + " en attaque à distance.");
    }
}
