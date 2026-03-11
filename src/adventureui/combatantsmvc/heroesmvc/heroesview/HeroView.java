package adventureui.combatantsmvc.heroesmvc.heroesview;

import adventureui.combatantsmvc.combatantsview.BaseAttackView;
import adventureui.combatantsmvc.combatantsview.HealthBarView;
import adventureui.combatantsmvc.combatantsview.CombatantImageView;
import adventureui.combatantsmvc.combatantsview.NameView;
import adventureui.combatantsmvc.heroesmvc.heroesview.TotalAttackView;
import javafx.scene.layout.VBox;

public class HeroView extends VBox {

    private final CombatantImageView imageView = new CombatantImageView();
    private final NameView nameView = new NameView();
    private final HealthBarView healthBar = new HealthBarView();
    private final ResourceBarView resourceBar = new ResourceBarView();
    private final XPBarView xpBar = new XPBarView();
    private final BaseAttackView attackView = new BaseAttackView();
    private final LocationView locationView = new LocationView();
    private final TotalAttackView totalAttackView = new TotalAttackView();

    public HeroView() {
        setSpacing(10);
        getChildren().addAll(
                imageView,
                nameView,
                healthBar,
                resourceBar,
                xpBar,
                attackView,
                totalAttackView,
                locationView
        );
    }

    public CombatantImageView getImageView() {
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

    public BaseAttackView getAttackView() {
        return attackView;
    }

    public TotalAttackView getTotalAttackView() {
    return totalAttackView;
    }

    public LocationView getLocationView() {
        return locationView;
    }
}