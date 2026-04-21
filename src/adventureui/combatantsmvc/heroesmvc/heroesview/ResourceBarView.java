package adventureui.combatantsmvc.heroesmvc.heroesview;

import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import mvc.View;

public class ResourceBarView extends VBox implements View {

    private final Label textLabel = new Label();
    private final ProgressBar bar = new ProgressBar();

    public ResourceBarView() {
        getChildren().addAll(textLabel, bar);
    }

    public Label getTextLabel() {
        return textLabel;
    }

    public ProgressBar getBar() {
        return bar;
    }

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
        setDisable(true);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
        setDisable(false);
    }
}