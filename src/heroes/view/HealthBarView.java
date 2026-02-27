package heroes.view;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import heroes.model.HeroesModel;

public class HealthBarView extends VBox {

    private final Label text = new Label();
    private final ProgressBar bar = new ProgressBar();

    public HealthBarView() {
        setSpacing(3);
        bar.setPrefWidth(200);
        getChildren().addAll(text, bar);
    }

    public void bind(HeroesModel hero) {

        text.textProperty().bind(
                Bindings.format("HP : %d / %d",
                        hero.hpProperty(),
                        hero.maxHpProperty())
        );

        bar.progressProperty().bind(
            Bindings.createDoubleBinding(
                    () -> {
                        int hp = hero.hpProperty().get();
                        int maxHp = hero.maxHpProperty().get();

                        if (maxHp == 0) {
                            return 0.0;
                        } else {
                            return (double) hp / maxHp;
                        }
                    },
                    hero.hpProperty(),
                    hero.maxHpProperty()
            )
        );
    }
}