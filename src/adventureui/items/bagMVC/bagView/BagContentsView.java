package adventureui.items.bagMVC.bagView;

import javafx.scene.control.Label;
import mvc.View;

public class BagContentsView extends Label implements View {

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