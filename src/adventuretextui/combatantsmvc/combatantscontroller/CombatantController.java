package adventuretextui.combatantsmvc.combatantscontroller;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.combatantsview.CombatantView;


public class CombatantController extends mvc.Controller {

    protected final CombatantModel model;
    protected final CombatantView view;

    public CombatantController(CombatantModel model, CombatantView view) {
        // Connect the model and the view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public CombatantModel getModel() {
        return model;
    }

    @Override
    public CombatantView getView() {
        // Get the view.
        return view;
    }

    public void render() {
        // Read values from the model and print them with the view.
        view.render(
                model.getName(),
                model.getCurrentHealth(),
                model.getMaxHealth(),
                model.getBaseAttack()
        );
    }

    public void attack(CombatantModel target) {
        // Ask the model to attack.
        model.attack(target);
    }

    public void specialAction() {
        // Ask the model to use its special move.
        model.specialAction();
    }
}

