package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.ItemView;

public class ItemController {
    private final ItemModel model;
    private final ItemView view;

    private final NameController nameController;
    private final DescriptionController descriptionController;
    private final ItemImageController imageController;

    public ItemController(ItemModel model, ItemView view) {
        this.model = model;
        this.view = view;

        this.nameController = new NameController(model, view.getNameView());
        this.descriptionController = new DescriptionController(model, view.getDescriptionView());
        this.imageController = new ItemImageController(model, view.getImageView());
    }

    public ItemModel getItemModel() {
        return model;
    }

    public ItemView getItemView() {
        return view;
    }
}