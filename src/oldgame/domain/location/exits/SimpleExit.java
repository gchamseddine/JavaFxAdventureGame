package oldgame.domain.location.exits;
import oldgame.domain.location.Location;
import oldgame.domain.location.Direction;

public class SimpleExit extends Exit{
	
	public SimpleExit(Direction dir , Location dest) {
		super(dir , dest);
		
	}


	@Override
	public boolean open() {
        	
		this.setOpen(true);
		System.out.println("la porte est désormais ouverte");
		return true;
    }

	@Override
	public boolean unlock() {
		this.setLocked(false);
		return true;
	}

	
	
}
