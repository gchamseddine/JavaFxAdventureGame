package adventureui.items.equipmentMVC.equipmentController;

import adventureui.items.equipmentMVC.equipmentModel.EquipmentModel;
import adventureui.items.equipmentMVC.equipmentView.DefenseView;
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
                Bindings.format("Adds %s defense bonus", model.defenseAmountProperty())
            );
    }
    
}
