package adventureui.items.magicMVC.magicModel;

import oldgame.domain.items.magic.IceWand;
import javafx.scene.image.Image;

public class IceWandModel extends MagicModel {
    
    private final IceWand iceWand;

    public IceWandModel(IceWand iceWand){
        super(iceWand);
        this.iceWand = iceWand;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/icewand.png")
                )
            )
        );
    }
}
