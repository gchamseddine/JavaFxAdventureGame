package adventureui.items.weaponsMVC.weaponsModel;

import oldgame.domain.items.weapons.LongBow;
import javafx.scene.image.Image;

public class LongBowModel extends WeaponsModel {
    
    private final LongBow longBow;
    
    public LongBowModel(LongBow longBow){
        super(longBow);
        this.longBow = longBow;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/longbow.png")
                )
            )
        );
    }
}
