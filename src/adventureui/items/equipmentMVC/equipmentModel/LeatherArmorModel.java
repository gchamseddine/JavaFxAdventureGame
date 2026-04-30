package adventureui.items.equipmentMVC.equipmentModel;

import oldgame.domain.items.equipment.LeatherArmor;
import javafx.scene.image.Image;

public class LeatherArmorModel extends EquipmentModel {

    private final LeatherArmor leatherArmor;

    public LeatherArmorModel(LeatherArmor leatherArmor){
        super(leatherArmor);
        this.leatherArmor = leatherArmor;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/armor.png")
                )
            )
        );
    }
    
}
