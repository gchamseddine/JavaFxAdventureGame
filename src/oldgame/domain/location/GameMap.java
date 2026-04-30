package oldgame.domain.location;

import java.util.ArrayList;

import java.util.List;

import oldgame.domain.items.equipment.*;
import oldgame.domain.items.weapons.*;
import oldgame.domain.character.combatants.monsters.*;
import oldgame.domain.character.npcs.*;
import oldgame.domain.location.exits.SecretCodeExit;
import oldgame.domain.location.exits.SimpleExit;
import oldgame.domain.items.food.*;
import oldgame.domain.items.magic.*;

public class GameMap {
    private final List<Location> LOCATIONS = new ArrayList<Location>();;
    private final Location STARTINGLOC;
    private final String NAME_OF_MAP = "JUNGLE";

    public GameMap(){

        //location à ajouter sur la GameMap
        Location dragonLair = new Location("DragonLairZone","this is the location with the final boss");
        Location cave = new Location("Bigcave","here, we can to find most object important");
        Location oasis = new Location("Mirage","we can to drink ");
        Location temple = new Location("Losttemple","this temple as 30 years old");
        Location cavern = new Location("rootcavern","this cavern ");
        Location village = new Location("village","the village is ok");
        Location start = new Location("tower ","this is the starting's point of the game");

        //ajout des exist dans les Locations
        dragonLair.addExits(cave.getName(), new SecretCodeExit(Direction.NORTH,cave, 13445));
        cave.addExits(oasis.getName(),new SimpleExit(Direction.WEST,oasis));
        oasis.addExits(temple.getName(),new SimpleExit(Direction.SOUTH,temple));
        temple.addExits(cavern.getName(),new SecretCodeExit(Direction.EAST,cavern, 1234));
        cavern.addExits(village.getName(),new SimpleExit(Direction.NORTH,village));
        village.addExits(dragonLair.getName(),new SecretCodeExit(Direction.SOUTH,dragonLair, 2313));
        
        
        
        start.addExits(oasis.getName(),new SecretCodeExit(Direction.EAST,oasis,234));
        start.addExits(village.getName(),new SimpleExit(Direction.WEST,village));
        
        //ajout des items dans les location
        start.addObject(new LongBow());
        start.addObject(new LeatherArmor());
        start.addObject(new WoodenShield());
        start.addObject(new CookedMeat());
        start.addObject(new HealingWand());
        start.addObject(new HealingPotion());
        start.addObject(new IceWand());
        start.addObject(new BattleAxe());
        cave.addObject(new LongBow());
        start.addObject(new IronSword());
        temple.addObject(new Apple());
        cavern.addObject(new LeatherArmor());
        start.addObject(new FireWand());

        //ajout des monstre
        dragonLair.addMonster(new Dragon("GomGom","final boss",dragonLair));
        cave.addMonster(new Dwarfs("GriGri","i fly",cave));
        village.addMonster(new Trolls("Gaga","i am a monster",village));
        cavern.addMonster(new Dwarfs("BriBri","i am sick",cavern));
        start.addMonster(new Dwarfs("Br","i am sick",start));
        start.addMonster(new Dragon("Bo","i am sick",start));
        start.addMonster(new Trolls("Bl","i am sick",start));
        
        //ajout des npc
        start.addNPC(new Guide("guide", " i'm the guide ", start, "salut"));
        start.addNPC(new Healer("healer", " i'm the giving ", start, 12));
        start.addNPC(new Trader("trader", " i'm the trader ", start, new Apple()));

        //ajout de toute les locations dans la map
        this.LOCATIONS.add(village);
        this.LOCATIONS.add(cave);
        this.LOCATIONS.add(oasis);
        this.LOCATIONS.add(temple);
        this.LOCATIONS.add(cavern);
        this.LOCATIONS.add(start);
        this.LOCATIONS.add(dragonLair);
        
        //location de depart
        this.STARTINGLOC = start ;

    }

    public List<Location> getAllLocation() {
        return this.LOCATIONS;
    }

    public Location getStartingLocation(){
        return this.STARTINGLOC;
    }

    public String getNameOfMap(){
        return this.NAME_OF_MAP;
    }
}