package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.NameView;

public class NameController extends mvc.Controller {

    private final ItemModel model;
    private final NameView view;

    public NameController(ItemModel model, NameView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.nameProperty());
    }
}