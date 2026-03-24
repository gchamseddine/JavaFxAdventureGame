package adventureui.items.weaponsMVC.weaponsView;

import javafx.scene.control.Label;

public class AttackView extends Label implements mvc.View {
    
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
