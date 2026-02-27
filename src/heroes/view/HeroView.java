package heroes.view;

import javafx.scene.layout.VBox;
import heroes.model.HeroesModel;

public class HeroView extends VBox {

    private final NameView nameView = new NameView();
    private final HealthBarView healthBar = new HealthBarView();
    private final ResourceBarView resourceBar = new ResourceBarView();
    private final XPBarView xpBar = new XPBarView();
    private final AttackView attackView = new AttackView();
    private final LocationView locationView = new LocationView();

    public HeroView() {
        setSpacing(10);
        getChildren().addAll(
                nameView,
                healthBar,
                resourceBar,
                xpBar,
                attackView,
                locationView
        );
    }

    public void bind(HeroesModel hero) {
        nameView.bind(hero);
        healthBar.bind(hero);
        resourceBar.bind(hero);
        xpBar.bind(hero);
        attackView.bind(hero);
        locationView.bind(hero);
    }
}