package launcherfx;

import adventuretextui.gameenginemvc.gameenginecontroller.TextGameEngineController;
import adventuretextui.gameenginemvc.gameenginemodel.TextGameEngineModel;
import adventuretextui.gameenginemvc.gameengineview.TextGameEngineView;

import adventureui.gameenginemvc.gameenginecontroller.UiGameEngineController;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel;
import adventureui.gameenginemvc.gameengineview.UiGameEngineView;

import adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandController.HallOfFameCommandController;
import adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandModel.HallOfFameCommandModel;
import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandController.LanguageCommandController;
import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandModel.LanguageCommandModel;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandcontroller.QuitCommandController;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandmodel.QuitCommandModel;

import audio.BackgroundMusic;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import languagesettings.GeneralLanguageSettings;
import mvc.Controller;

public class ModeSelectorController extends Controller {

    private final ModeSelectorModel model;
    private final ModeSelectorView view;

    public ModeSelectorController(ModeSelectorModel model, ModeSelectorView view) {
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public ModeSelectorModel getModel() {
        return model;
    }

    @Override
    public ModeSelectorView getView() {
        return view;
    }

    public void start(Stage stage) {
        view.getConsoleButton().setOnAction(e -> startConsoleAndExit(stage));
        view.getGraphicButton().setOnAction(e -> startGraphic(stage));

        new LanguageCommandController(
            new LanguageCommandModel(),
            view.getLanguageButton(),
            stage
        );

        new HallOfFameCommandController(
            new HallOfFameCommandModel(),
            view.getHallButton()
        );

        new QuitCommandController(
            new QuitCommandModel(),
            view.getQuitButton(),
            stage
        );

        view.getAuthorsButton().setOnAction(e -> showAuthors(stage));

        stage.setTitle("Game Launcher");
        stage.setScene(new Scene(view, 560, 320));
        stage.show();
    }

    private void startConsoleAndExit(Stage stage) {
        stage.close();
        Platform.exit();

        new Thread(() ->
            new TextGameEngineController(
                new TextGameEngineModel(),
                new TextGameEngineView()
            ).start()
        ).start();
    }

    private void startGraphic(Stage stage) {
        UiGameEngineModel engineModel = new UiGameEngineModel();
        UiGameEngineView engineView = new UiGameEngineView();
        UiGameEngineController engine = new UiGameEngineController(engineModel, engineView);
        boolean started = engine.start(stage);
        if (!started) return;

        BackgroundMusic.startLoop(0.25);
        stage.setOnHidden(ev -> BackgroundMusic.stop());
    }

    private void showAuthors(Stage stage) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(stage);
        alert.setHeaderText(null);
        alert.setTitle(GeneralLanguageSettings.text("authors.title"));
        alert.setContentText(GeneralLanguageSettings.text("authors.content"));
        alert.showAndWait();
    }
}