package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.TotalAttackView;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class TotalAttackController extends Controller {

    private final HeroesModel model;
    private final TotalAttackView view;

    public TotalAttackController(HeroesModel model, TotalAttackView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
                Bindings.format("Total Attack: %d", model.totalAttackProperty())
        );
    }
}