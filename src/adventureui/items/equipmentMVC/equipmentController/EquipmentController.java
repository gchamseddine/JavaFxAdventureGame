package adventureui.items.equipmentMVC.equipmentController;

import adventureui.items.equipmentMVC.equipmentModel.EquipmentModel;
import adventureui.items.equipmentMVC.equipmentView.EquipmentView;
import adventureui.items.itemController.ItemController;

public class EquipmentController extends ItemController{
    private final EquipmentModel model;
    private final EquipmentView view;
    
    private final DefenseController defenseController;

    public EquipmentController(EquipmentModel model, EquipmentView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        this.defenseController = new DefenseController(model, view.getDefenseView());

        subControllers.add(defenseController);
    }

    @Override
    public EquipmentModel getModel() {
        return model;
    }

    @Override
    public EquipmentView getView() {
        return view;
    }
}