package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.TotalAttackView;
import javafx.beans.binding.Bindings;

public class TotalAttackController {

    public TotalAttackController(HeroesModel model, TotalAttackView view) {
        view.textProperty().bind(
                Bindings.format("Total Attack: %d", model.totalAttackProperty())
        );
    }
}