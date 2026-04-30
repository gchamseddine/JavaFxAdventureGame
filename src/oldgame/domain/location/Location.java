package oldgame.domain.location;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oldgame.domain.items.Item;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.character.combatants.monsters.*;
import oldgame.domain.character.npcs.Creatures;

public class Location{
	
	private String name;
	private String description ;
	private Map<String,Exit> exits;
    private final List<Item> objects; 
    private final List<Monsters> monsters = new ArrayList<>();
    private final List<Creatures> npcs = new ArrayList<>();
    
	public Location(String name,String desc) {
		this.name = name;
		this.description = desc;
		this.exits = new HashMap<>();
		this.objects = new ArrayList<>();
	}
	
	public String getName() {
		String str = "";
		if(this != null) {
			str = this.name;
		}
		return str;
	}
	
	public String getDesc() {
		String str="";
		if(this!=null){
			str = this.description;  
		}
		return str;
	}
	
	public Map<String,Exit> getExits(){
		Map<String, Exit> NewExits = new HashMap<>();
		if(this != null){
			NewExits = null;
			NewExits=this.exits;
		}
		return NewExits;
	}
	
	public Exit getExit(String direction) {
	    if (direction == null) return null;
	    return exits.get(direction.toLowerCase());
	}
	
	public List<Item> getObjects(){
		return this.objects;
	}
	
	//ajouter une sortie au lieu
	public void addExits(String dir , Exit nextExit){
		if(this!=null) {
			 exits.put(dir.trim().toLowerCase(), nextExit); // erreur donc on a ete oblige d ajouter trim et lowercase qui enleve les espaces et tabulations et cases sensitive
		}
	}
	
	//ajouter un objet dans le lieu
	public void addObject(Item newItem) {
		if(this != null) {
			this.objects.add(newItem);
		}
	}
	
	public List<Monsters> getMonsters() {
	    return monsters;
	}

	public void addMonster(Monsters monster) {
	    if (monster != null) {
	    	monsters.add(monster);
	    }
	}
	
	 public List<Creatures> getNPCs() {
		 return npcs;
	 }

	    
	 public void addNPC(Creatures npc) {
		 if (npc != null) {
			 npcs.add(npc); 
		 }
	 }
}
