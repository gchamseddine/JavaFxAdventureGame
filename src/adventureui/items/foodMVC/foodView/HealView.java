package adventureui.items.foodMVC.foodView;

import javafx.scene.control.Label;

public class HealView extends Label implements mvc.View {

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
