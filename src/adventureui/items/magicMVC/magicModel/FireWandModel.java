package adventureui.items.magicMVC.magicModel;

import oldgame.domain.items.magic.FireWand;
import javafx.scene.image.Image;

public class FireWandModel extends MagicModel {
    
    private final FireWand fireWand;

    public FireWandModel(FireWand fireWand){
        super(fireWand);
        this.fireWand = fireWand;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/firewand.png")
                )
            )
        );
    }
}
