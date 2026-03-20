package adventureui.gameplay.commandgui.movecommandmvc.movecommandmodel;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.MyCommand;

public class MoveCommandModel implements MyCommand {

    private final HeroesModel hero;
    private String direction;
    private boolean moveSucceeded = false;

    public MoveCommandModel(HeroesModel hero, String direction) {
        this.hero = hero;
        this.direction = direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public boolean isMoveSucceeded() {
        return moveSucceeded;
    }

    public void reset() {
        moveSucceeded = false;
    }

    @Override
    public void run() {
        reset();

        if (hero != null) {
            moveSucceeded = hero.moveTo(direction);
        } else {
            moveSucceeded = false;
        }
    }
}