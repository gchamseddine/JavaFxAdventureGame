package adventureui.gameplay.commandgui.restartcommandmvc.restartview;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import languagesettings.GeneralLanguageSettings;
import mvc.View;

public class RestartCommandView extends Button implements View {

    public RestartCommandView() {
        super("RESTART");
        setPrefWidth(120);
        setPrefHeight(40);
    }

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
        setDisable(true);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
        setDisable(false);
    }

    public void displayRestartFailed(String message) {
        popup(Alert.AlertType.ERROR, GeneralLanguageSettings.format("restart.failed", message));
    }

    public void displayRestarting() {
        popup(Alert.AlertType.INFORMATION, GeneralLanguageSettings.text("restart.restarting"));
    }

    public void displayRestarted() {
        popup(Alert.AlertType.INFORMATION, GeneralLanguageSettings.text("restart.done"));
    }

    private void popup(Alert.AlertType type, String msg) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

