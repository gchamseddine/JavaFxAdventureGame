package application.commands;

import application.GameEngine;
import persistence.SaveManager;

public class LoadCommand implements Command {

    @Override
    public String getName() {
        return "load";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
    	SaveManager.LoadManager.load(engine);
    }
}
