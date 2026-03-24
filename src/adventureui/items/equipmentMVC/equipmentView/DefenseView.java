package adventureui.items.equipmentMVC.equipmentView;

import javafx.scene.control.Label;

public class DefenseView extends Label implements mvc.View {
    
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
