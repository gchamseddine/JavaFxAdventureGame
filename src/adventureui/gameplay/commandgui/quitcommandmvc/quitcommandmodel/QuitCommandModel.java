package adventureui.gameplay.commandgui.quitcommandmvc.quitcommandmodel;

import adventureui.gameplay.commandgui.MyCommand;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class QuitCommandModel implements MyCommand {

    private final BooleanProperty quitRequested = new SimpleBooleanProperty(false);

    @Override
    public void run() {
        quitRequested.set(true);
    }

    public BooleanProperty quitRequestedProperty() {
        return quitRequested;
    }

    public boolean isQuitRequested() {
        return quitRequested.get();
    }

    public void reset() {
        quitRequested.set(false);
    }
}