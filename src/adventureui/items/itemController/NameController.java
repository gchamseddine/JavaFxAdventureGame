package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.NameView;

public class NameController {

    private final ItemModel model;
    private final NameView view;

    public NameController(ItemModel model, NameView view) {
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.nameProperty());
    }
}