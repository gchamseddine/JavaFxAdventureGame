package domain.character.npcs;
import domain.location.Location;
import domain.character.Character;
import domain.character.combatants.heroes.Heroes;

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
