package adventureui.items.equipmentMVC.equipmentView;

import adventureui.items.itemView.ItemView;;

public class EquipmentView extends ItemView {

    private final DefenseView defenseView;

    public EquipmentView(){
        super();

        this.defenseView = new DefenseView();

        getChildren().addAll(
            defenseView
        );
    }

    public DefenseView getDefenseView(){
        return defenseView;
    }
    
}
