package adventureui.combatantsmvc.combatantscontroller;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.combatantsview.NameView;

public class NameController extends mvc.Controller {

    private final CombatantModel model;
    private final NameView view;

    public NameController(CombatantModel model, NameView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.nameProperty());
    }
}