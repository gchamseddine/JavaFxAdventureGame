package application.commands;

import application.GameEngine;

public interface Command {
	
	String getName();
    void execute(GameEngine engine, String[] args);
}
