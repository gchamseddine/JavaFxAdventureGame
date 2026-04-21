package adventureui.combatantsmvc.heroesmvc.heroesview;

import javafx.scene.control.Label;
import mvc.View;

public class LocationView extends Label implements View {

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