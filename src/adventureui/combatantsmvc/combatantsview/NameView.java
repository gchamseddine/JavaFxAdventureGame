package adventureui.combatantsmvc.combatantsview;

import javafx.scene.control.Label;

public class NameView extends Label  implements mvc.View{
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