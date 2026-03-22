package adventureui.combatantsmvc.heroesmvc.heroesview;

import javafx.scene.control.Label;

public class LocationView extends Label implements mvc.View {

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