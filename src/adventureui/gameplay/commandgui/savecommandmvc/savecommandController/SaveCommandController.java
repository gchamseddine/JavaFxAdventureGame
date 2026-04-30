package adventureui.gameplay.commandgui.savecommandmvc.savecommandController;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.savecommandmvc.savecommandModel.SaveCommandModel;
import adventureui.gameplay.commandgui.savecommandmvc.savecommandView.SaveCommandView;
import gamemapMVC.model.GameMapModel;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import locationMVC.model.LocationModel;
import mvc.Controller;
import oldgame.domain.location.Location;
import persistence.uiobjects.UiObjectPersistence;

import java.io.File;
import java.util.List;

public class SaveCommandController extends Controller {

    private final SaveCommandModel model;
    private final SaveCommandView view;
    private final HeroesModel heroModel;
    private final GameMapModel mapModel;
    private final LocationModel locationModel;
    private final Stage ownerStage;

    public SaveCommandController(
            SaveCommandModel model,
            SaveCommandView view,
            HeroesModel heroModel,
            GameMapModel mapModel,
            LocationModel locationModel,
            Stage ownerStage
    ) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.heroModel = heroModel;
        this.mapModel = mapModel;
        this.locationModel = locationModel;
        this.ownerStage = ownerStage;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> saveAction());
    }

    private void saveAction() {
        if (heroModel == null || mapModel == null) {
            view.displayMissingState();
            return;
        }

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save Game");
        chooser.setInitialFileName("save.json");

        File file = chooser.showSaveDialog(ownerStage);

        if (file == null) {
            return;
        }

        model.setFileName(file.getAbsolutePath());
        model.run();

        List<Location> allLocations = mapModel.getAllLocations();

        boolean ok = UiObjectPersistence.save(
            model.getFileName(),
            heroModel.getHero(),
            allLocations,
            locationModel == null ? -1 : locationModel.getPlayerRow(),
            locationModel == null ? -1 : locationModel.getPlayerCol()
        );

        if (ok) {
            view.displaySaved(file.getAbsolutePath());
        } else {
            view.displaySaveFailed(file.getAbsolutePath());
        }

        model.reset();
    }

    @Override
    public SaveCommandModel getModel() {
        return model;
    }

    @Override
    public SaveCommandView getView() {
        return view;
    }
}
