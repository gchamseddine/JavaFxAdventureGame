package adventureui.combatantsmvc.combatantscontroller;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.combatantsview.BaseAttackView;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class BaseAttackController extends Controller{

    private final CombatantModel model;
    private final BaseAttackView view;

    public BaseAttackController(CombatantModel model, BaseAttackView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
        Bindings.createStringBinding(
            () -> GeneralLanguageSettings.format(
                "combatant.attack",
                model.baseAttackProperty().get()
            ),
            GeneralLanguageSettings.currentLanguageProperty(),
            model.baseAttackProperty()
            )
        );
    }
}