package adventureui.items.itemView;

import javafx.scene.control.Label;
import mvc.View;

public class DescriptionView extends Label implements View {
    public DescriptionView() {
        setStyle("-fx-font-size: 10px");
        setMinWidth(50);
    }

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
