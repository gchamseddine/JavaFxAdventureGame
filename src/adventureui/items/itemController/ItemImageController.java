package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.ItemImageView;
import mvc.Controller;

public class ItemImageController extends Controller {

    private final ItemModel model;
    private final ItemImageView view;

    public ItemImageController(ItemModel model, ItemImageView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        bind();
    }

    private void bind() {
        view.imageProperty().bind(model.imageProperty());
    }
}