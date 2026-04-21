package adventureui.gameplay.commandgui.usecommandmvc.usecommandModel;

import adventureui.gameplay.commandgui.MyCommand;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class UseCommandModel implements MyCommand {

    private final BooleanProperty useRequested = new SimpleBooleanProperty(false);

    @Override
    public void run() {
        useRequested.set(true);
    }

    public BooleanProperty useRequestedProperty() {
        return useRequested;
    }

    public boolean isUseRequested() {
        return useRequested.get();
    }

    public void reset() {
        useRequested.set(false);
    }
}