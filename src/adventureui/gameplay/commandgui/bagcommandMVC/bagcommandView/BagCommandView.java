package adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView;

import javafx.scene.control.Button;

public class BagCommandView extends Button implements mvc.View {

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