package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.NameView;
import mvc.Controller;

public class NameController extends Controller {

    private final ItemModel model;
    private final NameView view;

    public NameController(ItemModel model, NameView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.nameProperty());
    }
}