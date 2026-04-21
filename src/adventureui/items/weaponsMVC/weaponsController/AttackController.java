package adventureui.items.weaponsMVC.weaponsController;

import adventureui.items.weaponsMVC.weaponsModel.WeaponsModel;
import adventureui.items.weaponsMVC.weaponsView.AttackView;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class AttackController extends Controller {
    
    public final WeaponsModel model;
    public final AttackView view;

    public AttackController(WeaponsModel model, AttackView view){
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
                Bindings.format("Adds %s attack", model.attackAmountProperty())
            );
    }
}
