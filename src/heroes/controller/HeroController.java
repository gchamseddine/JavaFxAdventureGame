package heroes.controller;

import heroes.model.HeroesModel;
import heroes.view.HeroView;

public class HeroController {

    private final HeroesModel model;
    private final HeroView view;

    private final HeroImageController imageController;
    private final NameController nameController;
    private final HealthBarController healthBarController;
    private final ResourceBarController resourceBarController;
    private final XPBarController xpBarController;
    private final AttackController attackController;
    private final LocationController locationController;

    public HeroController(HeroesModel model, HeroView view) {
        this.model = model;
        this.view = view;

        this.imageController = new HeroImageController(model, view.getImageView());
        this.nameController = new NameController(model, view.getNameView());
        this.healthBarController = new HealthBarController(model, view.getHealthBar());
        this.resourceBarController = new ResourceBarController(model, view.getResourceBar());
        this.xpBarController = new XPBarController(model, view.getXpBar());
        this.attackController = new AttackController(model, view.getAttackView());
        this.locationController = new LocationController(model, view.getLocationView());
    }

    public HeroesModel getModel() {
        return model;
    }

    public HeroView getView() {
        return view;
    }
}