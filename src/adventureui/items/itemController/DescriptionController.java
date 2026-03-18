package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.DescriptionView;

public class DescriptionController {

    private final ItemModel model;
    private final DescriptionView view;

    public DescriptionController(ItemModel model, DescriptionView view) {
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.descriptionProperty());
    }
}