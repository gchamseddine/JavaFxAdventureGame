package adventureui.gameenginemvc.gameengineview;

import javafx.scene.layout.BorderPane;

public class UiGameEngineView extends BorderPane implements mvc.View {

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

