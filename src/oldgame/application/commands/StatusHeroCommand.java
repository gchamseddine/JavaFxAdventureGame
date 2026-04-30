package oldgame.application.commands;

import oldgame.application.GameEngine;

public class StatusHeroCommand implements Command {

    @Override
    public String getName() {
        return "status"; // The player will type: status
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        engine.getPlayer().showStatus();
    }
}