package locationMVC;

import audio.BackgroundMusic;
import gameMVC.controller.GameController;
import gameMVC.model.GameModel;
import gameMVC.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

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
        stage.setOnHidden(e -> BackgroundMusic.stop());
    }

    public static void main(String[] args) {
        launch(args);
    }
}