package adventureui.combatantsmvc.monstersmvc.monstersview;

import javafx.scene.control.Label;
import mvc.View;

public class MonsterXPRewardView extends Label implements View {


    public MonsterXPRewardView() {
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