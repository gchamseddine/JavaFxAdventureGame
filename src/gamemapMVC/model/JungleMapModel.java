package gamemapMVC.model;

import domain.location.Location;
import domain.location.Direction;
import domain.location.exits.SimpleExit;
import domain.location.exits.SecretCodeExit;
import domain.items.equipment.*;
import domain.items.weapons.*;
import domain.items.food.*;
import domain.items.magic.*;
import domain.character.combatants.monsters.*;
import domain.character.npcs.*;

public class JungleMapModel extends GameMapModel {

    @Override public String getBackgroundColor() { return "#0d1f0d"; }
    @Override public String getBorderColor()      { return "#2d6a2d"; }
    @Override public String getEmptyCellColor()   { return "#1a3d1a"; }

    public JungleMapModel() {
        this.nameOfMap = "JUNGLE";
    }

    @Override
    public void run() {

        // --- Création des locations ---
        Location dragonLair = new Location("DragonLairZone", "this is the location with the final boss");
        Location cave       = new Location("Bigcave",        "here, we can to find most object important");
        Location oasis      = new Location("Mirage",         "we can to drink");
        Location temple     = new Location("Losttemple",     "this temple as 30 years old");
        Location cavern     = new Location("rootcavern",     "this cavern");
        Location village    = new Location("village",        "the village is ok");
        Location start      = new Location("tower",          "this is the starting's point of the game");

        // --- Ajout des sorties ---
        dragonLair.addExits(cave.getName(),    new SecretCodeExit(Direction.NORTH, cave,       13445));
        cave.addExits(oasis.getName(),         new SimpleExit(Direction.WEST,      oasis));
        oasis.addExits(temple.getName(),       new SimpleExit(Direction.SOUTH,     temple));
        temple.addExits(cavern.getName(),      new SecretCodeExit(Direction.EAST,  cavern,     1234));
        cavern.addExits(village.getName(),     new SimpleExit(Direction.NORTH,     village));
        village.addExits(dragonLair.getName(), new SecretCodeExit(Direction.SOUTH, dragonLair, 2313));
        start.addExits(oasis.getName(),        new SecretCodeExit(Direction.EAST,  oasis,      234));
        start.addExits(village.getName(),      new SimpleExit(Direction.WEST,      village));

        // --- Ajout des items ---
        start.addObject(new LongBow());
        start.addObject(new LeatherArmor());
        start.addObject(new WoodenShield());
        start.addObject(new CookedMeat());
        start.addObject(new HealingWand());
        start.addObject(new HealingPotion());
        start.addObject(new IceWand());
        start.addObject(new BattleAxe());
        start.addObject(new IronSword());
        start.addObject(new FireWand());
        cave.addObject(new LongBow());
        temple.addObject(new Apple());
        cavern.addObject(new LeatherArmor());

        // --- Ajout des monstres ---
        dragonLair.addMonster(new Dragon("GomGom", "final boss",     dragonLair));
        cave.addMonster(new Dwarfs("GriGri",        "i fly",          cave));
        village.addMonster(new Trolls("Gaga",       "i am a monster", village));
        cavern.addMonster(new Dwarfs("BriBri",      "i am sick",      cavern));
        start.addMonster(new Dwarfs("Br",           "i am sick",      start));
        start.addMonster(new Dragon("Bo",           "i am sick",      start));
        start.addMonster(new Trolls("Bl",           "i am sick",      start));

        // --- Ajout des NPCs ---
        start.addNPC(new Guide("guide",   " i'm the guide ",  start, "salut"));
        start.addNPC(new Healer("healer", " i'm the giving ", start, 12));
        start.addNPC(new Trader("trader", " i'm the trader ", start, new Apple()));

        // --- Ajout des locations à la liste ---
        this.locations.add(village);
        this.locations.add(cave);
        this.locations.add(oasis);
        this.locations.add(temple);
        this.locations.add(cavern);
        this.locations.add(start);
        this.locations.add(dragonLair);

        // --- Location de départ ---
        this.startingLocation = start;
    }
}