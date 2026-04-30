package adventureui.gameplay.commandgui.usecommandmvc.usecommandView;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.View;

public class UseCommandView extends Button implements View {

    public UseCommandView() {
        super("USE");
        setPrefWidth(80);
        setPrefHeight(30);
    }

    private void popup(Alert.AlertType type, String msg) {
        Alert a = new Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void displayUseSuccess(String itemName) {
        popup(Alert.AlertType.INFORMATION,
            GeneralLanguageSettings.format("use.used", itemName));
    }

    public void displayEquipSuccess(String itemName) {
        popup(Alert.AlertType.INFORMATION,
            GeneralLanguageSettings.format("use.equipped", itemName));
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