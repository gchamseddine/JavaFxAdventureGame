package launcherfx;

import adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandView.HallOfFameCommandView;
import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandView.LanguageCommandView;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import languagesettings.GeneralLanguageSettings;
import mvc.View;

public class ModeSelectorView extends VBox implements View {

    private final Label titleLabel = new Label();

    private final Button consoleButton = new Button();
    private final Button graphicButton = new Button();

    private final LanguageCommandView languageButton = new LanguageCommandView();
    private final Button configButton = new Button();
    private final HallOfFameCommandView hallButton = new HallOfFameCommandView();
    private final Button authorsButton = new Button("Authors");
    private final QuitCommandView quitButton = new QuitCommandView();

    public ModeSelectorView() {
        setSpacing(14);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #0a0a1a;");

        titleLabel.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 18; -fx-font-weight: bold;");
        titleLabel.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.text("launcher.title"),
                GeneralLanguageSettings.currentLanguageProperty()
            )
        );

        consoleButton.setPrefWidth(300);
        consoleButton.setPrefHeight(55);
        consoleButton.setStyle("-fx-background-color: #2a2a5a; -fx-text-fill: #ffffff; -fx-cursor: hand;");
        consoleButton.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.text("launcher.option_console"),
                GeneralLanguageSettings.currentLanguageProperty()
            )
        );

        graphicButton.setPrefWidth(300);
        graphicButton.setPrefHeight(55);
        graphicButton.setStyle("-fx-background-color: #2a5a2a; -fx-text-fill: #ffffff; -fx-cursor: hand;");
        graphicButton.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.text("launcher.option_graphic"),
                GeneralLanguageSettings.currentLanguageProperty()
            )
        );

        languageButton.setPrefWidth(110);
        configButton.setPrefWidth(110);
        configButton.setPrefHeight(40);
        configButton.setStyle("-fx-background-color: #dddddd; -fx-text-fill: black;");
        configButton.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.text("launcher.config"),
                GeneralLanguageSettings.currentLanguageProperty()
            )
        );

        hallButton.setPrefWidth(130);
        authorsButton.setPrefWidth(100);
        quitButton.setPrefWidth(90);

        authorsButton.setPrefHeight(40);
        authorsButton.setStyle( "-fx-background-color: #dddddd; " + "-fx-text-fill: black;");
        authorsButton.setText("AUTHORS");

        HBox bottomBar = new HBox(10, languageButton, configButton, hallButton, authorsButton, quitButton);
        bottomBar.setAlignment(Pos.CENTER);

        getChildren().addAll(titleLabel, consoleButton, graphicButton, bottomBar);
    }

    public Button getConsoleButton() {
        return consoleButton;
    }

    public Button getGraphicButton() {
        return graphicButton;
    }

    public LanguageCommandView getLanguageButton() {
        return languageButton;
    }

    public HallOfFameCommandView getHallButton() {
        return hallButton;
    }

    public Button getConfigButton() {
        return configButton;
    }

    public Button getAuthorsButton() {
        return authorsButton;
    }

    public QuitCommandView getQuitButton() {
        return quitButton;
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