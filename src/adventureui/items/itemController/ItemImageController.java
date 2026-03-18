package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.ItemImageView;

public class ItemImageController {

    private final ItemModel model;
    private final ItemImageView view;

    public ItemImageController(ItemModel model, ItemImageView view) {
        this.model = model;
        this.view = view;

        bind();
    }

    private void bind() {
        view.imageProperty().bind(model.imageProperty());
    }
}