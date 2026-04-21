package adventuretextui.world;

import domain.character.combatants.monsters.Dragon;
import domain.character.combatants.monsters.Dwarfs;
import domain.character.combatants.monsters.Trolls;
import domain.character.npcs.Guide;
import domain.character.npcs.Healer;
import domain.character.npcs.Trader;
import domain.items.equipment.LeatherArmor;
import domain.items.equipment.WoodenShield;
import domain.items.food.Apple;
import domain.items.food.CookedMeat;
import domain.items.food.HealingPotion;
import domain.items.magic.FireWand;
import domain.items.magic.HealingWand;
import domain.items.magic.IceWand;
import domain.items.weapons.BattleAxe;
import domain.items.weapons.IronSword;
import domain.items.weapons.LongBow;
import domain.location.Direction;
import domain.location.Location;
import domain.location.exits.Exit;
import domain.location.exits.SecretCodeExit;
import domain.location.exits.SimpleExit;

import java.util.ArrayList;
import java.util.List;

public class WorldFactory {

    private WorldFactory() {
        // Utility class.
    }

    public static World createDefaultWorld() {
        // Build the world in small steps (locations/exits/items/monsters/npcs).
        Locations locs = createLocations();
        addExits(locs);
        addItems(locs);
        addMonsters(locs);
        addNPCs(locs);

        List<Location> all = new ArrayList<>();
        all.add(locs.village);
        all.add(locs.cave);
        all.add(locs.oasis);
        all.add(locs.temple);
        all.add(locs.cavern);
        all.add(locs.start);
        all.add(locs.dragonLair);

        return new World(all, locs.start);
    }

    private static Locations createLocations() {
        // Create all locations first.
        Locations l = new Locations();
        l.dragonLair = new Location("DragonLairZone", "this is the location with the final boss");
        l.cave = new Location("Bigcave", "here, we can to find most object important");
        l.oasis = new Location("Mirage", "we can to drink ");
        l.temple = new Location("Losttemple", "this temple as 30 years old");
        l.cavern = new Location("rootcavern", "this cavern ");
        l.village = new Location("village", "the village is ok");
        l.start = new Location("tower", "this is the starting's point of the game");
        return l;
    }

    private static void addExits(Locations l) {
        // Add exits in a separate step.
        registerExit(l.dragonLair, new SecretCodeExit(Direction.NORTH, l.cave, 13445));
        registerExit(l.cave, new SimpleExit(Direction.WEST, l.oasis));
        registerExit(l.oasis, new SimpleExit(Direction.SOUTH, l.temple));
        registerExit(l.temple, new SecretCodeExit(Direction.EAST, l.cavern, 1234));
        registerExit(l.cavern, new SimpleExit(Direction.NORTH, l.village));
        registerExit(l.village, new SecretCodeExit(Direction.SOUTH, l.dragonLair, 2313));

        registerExit(l.start, new SecretCodeExit(Direction.EAST, l.oasis, 234));
        registerExit(l.start, new SimpleExit(Direction.WEST, l.village));
    }

    private static void registerExit(Location from, Exit exit) {
        // Register one exit under direction keys and destination room name.
        if (from == null || exit == null) return;

        addExitKey(from, exit, directionKey(exit.getExit()));
        addExitKey(from, exit, directionShort(exit.getExit()));

        Location dest = exit.getDestination();
        if (dest != null && dest.getName() != null) {
            String dn = dest.getName().trim().toLowerCase();
            if (!dn.isEmpty()) {
                addExitKey(from, exit, dn);
                addExitKey(from, exit, dn.replace(" ", ""));
            }
        }
    }

    private static void addExitKey(Location from, Exit exit, String key) {
        // Add a single lookup key for an exit.
        if (from == null || exit == null || key == null) return;
        String k = key.trim().toLowerCase();
        if (k.isEmpty()) return;
        from.addExits(k, exit);
    }

    private static String directionKey(Direction d) {
        // Full direction name.
        return d == null ? "" : d.name().toLowerCase();
    }

    private static String directionShort(Direction d) {
        // Short direction letter.
        if (d == null) return "";
        return switch (d) {
            case NORTH -> "n";
            case SOUTH -> "s";
            case EAST -> "e";
            case WEST -> "w";
            case UP -> "u";
            case DOWN -> "d";
        };
    }

    private static void addItems(Locations l) {
        // Add items separately.
        l.start.addObject(new LongBow());
        l.start.addObject(new LeatherArmor());
        l.start.addObject(new WoodenShield());
        l.start.addObject(new CookedMeat());
        l.start.addObject(new HealingWand());
        l.start.addObject(new HealingPotion());
        l.start.addObject(new IceWand());
        l.start.addObject(new BattleAxe());
        l.cave.addObject(new LongBow());
        l.start.addObject(new IronSword());
        l.temple.addObject(new Apple());
        l.cavern.addObject(new LeatherArmor());
        l.start.addObject(new FireWand());
    }

    private static void addMonsters(Locations l) {
        // Add monsters separately.
        l.dragonLair.addMonster(new Dragon("GomGom", "final boss", l.dragonLair));
        l.cave.addMonster(new Dwarfs("GriGri", "i fly", l.cave));
        l.village.addMonster(new Trolls("Gaga", "i am a monster", l.village));
        l.cavern.addMonster(new Dwarfs("BriBri", "i am sick", l.cavern));

        // Monsters also in start.
        l.start.addMonster(new Dwarfs("Br", "i am sick", l.start));
        l.start.addMonster(new Dragon("Bo", "i am sick", l.start));
        l.start.addMonster(new Trolls("Bl", "i am sick", l.start));
    }

    private static void addNPCs(Locations l) {
        // Add npcs separately.
        l.start.addNPC(new Guide("guide", " i'm the guide ", l.start, "salut"));
        l.start.addNPC(new Healer("healer", " i'm the giving ", l.start, 12));
        l.start.addNPC(new Trader("trader", " i'm the trader ", l.start, new Apple()));
    }

    private static class Locations {
        Location dragonLair;
        Location cave;
        Location oasis;
        Location temple;
        Location cavern;
        Location village;
        Location start;
    }
}

