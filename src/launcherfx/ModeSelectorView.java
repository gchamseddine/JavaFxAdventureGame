package launcherfx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import languagesettings.GeneralLanguageSettings;
import mvc.View;

public class ModeSelectorView extends VBox implements View {

    private final Label titleLabel = new Label();
    private final Button consoleButton = new Button();
    private final Button graphicButton = new Button();

    public ModeSelectorView() {
        setSpacing(12);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #0a0a1a;");

        titleLabel.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 18; -fx-font-weight: bold;");

        consoleButton.setPrefWidth(240);
        consoleButton.setPrefHeight(44);
        consoleButton.setStyle("-fx-background-color: #2a2a5a; -fx-text-fill: #ffffff; -fx-cursor: hand;");

        graphicButton.setPrefWidth(240);
        graphicButton.setPrefHeight(44);
        graphicButton.setStyle("-fx-background-color: #2a5a2a; -fx-text-fill: #ffffff; -fx-cursor: hand;");

        refreshTexts();
        getChildren().addAll(titleLabel, consoleButton, graphicButton);
    }

    public void refreshTexts() {
        titleLabel.setText(GeneralLanguageSettings.text("launcher.title"));
        consoleButton.setText(GeneralLanguageSettings.text("launcher.option_console"));
        graphicButton.setText(GeneralLanguageSettings.text("launcher.option_graphic"));
    }

    public Button getConsoleButton() {
        return consoleButton;
    }

    public Button getGraphicButton() {
        return graphicButton;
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
}

