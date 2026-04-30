package launcherfx;

import adventureui.gameenginemvc.gameenginecontroller.UiGameEngineController;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel;
import adventureui.gameenginemvc.gameengineview.UiGameEngineView;
import adventuretextui.gameenginemvc.gameenginecontroller.TextGameEngineController;
import adventuretextui.gameenginemvc.gameenginemodel.TextGameEngineModel;
import adventuretextui.gameenginemvc.gameengineview.TextGameEngineView;
import audio.BackgroundMusic;
import gameMVC.controller.GameController;
import gameMVC.model.GameModel;
import gameMVC.view.GameView;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.ChoiceDialog;
import javafx.stage.Stage;
import languagesettings.GeneralLanguageSettings;
import mvc.Controller;

import java.util.Arrays;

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
        view.getConfigButton().setOnAction(e -> openConfigDialog());

        stage.setTitle("Game Launcher");
        stage.setScene(new Scene(view, 420, 260));
        stage.show();
    }

    private void startConsoleAndExit(Stage stage) {
        // On ferme la fenetre JavaFX, puis on lance la boucle console.
        stage.close();
        Platform.exit();
        new Thread(() -> new TextGameEngineController(new TextGameEngineModel(), new TextGameEngineView()).start())
                .start();
    }

    private void startGraphic(Stage stage) {
        // Demarre le moteur UI (JavaFX) directement.
        UiGameEngineModel engineModel = new UiGameEngineModel();
        UiGameEngineView engineView = new UiGameEngineView();
        UiGameEngineController engine = new UiGameEngineController(engineModel, engineView);
        ModeSelectorModel.ResolutionPreset preset = model.getResolutionPreset();
        if (preset == null) preset = ModeSelectorModel.ResolutionPreset.FULLSCREEN;
        engine.start(stage, preset.getWidth(), preset.getHeight(), preset.isMaximized());

        BackgroundMusic.startLoop(0.25);
        stage.setOnHidden(ev -> BackgroundMusic.stop());
    }

    private void openConfigDialog() {
        ModeSelectorModel.ResolutionPreset current = model.getResolutionPreset();
        if (current == null) current = ModeSelectorModel.ResolutionPreset.FULLSCREEN;

        ChoiceDialog<ModeSelectorModel.ResolutionPreset> d = new ChoiceDialog<>(
            current,
            Arrays.asList(ModeSelectorModel.ResolutionPreset.values())
        );
        d.setTitle(GeneralLanguageSettings.text("launcher.config.title"));
        d.setHeaderText(GeneralLanguageSettings.text("launcher.config.header"));
        d.setContentText(GeneralLanguageSettings.text("launcher.config.content"));

        ModeSelectorModel.ResolutionPreset chosen = d.showAndWait().orElse(null);
        if (chosen != null) {
            model.setResolutionPreset(chosen);
        }
    }
}

