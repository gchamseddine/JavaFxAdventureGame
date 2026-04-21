package adventuretextui.gameenginemvc.gameenginemodel;

import mvc.Model;

public class TextGameEngineModel implements Model {

    private boolean running = false;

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
}

