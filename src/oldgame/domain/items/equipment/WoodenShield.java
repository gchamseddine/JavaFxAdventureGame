package oldgame.domain.items.equipment;

import oldgame.domain.character.combatants.heroes.Heroes;

public class WoodenShield extends Equipment {

    public WoodenShield() {
        super("WoodenShield", "Un petit bouclier en bois.", 8);
    }

    @Override
    public void equip(Heroes hero) {
    	hero.equipEquipment(this);
        System.out.println(hero.getName()
                + " lève son " + getName()
                + " (+"
                + getDefenseBonus() + " en défense).");
    }
}
