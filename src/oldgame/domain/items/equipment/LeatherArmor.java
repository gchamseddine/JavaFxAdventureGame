package oldgame.domain.items.equipment;

import oldgame.domain.character.combatants.heroes.Heroes;

public class LeatherArmor extends Equipment {

    public LeatherArmor() {
        super("LeatherArmor", "Une armure légère en cuir.", 5);
    }

    @Override
    public void equip(Heroes hero) {
    	 hero.equipEquipment(this);
        System.out.println(hero.getName()
                + " équipe " + getName()
                + " (+"
                + getDefenseBonus() + " en défense).");
    }
}
