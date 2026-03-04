package heroes.view;

import javafx.scene.layout.VBox;

public class HeroView extends VBox {

    private final HeroImageView imageView = new HeroImageView();
    private final NameView nameView = new NameView();
    private final HealthBarView healthBar = new HealthBarView();
    private final ResourceBarView resourceBar = new ResourceBarView();
    private final XPBarView xpBar = new XPBarView();
    private final AttackView attackView = new AttackView();
    private final LocationView locationView = new LocationView();

    public HeroView() {
        setSpacing(10);
        getChildren().addAll(
                imageView,
                nameView,
                healthBar,
                resourceBar,
                xpBar,
                attackView,
                locationView
        );
    }

    public HeroImageView getImageView() {
        return imageView;
    }

    public NameView getNameView() {
        return nameView;
    }

    public HealthBarView getHealthBar() {
        return healthBar;
    }

    public ResourceBarView getResourceBar() {
        return resourceBar;
    }

    public XPBarView getXpBar() {
        return xpBar;
    }

    public AttackView getAttackView() {
        return attackView;
    }

    public LocationView getLocationView() {
        return locationView;
    }
}