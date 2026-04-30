package adventureui.gameplay.commandgui.languagecommandmvc.languagecommandView;

import javafx.scene.control.Button;
import mvc.View;

public class LanguageCommandView extends Button implements View {

    public LanguageCommandView() {
        super("LANGUAGE");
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