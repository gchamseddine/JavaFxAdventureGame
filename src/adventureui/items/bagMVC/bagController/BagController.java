package adventureui.items.bagMVC.bagController;

import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.bagMVC.bagView.BagView;
import adventureui.items.itemController.ItemController;

public class BagController extends ItemController {

    private final BagModel model;
    private final BagView view;

    private final BagCountController countController;
    private final BagContentsController contentsController;

    public BagController(BagModel model, BagView view) {
        super(model, view);
        this.model = model;
        this.view = view;

        this.countController = new BagCountController(model, view.getCountView());
        this.contentsController = new BagContentsController(model, view.getContentsView());

        subControllers.add(countController);
        subControllers.add(contentsController);
    }

    @Override
    public BagModel getModel() {
        return model;
    }

    @Override
    public BagView getView() {
        return view;
    }
}