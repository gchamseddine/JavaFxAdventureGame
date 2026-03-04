package heroes.controller;

import heroes.model.HeroesModel;
import heroes.view.AttackView;
import javafx.beans.binding.Bindings;

public class AttackController {

    private final HeroesModel model;
    private final AttackView view;

    public AttackController(HeroesModel model, AttackView view) {
        this.model = model;
        this.view = view;

        view.textProperty().bind(
            Bindings.format("Attack: %d", model.totalAttackProperty())
        );
    }
}