package oldgame.application.commands;

import oldgame.application.GameEngine;

public class HelpCommand implements Command {

	@Override
    public String getName() {
        return "help";
    }
	
	  @Override
	    public void execute(GameEngine engine, String[] args) {
	        System.out.println("Available commands:");
	        engine.getCommandManager().listCommands();
	    }
}
