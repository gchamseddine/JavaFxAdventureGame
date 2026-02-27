package heroes.view;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import heroes.model.HeroesModel;

public class XPBarView extends VBox {

    private final Label text = new Label();
    private final ProgressBar bar = new ProgressBar();

    public XPBarView() {
        setSpacing(3);
        bar.setPrefWidth(200);
        getChildren().addAll(text, bar);
    }

    public void bind(HeroesModel hero) {

        text.textProperty().bind(
                Bindings.format("XP : %d / %d",
                        hero.xpProperty(),
                        hero.levelProperty().multiply(100))
        );

       // La lambda () -> { ... } définit la formule de calcul de la progression sans methode.
       // JavaFX recalculera automatiquement cette valeur lorsque xp ou level changent. 
       bar.progressProperty().bind(
                Bindings.createDoubleBinding(
                        () -> {
                            int xp = hero.xpProperty().get();
                            int needed = hero.levelProperty().get() * 100;

                            if (needed == 0) {
                                return 0.0;
                            } else {
                                return (double) xp / needed;
                            }
                        },
                        hero.xpProperty(),
                        hero.levelProperty()
                )
        );
    }
}