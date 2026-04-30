package adventureui.items.magicMVC.magicController;

import adventureui.items.magicMVC.magicModel.MagicModel;
import adventureui.items.magicMVC.magicView.PowerView;
import languagesettings.GeneralLanguageSettings;
import oldgame.domain.items.magic.HealingWand;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class PowerController extends Controller {
    
    public final MagicModel model;
    public final PowerView view;

    public PowerController(MagicModel model, PowerView view){
        super(model , view);
        this.model = model;
        this.view = view;

        if (model.domainMagicItem() instanceof HealingWand) {
            view.textProperty().bind(
                Bindings.createStringBinding(
                    () -> GeneralLanguageSettings.format(
                        "healingwand.healing_bonus",
                        model.powerAmountProperty().get()
                    ),
                    GeneralLanguageSettings.currentLanguageProperty(),
                    model.powerAmountProperty()
                )
            );
        } else {
            view.textProperty().bind(
                Bindings.createStringBinding(
                    () -> GeneralLanguageSettings.format(
                        "wand.power_bonus",
                        model.powerAmountProperty().get()
                    ),
                    GeneralLanguageSettings.currentLanguageProperty(),
                    model.powerAmountProperty()
                )
            );
        }
    }
}
