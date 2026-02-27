package heroes.view;
import javafx.scene.control.Label;
import heroes.model.HeroesModel;

public class NameView extends Label {

    public void bind(HeroesModel hero) {
        textProperty().bind(hero.nameProperty());
    }
}