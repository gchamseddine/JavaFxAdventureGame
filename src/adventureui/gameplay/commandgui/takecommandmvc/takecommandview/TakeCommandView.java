package adventureui.gameplay.commandgui.takecommandmvc.takecommandview;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.View;

public class TakeCommandView extends Button implements View {

    public TakeCommandView() {
        super("TAKE");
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

    private void popup(Alert.AlertType type, String msg) {
        Alert a = new Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void displayNoItemHere() {
        popup(Alert.AlertType.ERROR, GeneralLanguageSettings.text("take.no_item_here"));
    }

    public void displayTakeSuccess(String itemName) {
        popup(Alert.AlertType.INFORMATION, GeneralLanguageSettings.format("take.taken", itemName));
    }
}