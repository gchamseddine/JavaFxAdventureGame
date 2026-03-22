package adventureui.combatantsmvc.heroesmvc.heroesview;

import adventureui.combatantsmvc.combatantsview.CombatantView;

public class HeroView extends CombatantView {

    private final ResourceBarView resourceBar;
    private final XPBarView xpBar;
    private final TotalAttackView totalAttackView;
    private final LocationView locationView;

    public HeroView() {
        super();

        this.resourceBar = new ResourceBarView();
        this.xpBar = new XPBarView();
        this.totalAttackView = new TotalAttackView();
        this.locationView = new LocationView();

        getChildren().addAll(
            resourceBar,
            xpBar,
            totalAttackView,
            locationView
        );
    }

    public ResourceBarView getResourceBar() {
        return resourceBar;
    }

    public XPBarView getXpBar() {
        return xpBar;
    }

    public TotalAttackView getTotalAttackView() {
        return totalAttackView;
    }

    public LocationView getLocationView() {
        return locationView;
    }
}