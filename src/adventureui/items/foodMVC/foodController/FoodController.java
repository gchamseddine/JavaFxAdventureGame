package adventureui.items.foodMVC.foodController;

import adventureui.items.foodMVC.foodModel.FoodModel;
import adventureui.items.foodMVC.foodView.FoodView;
import adventureui.items.itemController.DescriptionController;
import adventureui.items.itemController.ItemImageController;
import adventureui.items.itemController.NameController;

public class FoodController {
    private final FoodModel model;
    private final FoodView view;
    
    private final ItemImageController imageController;
    private final NameController nameController;
    private final DescriptionController descriptionController;
    private final HealController healController;

    public FoodController(FoodModel model, FoodView view) {
        this.model = model;
        this.view = view;

        this.imageController = new ItemImageController(model, view.getImageView());
        this.nameController = new NameController(model, view.getNameView());
        this.descriptionController = new DescriptionController(model, view.getDescriptionView());
        this.healController = new HealController(model, view.getHealView());
    }

    public FoodModel getFoodModel() {
        return model;
    }

    public FoodView getFoodView() {
        return view;
    }
}