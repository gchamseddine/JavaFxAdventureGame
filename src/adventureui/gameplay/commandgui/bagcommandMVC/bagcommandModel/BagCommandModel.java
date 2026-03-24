package adventureui.gameplay.commandgui.bagcommandMVC.bagcommandModel;

import adventureui.gameplay.commandgui.MyCommand;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class BagCommandModel implements MyCommand {

    private final BooleanProperty bagRequested = new SimpleBooleanProperty(false);

    @Override
    public void run() {
        bagRequested.set(true);
    }

    public BooleanProperty bagRequestedProperty() {
        return bagRequested;
    }

    public boolean isBagRequested() {
        return bagRequested.get();
    }

    public void reset() {
        bagRequested.set(false);
    }
}