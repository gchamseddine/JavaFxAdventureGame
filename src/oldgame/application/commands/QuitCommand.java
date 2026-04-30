package oldgame.application.commands;

import oldgame.application.GameEngine;

public class QuitCommand implements Command {

    @Override
    public String getName() {
        return "quit";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        System.out.println("Thanks for playing! See you next time.");
        engine.stopGame();
    }
}
