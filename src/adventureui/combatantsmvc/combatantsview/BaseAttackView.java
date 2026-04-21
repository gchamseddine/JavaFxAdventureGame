package adventureui.combatantsmvc.combatantsview;

import javafx.scene.control.Label;
import mvc.View;

public class BaseAttackView extends Label implements View {

  public BaseAttackView() {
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