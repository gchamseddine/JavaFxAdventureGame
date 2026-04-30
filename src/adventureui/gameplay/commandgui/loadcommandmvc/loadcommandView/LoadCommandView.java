package adventureui.gameplay.commandgui.loadcommandmvc.loadcommandView;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import languagesettings.GeneralLanguageSettings;
import mvc.View;

public class LoadCommandView extends Button implements View {

    public LoadCommandView() {
        super("LOAD");
        setPrefWidth(120);
        setPrefHeight(40);
    }

    private void popup(Alert.AlertType type, String msg) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public void displayNoSave() {
        popup(Alert.AlertType.ERROR, GeneralLanguageSettings.text("load.no_save"));
    }

    public void displayLoadFailed(String reason) {
        popup(Alert.AlertType.ERROR, GeneralLanguageSettings.format("load.failed", reason));
    }

    public void displayLoadedHero(String name, int level, int hp, int maxHp, String room) {
        popup(Alert.AlertType.INFORMATION,
            GeneralLanguageSettings.format("load.loaded_hero", name, level, hp, maxHp, room));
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