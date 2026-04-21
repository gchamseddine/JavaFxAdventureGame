package adventureui.items.bagMVC.bagView;

import javafx.scene.layout.FlowPane;

public class BagItemsView extends FlowPane implements mvc.View {

    public BagItemsView() {
        setHgap(15);
        setVgap(15);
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
