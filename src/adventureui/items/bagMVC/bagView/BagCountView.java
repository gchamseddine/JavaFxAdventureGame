package adventureui.items.bagMVC.bagView;

import javafx.scene.control.Label;

public class BagCountView extends Label implements mvc.View {

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
    }
}