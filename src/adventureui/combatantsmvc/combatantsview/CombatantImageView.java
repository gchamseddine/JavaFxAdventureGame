package adventureui.combatantsmvc.combatantsview;

import javafx.scene.image.ImageView;
import mvc.View;

public class CombatantImageView extends ImageView implements View{

    public CombatantImageView() {
        setFitWidth(140);
        setFitHeight(140);
        setPreserveRatio(true);
        setSmooth(true);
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