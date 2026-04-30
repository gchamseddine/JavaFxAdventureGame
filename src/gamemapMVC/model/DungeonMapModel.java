package gamemapMVC.model;

import oldgame.domain.location.Location;
import oldgame.domain.location.Direction;
import oldgame.domain.location.exits.SimpleExit;
import oldgame.domain.location.exits.SecretCodeExit;
import oldgame.domain.items.equipment.*;
import oldgame.domain.items.weapons.*;
import oldgame.domain.items.food.*;
import oldgame.domain.items.magic.*;
import oldgame.domain.character.combatants.monsters.*;
import oldgame.domain.character.npcs.*;

public class DungeonMapModel extends GameMapModel {

    @Override public String getBackgroundColor() { return "#0d0d1f"; }
    @Override public String getBorderColor()      { return "#4a2a6a"; }
    @Override public String getEmptyCellColor()   { return "#1a0d2e"; }

    public DungeonMapModel() {
        this.nameOfMap = "DUNGEON";
    }

    @Override
    public void run() {

        // --- Creation des lieux ---
        Location entrance    = new Location("DarkEntrance",    "A cold dark entrance. Torches flicker on the walls.");
        Location crypt       = new Location("AncientCrypt",    "Old coffins line the walls. The air smells of death.");
        Location armory      = new Location("ForgottenArmory", "Rusty weapons hang everywhere. Some still look usable.");
        Location laboratory  = new Location("DarkLaboratory",  "Strange potions bubble on the shelves.");
        Location prison      = new Location("OldPrison",       "Broken chains on the floor. Something escaped from here.");
        Location throneRoom  = new Location("ThroneRoom",      "A massive throne of bones. The final boss awaits.");
        Location tunnel      = new Location("SecretTunnel",    "A narrow tunnel carved into the rock.");

        // --- Ajout des sorties ---
        entrance.addExits(crypt.getName(),      new SimpleExit(Direction.NORTH,     crypt));
        entrance.addExits(tunnel.getName(),     new SecretCodeExit(Direction.EAST,  tunnel,    9999));
        crypt.addExits(armory.getName(),        new SimpleExit(Direction.EAST,      armory));
        crypt.addExits(laboratory.getName(),    new SecretCodeExit(Direction.NORTH, laboratory, 666));
        armory.addExits(prison.getName(),       new SimpleExit(Direction.NORTH,     prison));
        laboratory.addExits(throneRoom.getName(), new SecretCodeExit(Direction.WEST, throneRoom, 1313));
        prison.addExits(throneRoom.getName(),   new SecretCodeExit(Direction.EAST,  throneRoom, 4242));
        tunnel.addExits(prison.getName(),       new SimpleExit(Direction.NORTH,     prison));

        // --- Ajout des objets ---
        entrance.addObject(new HealingPotion());
        entrance.addObject(new LongBow());
        crypt.addObject(new IronSword());
        crypt.addObject(new LeatherArmor());
        armory.addObject(new BattleAxe());
        armory.addObject(new WoodenShield());
        armory.addObject(new IronSword());
        laboratory.addObject(new HealingPotion());
        laboratory.addObject(new FireWand());
        laboratory.addObject(new IceWand());
        laboratory.addObject(new HealingWand());
        prison.addObject(new CookedMeat());
        prison.addObject(new Apple());
        tunnel.addObject(new HealingPotion());

        // --- Ajout des monstres ---
        crypt.addMonster(new Dwarfs("Grimstone", "an undead dwarf",       crypt));
        crypt.addMonster(new Trolls("Bonecrusher", "a troll made of bones", crypt));
        armory.addMonster(new Dwarfs("Ironblood", "a fierce dwarf guard",  armory));
        laboratory.addMonster(new Dragon("Shadowfang", "a shadow dragon",  laboratory));
        prison.addMonster(new Trolls("Rotjaw", "a massive prison troll",   prison));
        throneRoom.addMonster(new Dragon("DarkLord", "the final boss — master of the dungeon", throneRoom));
        tunnel.addMonster(new Dwarfs("Sneaky", "lurks in the shadows",     tunnel));

        // --- Ajout des PNJ ---
        entrance.addNPC(new Guide("OldGhost",  "the ghost of a former adventurer", entrance, "Beware the DarkLord... he destroyed us all."));
        armory.addNPC(new Trader("BlackSmith", "a mysterious trader",              armory,   new IronSword()));
        prison.addNPC(new Healer("Prisoner",   "a wounded prisoner",               prison,   20));

        // --- Ajout des lieux a la liste ---
        this.locations.add(entrance);
        this.locations.add(crypt);
        this.locations.add(armory);
        this.locations.add(laboratory);
        this.locations.add(prison);
        this.locations.add(throneRoom);
        this.locations.add(tunnel);

        // --- Lieu de depart ---
        this.startingLocation = entrance;
    }
}