package oldgame.domain.location.exits;

import oldgame.domain.location.Direction;
import oldgame.domain.location.Location;
import oldgame.domain.util.GameLog;

/**
 * Version UI d'une porte a code.
 *
 * <p>Ne lit jamais sur System.in (pas de Scanner). Le controleur UI doit
 * recuperer le code via une dialog JavaFX et appeler {@link #unlockWithCode(int)}.</p>
 */
public class UiSecretCodeExit extends Exit {

    private final int secretCode;

    public UiSecretCodeExit(Direction dir, Location dest, int code) {
        super(dir, dest);
        this.secretCode = code;
    }

    @Override
    public boolean open() {
        if (getIsLocked()) {
            GameLog.log("The door is locked. You must unlock it first!");
            return false;
        }
        setOpen(true);
        GameLog.log("the door is open!");
        return true;
    }

    @Override
    public boolean unlock() {
        // UI: pas de prompt console.
        return !getIsLocked();
    }

    public boolean unlockWithCode(int code) {
        if (code == secretCode) {
            setLocked(false);
            GameLog.log("The door opens successfully!");
            return true;
        }
        GameLog.log("Wrong code! You can’t pass. try again!");
        return false;
    }

    @Override
    public boolean needsCode() {
        return getIsLocked();
    }
}

