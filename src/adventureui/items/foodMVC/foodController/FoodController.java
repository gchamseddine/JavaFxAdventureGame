package adventureui.items.foodMVC.foodController;

import adventureui.items.foodMVC.foodModel.FoodModel;
import adventureui.items.foodMVC.foodView.FoodView;
import adventureui.items.itemController.ItemController;

public class FoodController extends ItemController{
    private final FoodModel model;
    private final FoodView view;
    
    private final HealController healController;

    public FoodController(FoodModel model, FoodView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        this.healController = new HealController(model, view.getHealView());

        subControllers.add(healController);
    }

    @Override
    public FoodModel getModel() {
        return model;
    }

    @Override
    public FoodView getView() {
        return view;
    }
}