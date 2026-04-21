package adventureui.combatantsmvc.heroesmvc.heroesview;

import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import mvc.View;

public class XPBarView extends VBox implements View{

    private final Label text = new Label();
    private final ProgressBar bar = new ProgressBar();

    public XPBarView() {
        setSpacing(3);
        bar.setPrefWidth(200);
        getChildren().addAll(text, bar);
    }

    public Label getTextLabel() {
        return text;
    }

    public ProgressBar getBar() {
        return bar;
    }
    
    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
    }
}