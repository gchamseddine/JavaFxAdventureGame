package adventureui.combatantsmvc.heroesmvc.heroesview;

import javafx.scene.control.Label;

public class TotalAttackView extends Label implements mvc.View {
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