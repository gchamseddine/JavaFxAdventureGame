package oldgame.domain.character;
import oldgame.domain.location.Location;

public abstract class Character {

	private final String NAME;
	private String description;
	private Location startingRoom;


	public Character(String name, String description , Location startingRoom ) {
	        this.NAME = name;
	        this.description = description;
	        this.startingRoom = startingRoom;
	    }
	
	 public abstract void act();
	 
	 public String getName() { 
		 return this.NAME; 
	 }
	 public String getDescription() {
		 return this.description;
	 }
	
	 public Location getstartingRoom() {
		 return this.startingRoom;
	 }
	 
	 public void setStartingRoom(Location room) {
		    this.startingRoom = room;
		}
}
