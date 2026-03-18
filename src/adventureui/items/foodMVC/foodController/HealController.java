package adventureui.items.foodMVC.foodController;

import adventureui.items.foodMVC.foodModel.FoodModel;
import adventureui.items.foodMVC.foodView.HealView;

public class HealController {

    private final FoodModel model;
    private final HealView view;

    public HealController(FoodModel model, HealView view) {
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.healAmountProperty().asString());
    }
}