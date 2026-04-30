package adventureui.items.weaponsMVC.weaponsModel;

import adventureui.items.itemModel.ItemModel;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.weapons.Weapon;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class WeaponsModel extends ItemModel {
    
    protected final Weapon weapon;

    private final IntegerProperty attackAmountProperty = new SimpleIntegerProperty();

    public WeaponsModel(Weapon weapon){
        super(weapon);
        this.weapon = weapon;
        syncWeaponsProps();
    }

    public final void syncWeaponsProps(){
        attackAmountProperty.set(weapon.getAttackBonus());
    }

    @Override
    public void use(Heroes hero) {
        if (hero == null) return;

        hero.equipWeapon(weapon);
        syncFromDomain();
    }

    public int getAttackBonus(){
        return weapon.getAttackBonus();
    }

    public IntegerProperty attackAmountProperty(){
        return attackAmountProperty;
    }

    public Weapon domainWeapon(){
        return weapon;
    }
}
