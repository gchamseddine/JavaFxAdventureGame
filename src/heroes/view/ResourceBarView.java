package heroes.view;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import heroes.model.HeroesModel;

public class ResourceBarView extends VBox {

    private final Label text = new Label();
    private final ProgressBar bar = new ProgressBar();

    public ResourceBarView() {
        setSpacing(3);
        bar.setPrefWidth(200);
        getChildren().addAll(text, bar);
    }

    public void bind(HeroesModel hero) {

        text.textProperty().bind(
                Bindings.format("%s : %d / %d",
                        hero.resourceNameProperty(),
                        hero.resourceProperty(),
                        hero.maxResourceProperty())
        );

        bar.progressProperty().bind(
            Bindings.createDoubleBinding(
                    () -> {
                        int cur = hero.resourceProperty().get();
                        int max = hero.maxResourceProperty().get();

                        if (max == 0) {
                            return 0.0;
                        } else {
                            return (double) cur / max;
                        }
                    },
                    hero.resourceProperty(),
                    hero.maxResourceProperty()
            )
        );
    }
}