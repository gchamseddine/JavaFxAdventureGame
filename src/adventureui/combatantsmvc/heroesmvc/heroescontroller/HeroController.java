package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.combatantscontroller.BaseAttackController;
import adventureui.combatantsmvc.combatantscontroller.HealthBarController;
import adventureui.combatantsmvc.combatantscontroller.CombatantImageController;
import adventureui.combatantsmvc.combatantscontroller.NameController;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;

public class HeroController {

    private final HeroesModel model;
    private final HeroView view;

    private final CombatantImageController imageController;
    private final NameController nameController;
    private final HealthBarController healthBarController;
    private final ResourceBarController resourceBarController;
    private final XPBarController xpBarController;
    private final BaseAttackController attackController;
    private final TotalAttackController totalAttackController;
    private final LocationController locationController;

    public HeroController(HeroesModel model, HeroView view) {
        this.model = model;
        this.view = view;

        this.imageController = new CombatantImageController(model, view.getImageView());
        this.nameController = new NameController(model, view.getNameView());
        this.healthBarController = new HealthBarController(model, view.getHealthBar());
        this.resourceBarController = new ResourceBarController(model, view.getResourceBar());
        this.xpBarController = new XPBarController(model, view.getXpBar());
        this.attackController = new BaseAttackController(model, view.getAttackView());
        this.totalAttackController = new TotalAttackController(model, view.getTotalAttackView());
        this.locationController = new LocationController(model, view.getLocationView());
    }

    public HeroesModel getModel() {
        return model;
    }

    public HeroView getView() {
        return view;
    }
}