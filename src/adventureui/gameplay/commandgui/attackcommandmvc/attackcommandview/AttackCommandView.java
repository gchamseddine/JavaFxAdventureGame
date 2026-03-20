package adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class AttackCommandView extends VBox {

    private final Button key;

    public AttackCommandView(String text, boolean enabled, Button button) {
        this.key = button;
        this.key.setText(text);
        this.key.setDisable(!enabled);

        setSpacing(6);
        getChildren().add(key);
    }

    public Button getKey() {
        return key;
    }

    // ---------------- Button visibility ----------------

    public void hideButton() {
        key.setManaged(false);
        key.setVisible(false);
        key.setDisable(true);
    }

    public void showButton() {
        key.setManaged(true);
        key.setVisible(true);
        key.setDisable(false);
    }

    // ---------------- Popups ----------------

    private void popup(AlertType type, String msg) {
        Alert a = new Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void displayInvalidTarget() {
        popup(AlertType.ERROR, "Cible invalide : aucun monstre sélectionné / déjà mort.");
    }

    public void displayMonsterDefeated(int xp) {
        popup(AlertType.INFORMATION, "Monstre vaincu ! +" + xp + " XP");
    }

    public void displayHeroDead() {
        popup(AlertType.ERROR, "Vous êtes mort...");
    }
}