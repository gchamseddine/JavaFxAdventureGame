package adventureui.items.foodMVC.foodController;

import adventureui.items.foodMVC.foodModel.FoodModel;
import adventureui.items.foodMVC.foodView.HealView;
import languagesettings.GeneralLanguageSettings;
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
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.format(
                    "food.heal_bonus",
                    model.healAmountProperty().get()
                ),
                GeneralLanguageSettings.currentLanguageProperty(),
                model.healAmountProperty()
            )
        );
    }
}