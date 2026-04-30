package adventureui.items.equipmentMVC.equipmentModel;

import oldgame.domain.items.equipment.WoodenShield;
import javafx.scene.image.Image;

public class WoodenShieldModel extends EquipmentModel {

    private final WoodenShield woodenShield;

    public WoodenShieldModel(WoodenShield woodenShield){
        super(woodenShield);
        this.woodenShield = woodenShield;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/shield.png")
                )
            )
        );
    }
    
}
