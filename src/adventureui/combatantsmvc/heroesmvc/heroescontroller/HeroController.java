package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.combatantscontroller.CombatantController;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;

public class HeroController extends CombatantController {

    private final HeroesModel model;
    private final HeroView view;

    private final ResourceBarController resourceBarController;
    private final XPBarController xpBarController;
    private final TotalAttackController totalAttackController;
    private final LocationController locationController;

    public HeroController(HeroesModel model, HeroView view) {
        super(model, view);

        this.model = model;
        this.view = view;

        this.resourceBarController = new ResourceBarController(model, view.getResourceBar());
        this.xpBarController = new XPBarController(model, view.getXpBar());
        this.totalAttackController = new TotalAttackController(model, view.getTotalAttackView());
        this.locationController = new LocationController(model, view.getLocationView());

        subControllers.add(resourceBarController);
        subControllers.add(xpBarController);
        subControllers.add(totalAttackController);
        subControllers.add(locationController);
    }

    @Override
    public HeroesModel getModel() {
        return model;
    }

    @Override
    public HeroView getView() {
        return view;
    }
}