package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.NameView;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class NameController extends Controller {

    private final ItemModel model;
    private final NameView view;

    public NameController(ItemModel model, NameView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.itemName(model.domainItem()),
                GeneralLanguageSettings.currentLanguageProperty()
            )
        );
    }
}