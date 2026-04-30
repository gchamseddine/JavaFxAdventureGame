package adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import languagesettings.GeneralLanguageSettings;
import mvc.View;

public class AttackCommandView extends Button implements View {

    public AttackCommandView(String text, boolean enabled) {
        super(text);
        setDisable(!enabled);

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

    public void displayInvalidTarget() {
        popup(Alert.AlertType.ERROR,
            GeneralLanguageSettings.text("attack.no_monster"));
    }

    public void displayMonsterDefeated(int xp) {
        popup(Alert.AlertType.INFORMATION,
            GeneralLanguageSettings.format("monster.xp_reward", xp));
    }

        public void displayHeroDead() {
        popup(Alert.AlertType.ERROR,
            GeneralLanguageSettings.format("attack.hero_dead"));
    }
}