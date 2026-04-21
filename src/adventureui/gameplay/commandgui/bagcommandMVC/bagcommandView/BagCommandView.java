package adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView;

import javafx.scene.control.Button;
import mvc.View;

public class BagCommandView extends Button implements View {

    public BagCommandView() {
        super("BAG");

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