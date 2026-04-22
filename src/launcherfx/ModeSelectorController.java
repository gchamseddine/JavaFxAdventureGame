package launcherfx;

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
import javafx.stage.Stage;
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

        stage.setTitle("Game Launcher");
        stage.setScene(new Scene(view, 420, 260));
        stage.show();
    }

    private void startConsoleAndExit(Stage stage) {
        // Close JavaFX window then run console loop.
        stage.close();
        Platform.exit();
        new Thread(() -> new TextGameEngineController(new TextGameEngineModel(), new TextGameEngineView()).start())
                .start();
    }

    private void startGraphic(Stage stage) {
        // Start the existing JavaFX game UI inside the same Application (no relaunch()).
        GameModel model = new GameModel();
        GameView view = new GameView();
        GameController controller = new GameController(model, view);
        controller.start();

        BorderPane rootPane = new BorderPane();
        rootPane.setCenter(view);

        stage.setTitle("Colossal Cave Adventure");
        stage.setScene(new Scene(rootPane, 640, 700));
        stage.show();

        BackgroundMusic.startLoop(0.25);
        stage.setOnHidden(ev -> BackgroundMusic.stop());
    }
}

