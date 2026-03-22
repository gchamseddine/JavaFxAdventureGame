package adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview;

import javafx.scene.control.Button;

public class QuitCommandView extends Button implements mvc.View {

    public QuitCommandView() {
        super("QUIT");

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
}