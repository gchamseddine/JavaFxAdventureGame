package oldgame.application.commands;

import oldgame.application.GameEngine;

public class BagShowCommand implements Command {

    @Override
    public String getName() {
        return "bag"; // The player will type: bag
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        engine.getPlayer().showBag();
    }
}
