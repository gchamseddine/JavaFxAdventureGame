package heroes.view;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Label;
import heroes.model.HeroesModel;

public class LocationView extends Label {

    public void bind(HeroesModel hero) {
        textProperty().bind(
                Bindings.format("Location: %s", hero.locationProperty())
        );
    }
}