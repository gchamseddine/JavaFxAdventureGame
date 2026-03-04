package heroes.view;

import javafx.scene.image.ImageView;

public class HeroImageView extends ImageView {

    public HeroImageView() {
        setFitWidth(140);
        setFitHeight(140);
        setPreserveRatio(true);
        setSmooth(true);
    }
}