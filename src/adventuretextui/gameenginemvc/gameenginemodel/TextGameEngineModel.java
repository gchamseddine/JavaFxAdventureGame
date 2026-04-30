package adventuretextui.gameenginemvc.gameenginemodel;

import mvc.Model;

public class TextGameEngineModel implements Model {

    private boolean running = false;
    private boolean restartRequested = false;

    @Override
    public void run() {
        // Rien a lancer.
    }

    public boolean isRunning() {
        // Vrai tant que la boucle tourne.
        return running;
    }

    public void setRunning(boolean running) {
        // Change le flag running.
        this.running = running;
    }

    public void requestRestart() {
        // Demande au moteur de relancer une session.
        restartRequested = true;
    }

    public boolean consumeRestart() {
        // Vrai une seule fois quand restart a ete demande.
        if (!restartRequested) return false;
        restartRequested = false;
        return true;
    }
}

