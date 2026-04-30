package adventureui.items.weaponsMVC.weaponsController;

import adventureui.items.weaponsMVC.weaponsModel.WeaponsModel;
import adventureui.items.weaponsMVC.weaponsView.AttackView;
import languagesettings.GeneralLanguageSettings;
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
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.format(
                    "weapon.attack_bonus",
                    model.attackAmountProperty().get()
                ),
                GeneralLanguageSettings.currentLanguageProperty(),
                model.attackAmountProperty()
            )
        );
    }
}
