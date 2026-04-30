package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.ResourceBarView;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class ResourceBarController extends Controller {

    private final HeroesModel model;
    private final ResourceBarView view;

    public ResourceBarController(HeroesModel model, ResourceBarView view) {
        super(model, view);
        this.model = model;
        this.view = view;

        bind();
    }

    @Override
    public ResourceBarView getView() {
        return view;
    }

    private void bind() {
       view.getTextLabel().textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.format(
                    "hero.energy",
                    model.resourceProperty().get(),
                    model.maxResourceProperty().get()
                ),
                GeneralLanguageSettings.currentLanguageProperty(),
                model.resourceProperty(),
                model.maxResourceProperty()
            )
        );

        view.getBar().progressProperty().bind(
                Bindings.createDoubleBinding(
                        () -> {
                            int cur = model.resourceProperty().get();
                            int max = model.maxResourceProperty().get();

                            if (max == 0) {
                                return 0.0;
                            }
                            return (double) cur / max;
                        },
                        model.resourceProperty(),
                        model.maxResourceProperty()
                )
        );
    }
}