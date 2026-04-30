package adventureui.gameplay.commandgui.bagcommandMVC.bagcommandController;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandModel.BagCommandModel;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView.BagCommandView;
import adventureui.items.bagMVC.bagController.BagController;
import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.bagMVC.bagView.BagView;
import oldgame.domain.character.combatants.heroes.Heroes;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import mvc.Controller;

public class BagCommandController extends Controller {

    private final BagCommandModel model;
    private final BagCommandView view;
    private final Stage ownerStage;
    private final BagModel bagModel;
    private final Heroes heroDomain;
    private final HeroesModel heroModel;

    public BagCommandController(
            BagCommandModel model,
            BagCommandView view,
            Stage ownerStage,
            BagModel bagModel,
            Heroes heroDomain,
            HeroesModel heroModel
    ) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.ownerStage = ownerStage;
        this.bagModel = bagModel;
        this.heroDomain = heroDomain;
        this.heroModel = heroModel;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> onBagClicked());
    }

    private void onBagClicked() {
        model.run();
        bagModel.syncBagProps();

        BagView popupBagView = new BagView();
        BagController bagController = new BagController(bagModel, popupBagView);
        bagController.setUseContext(heroDomain, heroModel);
        bagController.refreshBagView();

        Stage bagStage = new Stage();
        bagStage.initOwner(ownerStage);
        bagStage.initModality(Modality.WINDOW_MODAL);
        bagStage.setTitle("Bag");

        Button okButton = new Button("OK");
        okButton.setOnAction(e -> bagStage.close());

        HBox buttonBar = new HBox(okButton);
        buttonBar.setStyle("-fx-alignment: center;");

        VBox root = new VBox(10, popupBagView, buttonBar);
        root.setStyle("-fx-padding: 10;");

        bagStage.setScene(new Scene(root, 700, 400));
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