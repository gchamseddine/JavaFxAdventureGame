package adventureui.items.magicMVC.magicModel;

import oldgame.domain.items.magic.HealingWand;
import javafx.scene.image.Image;

public class HealingWandModel extends MagicModel {
    
    private final HealingWand healingWandWand;

    public HealingWandModel(HealingWand healingWandWand){
        super(healingWandWand);
        this.healingWandWand = healingWandWand;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/healingwand.png")
                )
            )
        );
    }
}
