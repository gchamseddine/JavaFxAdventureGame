package heroes.view;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Label;
import heroes.model.HeroesModel;

public class AttackView extends Label {

    public void bind(HeroesModel hero) {
        textProperty().bind(
                Bindings.format("Attack: %d", hero.attackProperty())
        );
    }
}