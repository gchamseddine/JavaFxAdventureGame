package adventureui.items.itemView;

import javafx.scene.control.Label;;

public class NameView extends Label implements mvc.View{
    public NameView() {
        setStyle("-fx-font-size: 10px; -fx-font-weight: bold;");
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
