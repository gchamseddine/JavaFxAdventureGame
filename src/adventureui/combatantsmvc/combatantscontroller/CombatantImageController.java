package adventureui.combatantsmvc.combatantscontroller;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.combatantsview.CombatantImageView;

public class CombatantImageController extends mvc.Controller {

    private final CombatantModel model;
    private final CombatantImageView view;

    public CombatantImageController(CombatantModel model, CombatantImageView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        bind();
    }

    private void bind() {
        view.imageProperty().bind(model.imageProperty());
    }
}