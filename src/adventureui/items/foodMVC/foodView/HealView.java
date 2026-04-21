package adventureui.items.foodMVC.foodView;

import javafx.scene.control.Label;
import mvc.View;

public class HealView extends Label implements View {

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
