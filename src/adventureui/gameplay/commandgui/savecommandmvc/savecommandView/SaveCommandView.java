package adventureui.gameplay.commandgui.savecommandmvc.savecommandView;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import languagesettings.GeneralLanguageSettings;
import mvc.View;

public class SaveCommandView extends Button implements View {

    public SaveCommandView() {
        super("SAVE");

        setPrefWidth(120);
        setPrefHeight(40);
    }

    private void popup(Alert.AlertType type, String msg) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public void displaySaved(String path) {
        popup(Alert.AlertType.INFORMATION,
            GeneralLanguageSettings.format("save.ok", path));
    }

    public void displaySaveFailed(String path) {
        popup(Alert.AlertType.ERROR,
            GeneralLanguageSettings.format("save.failed", path));
    }

    public void displayMissingState() {
        popup(Alert.AlertType.ERROR,
            GeneralLanguageSettings.text("save.missing_state"));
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
}
