package adventureui.items.foodMVC.foodModel;

import oldgame.domain.items.food.HealingPotion;
import javafx.scene.image.Image;

public class HealingPotionModel extends FoodModel {

    private final HealingPotion healingPotion;

    public HealingPotionModel(HealingPotion healingPotion) {
        super(healingPotion);
        this.healingPotion = healingPotion;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/potion.png")
                )
            )
        );
    }

    public HealingPotion domainHealingPotion() {
        return healingPotion;
    }
}