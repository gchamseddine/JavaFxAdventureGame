package oldgame.application.commands;

import oldgame.application.GameEngine;

public interface Command {
	
	String getName();
    void execute(GameEngine engine, String[] args);
}
