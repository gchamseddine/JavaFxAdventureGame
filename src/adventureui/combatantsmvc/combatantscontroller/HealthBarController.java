package adventureui.combatantsmvc.combatantscontroller;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.combatantsview.HealthBarView;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class HealthBarController extends Controller{

    private final CombatantModel model;
    private final HealthBarView view;

    public HealthBarController(CombatantModel model, HealthBarView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        bind();
    }

    private void bind() {
        view.getTextLabel().textProperty().bind(
                Bindings.format("HP : %d / %d",
                        model.hpProperty(),
                        model.maxHpProperty())
        );

        view.getBar().progressProperty().bind(
                Bindings.createDoubleBinding(
                        () -> {
                            int hp = model.hpProperty().get();
                            int maxHp = model.maxHpProperty().get();

                            if (maxHp == 0) {
                                return 0.0;
                            }
                            return (double) hp / maxHp;
                        },
                        model.hpProperty(),
                        model.maxHpProperty()
                )
        );
    }
}