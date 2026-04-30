package adventureui.items.foodMVC.foodModel;

import oldgame.domain.items.food.Apple;
import javafx.scene.image.Image;

public class AppleModel extends FoodModel {

    private final Apple apple;

    public AppleModel(Apple apple) {
        super(apple);
        this.apple = apple;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/apple.png")
                )
            )
        );

        
    }

    public Apple domainApple() {
        return apple;
    }
}