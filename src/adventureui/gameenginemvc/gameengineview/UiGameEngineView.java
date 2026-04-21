package adventureui.gameenginemvc.gameengineview;

import javafx.scene.layout.BorderPane;
import mvc.View;

public class UiGameEngineView extends BorderPane implements View {

    public UiGameEngineView() {
        // Root layout for hero/monster panels and command bar.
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
