package adventureui.items.foodMVC.foodModel;

import oldgame.domain.items.food.CookedMeat;
import javafx.scene.image.Image;

public class CookedMeatModel extends FoodModel {

    private final CookedMeat cookedMeat;

    public CookedMeatModel(CookedMeat cookedMeat) {
        super(cookedMeat);
        this.cookedMeat = cookedMeat;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/cookedmeat.png")
                )
            )
        );
    }

    public CookedMeat domainCookedMeat() {
        return cookedMeat;
    }
}