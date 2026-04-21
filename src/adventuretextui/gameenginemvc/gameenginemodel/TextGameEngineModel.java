package adventuretextui.gameenginemvc.gameenginemodel;

import mvc.Model;

public class TextGameEngineModel implements Model {

    private boolean running = false;
    private boolean restartRequested = false;

    @Override
    public void run() {
        // Nothing to run.
    }

    public boolean isRunning() {
        // True while loop runs.
        return running;
    }

    public void setRunning(boolean running) {
        // Set running flag.
        this.running = running;
    }

    public void requestRestart() {
        // Ask the engine to start a new session.
        restartRequested = true;
    }

    public boolean consumeRestart() {
        // True once when restart was requested.
        if (!restartRequested) return false;
        restartRequested = false;
        return true;
    }
}

