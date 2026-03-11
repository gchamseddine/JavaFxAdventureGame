package adventureui.combatantsmvc.combatantscontroller;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.combatantsview.NameView;

public class NameController {

    private final CombatantModel model;
    private final NameView view;

    public NameController(CombatantModel model, NameView view) {
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.nameProperty());
    }
}