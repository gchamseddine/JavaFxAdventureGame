package locationMVC.controller;

import mvc.Controller;
import locationMVC.model.LocationModel;
import locationMVC.view.LocationView;
import oldgame.domain.location.Location;

public class LocationController extends Controller {

    public LocationController(Location location) {
        this(new LocationModel(location), new LocationView());
    }

    public LocationController(LocationModel model, LocationView view) {
        super(model, view);
    }

    public void start() {
        LocationModel m = (LocationModel) model;
        m.run();
        refresh();
        view.show();
    }

    public void refresh() {
        LocationModel m = (LocationModel) model;
        LocationView v = (LocationView) view;
        v.update(m::getCellContent, m.getPlayerRow(), m.getPlayerCol());
    }

    // --- Le controller applique le theme a la vue ---
    public void applyTheme(String backgroundColor, String borderColor, String emptyCellColor) {
        ((LocationView) view).applyTheme(backgroundColor, borderColor, emptyCellColor);
    }

    public LocationView  getLocationView()  { return (LocationView)  view; }
    public LocationModel getLocationModel() { return (LocationModel) model; }
}