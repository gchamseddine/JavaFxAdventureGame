package oldgame.application.commands;

import oldgame.application.GameEngine;
import oldgame.persistence.SaveManager;

public class LoadCommand implements Command {

    @Override
    public String getName() {
        return "load";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
    	// on dffait juste un load des data du hero apas de  tout le jeu
    	//dans SaveManager on a 2 classes SaveManager et LoadManager d ou l utilisationmj de 	SaveManager.LoadManager.load
    	SaveManager.LoadManager.load(engine);
    }
}
