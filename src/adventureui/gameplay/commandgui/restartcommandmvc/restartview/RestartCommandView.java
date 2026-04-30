package adventureui.gameplay.commandgui.restartcommandmvc.restartview;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.View;

public class RestartCommandView extends VBox implements View {

    private final Button restartButton = new Button("RESTART");
    private final Label hintLabel = new Label("restartButton.textProperty().bind(\n" + //
                "        Bindings.createStringBinding(\n" + //
                "            () -> GeneralLanguageSettings.text(\"restart.title\"),\n" + //
                "            GeneralLanguageSettings.currentLanguageProperty()\n" + //
                "        )\n" + //
                "    );"
            );

    public RestartCommandView() {
        setSpacing(6);
        setPadding(new Insets(8));
        setStyle("-fx-background-color: rgba(255,255,255,0.03); -fx-border-color: #4a4a8a; -fx-border-width: 1;");

        Label title = new Label("RESTART");
        title.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");

        restartButton.setStyle("-fx-background-color: #7a2a2a; -fx-text-fill: white; -fx-cursor: hand;");

        hintLabel.setStyle("-fx-text-fill: #cccccc;");
        hintLabel.setWrapText(true);

        getChildren().addAll(title, restartButton, hintLabel);
    }

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
    }

    public Button getRestartButton() {
        return restartButton;
    }

    public void displayRestartFailed(String message) {
        System.out.println(
            GeneralLanguageSettings.format("restart.failed", message)
        );
    }

    public void displayRestarting() {
        System.out.println(
            GeneralLanguageSettings.text("restart.restarting")
        );
    }

    public void displayRestarted() {
        System.out.println(
            GeneralLanguageSettings.text("restart.done")
        );
    }
}

