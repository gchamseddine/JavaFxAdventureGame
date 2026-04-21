package adventureui.gameplay.commandgui.usecommandmvc.usecommandView;

import javafx.scene.control.Button;
import mvc.View;

public class UseCommandView extends Button implements View {

    public UseCommandView() {
        super("USE");
        setPrefWidth(80);
        setPrefHeight(30);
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