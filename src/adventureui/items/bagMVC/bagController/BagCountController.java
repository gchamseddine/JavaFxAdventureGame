package adventureui.items.bagMVC.bagController;

import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.bagMVC.bagView.BagCountView;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class BagCountController extends Controller {

    private final BagModel model;
    private final BagCountView view;

    public BagCountController(BagModel model, BagCountView view) {
        super(model, view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
            Bindings.format("%s items", model.itemCountProperty())
        );
    }
}