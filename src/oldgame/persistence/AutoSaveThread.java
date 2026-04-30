package oldgame.persistence;
import oldgame.application.GameEngine;

public class AutoSaveThread implements Runnable {
	private final GameEngine engine;
	
	public AutoSaveThread(GameEngine engine) {
		this.engine = engine;
	}
	
	@Override
	public void run() {
		while(engine.isRunning()) {
			try {
				  Thread.sleep(5 * 60_000); //  pause 5 minutes entre chaque sauvegarde
                SaveManager.save(engine);
            } catch (InterruptedException e) {
                System.err.println(" Auto-save thread interrupted.");
                return; // Sort de la boucle proprement
            }
		}
	}
}
