package adventureui.items.equipmentMVC.equipmentController;

import adventureui.items.equipmentMVC.equipmentModel.EquipmentModel;
import adventureui.items.equipmentMVC.equipmentView.DefenseView;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class DefenseController extends Controller {

    public final EquipmentModel model;
    public final DefenseView view;

    public DefenseController(EquipmentModel model, DefenseView view){
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.format(
                    "equipment.defence_bonus",
                    model.defenseAmountProperty().get()
                ),
                GeneralLanguageSettings.currentLanguageProperty(),
                model.defenseAmountProperty()
            )
        );
    }
    
}
