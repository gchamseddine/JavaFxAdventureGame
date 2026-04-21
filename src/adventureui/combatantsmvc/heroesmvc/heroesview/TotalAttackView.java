package adventureui.combatantsmvc.heroesmvc.heroesview;

import javafx.scene.control.Label;
import mvc.View;

public class TotalAttackView extends Label implements View {
    public TotalAttackView() {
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