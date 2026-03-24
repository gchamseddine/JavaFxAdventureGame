package adventureui.items.weaponsMVC.weaponsController;

import adventureui.items.weaponsMVC.weaponsModel.WeaponsModel;
import adventureui.items.weaponsMVC.weaponsView.WeaponsView;
import adventureui.items.itemController.ItemController;

public class WeaponsController extends ItemController {
    private final WeaponsModel model;
    private final WeaponsView view;

    private final AttackController attackController;

    public WeaponsController(WeaponsModel model, WeaponsView view){
        super(model , view);
        this.model = model;
        this.view = view;

        this.attackController = new AttackController(model, view.getAttackView());

        subControllers.add(attackController);
    }

    @Override
    public WeaponsModel getModel() {
        return model;
    }

    @Override
    public WeaponsView getView() {
        return view;
    }
    
}
