package oldgame.domain.location.exits;
import oldgame.domain.location.Location;
import oldgame.domain.location.Direction;

public abstract class Exit {
	
	private Direction exit;
	private boolean isOpen ;
	private boolean isLocked ; 
	private Location destination;
	
	public Exit(Direction newExit , Location dest) {
		this.exit = newExit;
		this.isOpen = false ;
		this.isLocked = true;
		this.destination = dest ;
	}
	
	public boolean getIsOpen() {
		return this.isOpen ;
	}
	
	public Location getDestination() {
		return this.destination;
	}
	
	public boolean getIsLocked() {
		return this.isLocked;
	}

	public Direction getExit() {
		return exit;
	}

	public void setOpen(boolean isOpen) {
		this.isOpen = isOpen;
	}

	public void setLocked(boolean isLocked) {
		this.isLocked = isLocked;
	}
	
	public abstract boolean open();
	public abstract boolean unlock();
	public boolean needsCode() {
		return false;
	}
}
