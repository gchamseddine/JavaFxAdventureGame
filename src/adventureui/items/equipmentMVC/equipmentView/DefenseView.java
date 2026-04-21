package adventureui.items.equipmentMVC.equipmentView;

import javafx.scene.control.Label;
import mvc.View;

public class DefenseView extends Label implements View {
    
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
