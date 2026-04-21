package adventureui.gameplay.commandgui.bagcommandMVC.bagcommandController;

import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandModel.BagCommandModel;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView.BagCommandView;
import adventureui.items.bagMVC.bagController.BagController;
import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.bagMVC.bagView.BagView;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import mvc.Controller;

public class BagCommandController extends Controller {

    private final BagCommandModel model;
    private final BagCommandView view;
    private final Stage ownerStage;
    private final BagModel bagModel;

    public BagCommandController(BagCommandModel model, BagCommandView view, Stage ownerStage, BagModel bagModel) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.ownerStage = ownerStage;
        this.bagModel = bagModel;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> onBagClicked());
    }

    private void onBagClicked() {
        model.run();
        bagModel.syncBagProps();

        BagView popupBagView = new BagView();
        new BagController(bagModel, popupBagView);

        Stage bagStage = new Stage();
        bagStage.initOwner(ownerStage);
        bagStage.initModality(Modality.WINDOW_MODAL);
        bagStage.setTitle("Bag");
        bagStage.setScene(new Scene(new VBox(popupBagView), 350, 250));
        bagStage.showAndWait();

        model.reset();
    }

    @Override
    public BagCommandModel getModel() {
        return model;
    }

    @Override
    public BagCommandView getView() {
        return view;
    }
}