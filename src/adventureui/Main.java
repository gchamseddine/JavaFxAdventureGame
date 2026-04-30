package adventureui;

import adventureui.gameenginemvc.gameenginecontroller.UiGameEngineController;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel;
import adventureui.gameenginemvc.gameengineview.UiGameEngineView;
import audio.BackgroundMusic;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Point d'entree pour lancer directement le mode graphique (JavaFX),
 * sans passer par le launcher.
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        UiGameEngineModel engineModel = new UiGameEngineModel();
        UiGameEngineView engineView = new UiGameEngineView();
        UiGameEngineController engine = new UiGameEngineController(engineModel, engineView);
        engine.start(stage);

        BackgroundMusic.startLoop(0.25);
        stage.setOnHidden(ev -> BackgroundMusic.stop());
    }

    public static void main(String[] args) {
        launch(args);
    }
}

