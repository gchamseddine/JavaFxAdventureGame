package oldgame.domain.items.weapons;

import oldgame.domain.character.combatants.heroes.Heroes;

public class BattleAxe extends Weapon {

    public BattleAxe() {
        super("BattleAxe", "Hache de guerre massive.", 18);
    }

    @Override
    public void equip(Heroes hero) {
    	hero.equipWeapon(this);
        System.out.println(hero.getName()
                + " soulève " + getName()
                + " et gagne +" + getAttackBonus() + " en attaque.");
    }
}
