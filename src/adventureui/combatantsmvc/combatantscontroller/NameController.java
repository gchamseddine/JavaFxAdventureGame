package adventureui.combatantsmvc.combatantscontroller;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.combatantsview.NameView;
import mvc.Controller;

public class NameController extends Controller {

    private final CombatantModel model;
    private final NameView view;

    public NameController(CombatantModel model, NameView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.nameProperty());
    }
}