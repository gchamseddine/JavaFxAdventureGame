package adventuretextui.world;

import oldgame.domain.character.combatants.monsters.Dragon;
import oldgame.domain.character.combatants.monsters.Dwarfs;
import oldgame.domain.character.combatants.monsters.Trolls;
import oldgame.domain.character.npcs.Guide;
import oldgame.domain.character.npcs.Healer;
import oldgame.domain.character.npcs.Trader;
import oldgame.domain.items.equipment.LeatherArmor;
import oldgame.domain.items.equipment.WoodenShield;
import oldgame.domain.items.food.Apple;
import oldgame.domain.items.food.CookedMeat;
import oldgame.domain.items.food.HealingPotion;
import oldgame.domain.items.magic.FireWand;
import oldgame.domain.items.magic.HealingWand;
import oldgame.domain.items.magic.IceWand;
import oldgame.domain.items.weapons.BattleAxe;
import oldgame.domain.items.weapons.IronSword;
import oldgame.domain.items.weapons.LongBow;
import oldgame.domain.location.Direction;
import oldgame.domain.location.Location;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.location.exits.SecretCodeExit;
import oldgame.domain.location.exits.SimpleExit;

import java.util.ArrayList;
import java.util.List;

public class WorldFactory {

    private WorldFactory() {
        // Classe utilitaire.
    }

    public static World createDefaultWorld() {
        // Construit le monde par etapes (lieux/sorties/objets/monstres/pnj).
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
        // Cree d'abord tous les lieux.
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
        // Ajoute les sorties dans une etape a part.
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
        // Enregistre une sortie avec des cles (direction + nom de destination).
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
        // Ajoute une cle de recherche pour une sortie.
        if (from == null || exit == null || key == null) return;
        String k = key.trim().toLowerCase();
        if (k.isEmpty()) return;
        from.addExits(k, exit);
    }

    private static String directionKey(Direction d) {
        // Nom complet de la direction.
        return d == null ? "" : d.name().toLowerCase();
    }

    private static String directionShort(Direction d) {
        // Lettre courte pour la direction.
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
        // Ajoute les objets a part.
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
        // Ajoute les monstres a part.
        l.dragonLair.addMonster(new Dragon("GomGom", "final boss", l.dragonLair));
        l.cave.addMonster(new Dwarfs("GriGri", "i fly", l.cave));
        l.village.addMonster(new Trolls("Gaga", "i am a monster", l.village));
        l.cavern.addMonster(new Dwarfs("BriBri", "i am sick", l.cavern));

        // Aussi des monstres au depart.
        l.start.addMonster(new Dwarfs("Br", "i am sick", l.start));
        l.start.addMonster(new Dragon("Bo", "i am sick", l.start));
        l.start.addMonster(new Trolls("Bl", "i am sick", l.start));
    }

    private static void addNPCs(Locations l) {
        // Ajoute les PNJ a part.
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

