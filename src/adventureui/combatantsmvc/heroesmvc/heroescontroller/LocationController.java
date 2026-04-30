package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.LocationView;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class LocationController extends Controller{

    private final HeroesModel model;
    private final LocationView view;

    public LocationController(HeroesModel model, LocationView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
            Bindings.createStringBinding(
                () -> GeneralLanguageSettings.format(
                    "hero.location",
                    model.locationProperty().get()
                ),
                GeneralLanguageSettings.currentLanguageProperty(),
                model.locationProperty()
            )
        );
    }
}