package adventureui.items.bagMVC.bagController;

import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.bagMVC.bagView.BagContentsView;
import mvc.Controller;

public class BagContentsController extends Controller {

    private final BagModel model;
    private final BagContentsView view;

    public BagContentsController(BagModel model, BagContentsView view) {
        super(model, view);
        this.model = model;
        this.view = view;

        //view.textProperty().bind(model.contentsProperty());
    }
}