package adventureui.combatantsmvc.heroesmvc.heroescontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.LocationView;
import javafx.beans.binding.Bindings;

public class LocationController extends mvc.Controller{

    private final HeroesModel model;
    private final LocationView view;

    public LocationController(HeroesModel model, LocationView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
                Bindings.format("Location: %s", model.locationProperty())
        );
    }
}