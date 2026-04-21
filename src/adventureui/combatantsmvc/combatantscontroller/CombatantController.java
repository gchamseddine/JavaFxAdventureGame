package adventureui.combatantsmvc.combatantscontroller;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.combatantsview.CombatantView;
import mvc.Controller;

public abstract class CombatantController extends Controller {

    protected final CombatantModel model;
    protected final CombatantView view;

    protected final CombatantImageController imageController;
    protected final NameController nameController;
    protected final HealthBarController healthBarController;
    protected final BaseAttackController attackController;

    protected CombatantController(CombatantModel model, CombatantView view) {
        super(model, view);

        this.model = model;
        this.view = view;

        this.imageController = new CombatantImageController(model, view.getImageView());
        this.nameController = new NameController(model, view.getNameView());
        this.healthBarController = new HealthBarController(model, view.getHealthBarView());
        this.attackController = new BaseAttackController(model, view.getAttackView());

        subControllers.add(imageController);
        subControllers.add(nameController);
        subControllers.add(healthBarController);
        subControllers.add(attackController);
    }

    @Override
    public CombatantModel getModel() {
        return model;
    }

    @Override
    public CombatantView getView() {
        return view;
    }
}