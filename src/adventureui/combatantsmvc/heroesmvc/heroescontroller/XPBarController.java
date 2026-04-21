package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.XPBarView;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class XPBarController extends Controller {

    private final HeroesModel model;
    private final XPBarView view;

    public XPBarController(HeroesModel model, XPBarView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        bind();
    }

    private void bind() {
        view.getTextLabel().textProperty().bind(
                Bindings.format("XP : %d / %d",
                        model.xpProperty(),
                        model.levelProperty().multiply(100))
        );

        view.getBar().progressProperty().bind(
                Bindings.createDoubleBinding(
                        () -> {
                            int xp = model.xpProperty().get();
                            int needed = model.levelProperty().get() * 100;

                            if (needed == 0) {
                                return 0.0;
                            }
                            return (double) xp / needed;
                        },
                        model.xpProperty(),
                        model.levelProperty()
                )
        );
    }
}