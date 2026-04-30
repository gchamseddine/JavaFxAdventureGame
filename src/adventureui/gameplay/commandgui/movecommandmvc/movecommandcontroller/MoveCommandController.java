package adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandmodel.MoveCommandModel;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;
import locationMVC.model.LocationModel;
import mvc.Controller;

public class MoveCommandController extends Controller {

    private final HeroesModel hero;
    private final MoveCommandView view;

    public MoveCommandController(HeroesModel hero, LocationModel locationModel, MoveCommandView view) {
        super(new MoveCommandModel(hero, locationModel), view);

        this.hero = hero;
        this.view = view;

        initView();
        reset();
    }

    @Override
    public MoveCommandView getView() {
        return view;
    }

    private MoveCommandModel moveModel() {
        return (MoveCommandModel) getModel();
    }

    public LocationModel getLocationModel() {
        return moveModel().getLocationModel();
    }

    public boolean tryChangeLocation() {
        boolean ok = moveModel().changeLocation();
        reset();
        return ok;
    }

    public void reset() {
        if (!hero.isAlive()) {
            view.hide();
        } else {
            view.show();
        }

        updateChangeLocationButton();
    }

    private void initView() {
        view.getNorthButton().setOnAction(e -> {
            moveModel().moveNorth();
            updateChangeLocationButton();
        });

        view.getSouthButton().setOnAction(e -> {
            moveModel().moveSouth();
            updateChangeLocationButton();
        });

        view.getWestButton().setOnAction(e -> {
            moveModel().moveWest();
            updateChangeLocationButton();
        });

        view.getEastButton().setOnAction(e -> {
            moveModel().moveEast();
            updateChangeLocationButton();
        });

        view.getNorthWestButton().setOnAction(e -> {
            moveModel().moveNorthWest();
            updateChangeLocationButton();
        });

        view.getNorthEastButton().setOnAction(e -> {
            moveModel().moveNorthEast();
            updateChangeLocationButton();
        });

        view.getSouthWestButton().setOnAction(e -> {
            moveModel().moveSouthWest();
            updateChangeLocationButton();
        });

        view.getSouthEastButton().setOnAction(e -> {
            moveModel().moveSouthEast();
            updateChangeLocationButton();
        });

        // Le changement de location est gere par le moteur UI (pour recabler la scene correctement).
        // Ici on ne met pas de handler pour eviter un double appel.
    }

    private void updateChangeLocationButton() {
        if (moveModel().isNearExit()) {
            view.showChangeLocationButton();
        } else {
            view.hideChangeLocationButton();
        }
    }
}