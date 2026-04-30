package adventureui.items.equipmentMVC.equipmentModel;

import adventureui.items.itemModel.ItemModel;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.equipment.Equipment;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class EquipmentModel extends ItemModel{
    
    protected final Equipment equipment;

    private final IntegerProperty defenseAmountProperty = new SimpleIntegerProperty();

    public EquipmentModel(Equipment equipment){
        super(equipment);
        this.equipment = equipment;
        syncEquipmentProps();
    }

    public final void syncEquipmentProps() {
        defenseAmountProperty.set(equipment.getDefenseBonus());
    }

    @Override
    public void use(Heroes hero) {
        if (hero == null) return;

        hero.equipEquipment(equipment);
        syncFromDomain();
    }

    public int getDefenseBonus(){
        return equipment.getDefenseBonus();
    }

    public IntegerProperty defenseAmountProperty(){
        return defenseAmountProperty;
    }

    public Equipment domainEquipment(){
        return equipment;
    }
}
