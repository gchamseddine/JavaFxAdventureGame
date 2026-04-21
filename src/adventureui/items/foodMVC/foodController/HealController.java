package adventureui.items.foodMVC.foodController;

import adventureui.items.foodMVC.foodModel.FoodModel;
import adventureui.items.foodMVC.foodView.HealView;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class HealController extends Controller {

    private final FoodModel model;
    private final HealView view;

    public HealController(FoodModel model, HealView view) {
        super(model , view);
        this.model = model;
        this.view = view;

         view.textProperty().bind(
                Bindings.format("Restores %s life points", model.healAmountProperty())
        );
    }
}