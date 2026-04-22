package launcherfx;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        new ModeSelectorController(new ModeSelectorModel(), new ModeSelectorView()).start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

