package adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;

public class AttackCommandView extends Button {

    public AttackCommandView(String text, boolean enabled) {
        super(text);
        setDisable(!enabled);

        setPrefWidth(120);
        setPrefHeight(40);
    }

    public void hideButton() {
        setManaged(false);
        setVisible(false);
        setDisable(true);
    }

    public void showButton() {
        setManaged(true);
        setVisible(true);
        setDisable(false);
    }

    private void popup(Alert.AlertType type, String msg) {
        Alert a = new Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void displayInvalidTarget() {
        popup(Alert.AlertType.ERROR, "Cible invalide : aucun monstre sélectionné / déjà mort.");
    }

    public void displayMonsterDefeated(int xp) {
        popup(Alert.AlertType.INFORMATION, "Monstre vaincu ! +" + xp + " XP");
    }

    public void displayHeroDead() {
        popup(Alert.AlertType.ERROR, "Vous êtes mort...");
    }
}