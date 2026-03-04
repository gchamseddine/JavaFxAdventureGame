package heroes.controller;

import heroes.model.HeroesModel;
import heroes.view.LocationView;
import javafx.beans.binding.Bindings;

public class LocationController {

    private final HeroesModel model;
    private final LocationView view;

    public LocationController(HeroesModel model, LocationView view) {
        this.model = model;
        this.view = view;

        view.textProperty().bind(
                Bindings.format("Location: %s", model.locationProperty())
        );
    }
}