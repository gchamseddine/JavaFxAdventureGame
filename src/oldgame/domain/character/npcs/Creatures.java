package oldgame.domain.character.npcs;
import oldgame.domain.location.Location;
import oldgame.domain.character.Character;
import oldgame.domain.character.combatants.heroes.Heroes;

public abstract class Creatures extends Character {

    private boolean friendly;

    public Creatures(String name, String description, Location startingRoom, boolean friendly) {
        super(name, description, startingRoom);
        this.friendly = friendly;
    }

    public boolean isFriendly() {
        return friendly;
    }

    public void setFriendly(boolean friendly) {
        this.friendly = friendly;
    }

    public abstract void interact(Heroes hero);
}
