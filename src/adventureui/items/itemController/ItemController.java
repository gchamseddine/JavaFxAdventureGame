package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.ItemView;
import mvc.Controller;

public class ItemController extends Controller {
    private final ItemModel model;
    private final ItemView view;

    private final NameController nameController;
    private final DescriptionController descriptionController;
    private final ItemImageController imageController;

    public ItemController(ItemModel model, ItemView view) {
        super(model, view);

        this.model = model;
        this.view = view;

        this.nameController = new NameController(model, view.getNameView());
        this.descriptionController = new DescriptionController(model, view.getDescriptionView());
        this.imageController = new ItemImageController(model, view.getImageView());

        subControllers.add(nameController);
        subControllers.add(descriptionController);
        subControllers.add(imageController);
    }

    @Override
    public ItemModel getModel() {
        return model;
    }

    @Override
    public ItemView getView() {
        return view;
    }
}