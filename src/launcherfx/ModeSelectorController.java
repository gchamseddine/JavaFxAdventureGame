package launcherfx;

import adventureui.gameenginemvc.gameenginecontroller.UiGameEngineController;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel;
import adventureui.gameenginemvc.gameengineview.UiGameEngineView;
import adventuretextui.gameenginemvc.gameenginecontroller.TextGameEngineController;
import adventuretextui.gameenginemvc.gameenginemodel.TextGameEngineModel;
import adventuretextui.gameenginemvc.gameengineview.TextGameEngineView;
import audio.BackgroundMusic;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Screen;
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

        // Force la fenetre a etre visible (evite l'ouverture hors ecran sur certains WM/Linux).
        Platform.runLater(() -> {
            clampStageToPrimaryScreen(stage);
            bringStageToFront(stage);
        });
    }

    private void clampStageToPrimaryScreen(Stage stage) {
        if (stage == null) return;

        Rectangle2D b = Screen.getPrimary().getVisualBounds();

        double w = stage.getWidth() > 0 ? stage.getWidth() : 420;
        double h = stage.getHeight() > 0 ? stage.getHeight() : 260;

        // Centre dans la zone visible.
        double x = b.getMinX() + Math.max(0, (b.getWidth() - w) / 2.0);
        double y = b.getMinY() + Math.max(0, (b.getHeight() - h) / 2.0);

        stage.setX(x);
        stage.setY(y);
    }

    private void bringStageToFront(Stage stage) {
        if (stage == null) return;

        try {
            stage.setIconified(false);
        } catch (Exception ignored) {
            // not supported on some platforms
        }

        // Certains WM ignorent toFront() si la fenetre n'a pas le focus.
        // Trick: alwaysOnTop -> toFront -> disable alwaysOnTop.
        boolean wasOnTop = stage.isAlwaysOnTop();
        stage.setAlwaysOnTop(true);
        stage.toFront();
        stage.requestFocus();
        stage.setAlwaysOnTop(wasOnTop);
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
        engine.start(stage);

        BackgroundMusic.startLoop(0.25);
        stage.setOnHidden(ev -> BackgroundMusic.stop());
    }
}

