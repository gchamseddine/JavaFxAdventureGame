package adventureui.combatantsmvc.combatantsview;

import javafx.scene.control.Label;
import mvc.View;

public class NameView extends Label  implements View{
    public NameView() {
        setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        setMinWidth(200);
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