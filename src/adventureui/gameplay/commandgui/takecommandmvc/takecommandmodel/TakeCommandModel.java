package adventureui.gameplay.commandgui.takecommandmvc.takecommandmodel;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.MyCommand;
import oldgame.domain.items.Item;
import locationMVC.model.LocationModel;

public class TakeCommandModel implements MyCommand {

    private final HeroesModel hero;
    private final LocationModel locationModel;

    private boolean takeStarted = false;
    private boolean takeSucceeded = false;
    private boolean noItemHere = false;

    private Item takenItem = null;

    public TakeCommandModel(HeroesModel hero, LocationModel locationModel) {
        this.hero = hero;
        this.locationModel = locationModel;
    }

    public boolean isTakeStarted() {
        return takeStarted;
    }

    public boolean isTakeSucceeded() {
        return takeSucceeded;
    }

    public boolean isNoItemHere() {
        return noItemHere;
    }

    public Item getTakenItem() {
        return takenItem;
    }

    public void reset() {
        takeStarted = false;
        takeSucceeded = false;
        noItemHere = false;
        takenItem = null;
    }

    @Override
    public void run() {

        reset();

        if (hero == null || locationModel == null) {
            noItemHere = true;
            return;
        }

        takeStarted = true;

        Item item = locationModel.getItemUnderPlayer();

        if (item == null) {
            noItemHere = true;
            return;
        }

        hero.pickUp(item);
        locationModel.removeItemUnderPlayer();

        takenItem = item;
        takeSucceeded = true;
    }
}