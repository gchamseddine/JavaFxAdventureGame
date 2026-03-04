package heroes.controller;

import heroes.model.HeroesModel;
import heroes.view.HealthBarView;
import javafx.beans.binding.Bindings;

public class HealthBarController {

    private final HeroesModel model;
    private final HealthBarView view;

    public HealthBarController(HeroesModel model, HealthBarView view) {
        this.model = model;
        this.view = view;

        bind();
    }

    private void bind() {
        view.getTextLabel().textProperty().bind(
                Bindings.format("HP : %d / %d",
                        model.hpProperty(),
                        model.maxHpProperty())
        );

        view.getBar().progressProperty().bind(
                Bindings.createDoubleBinding(
                        () -> {
                            int hp = model.hpProperty().get();
                            int maxHp = model.maxHpProperty().get();

                            if (maxHp == 0) {
                                return 0.0;
                            }
                            return (double) hp / maxHp;
                        },
                        model.hpProperty(),
                        model.maxHpProperty()
                )
        );
    }
}