package adventureui.items.itemView;

import javafx.scene.image.ImageView;
import mvc.View;

public class ItemImageView extends ImageView implements View {

    public ItemImageView() {
        setFitWidth(64);
        setFitHeight(64);
        setPreserveRatio(true);
        setSmooth(true);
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