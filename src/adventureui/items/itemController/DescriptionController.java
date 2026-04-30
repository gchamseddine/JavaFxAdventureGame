package adventureui.items.itemController;

import adventureui.items.itemModel.ItemModel;
import adventureui.items.itemView.DescriptionView;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class DescriptionController extends Controller {

    private final ItemModel model;
    private final DescriptionView view;

    public DescriptionController(ItemModel model, DescriptionView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.itemDescription(model.domainItem()),
                GeneralLanguageSettings.currentLanguageProperty()
            )
        );
    }
}