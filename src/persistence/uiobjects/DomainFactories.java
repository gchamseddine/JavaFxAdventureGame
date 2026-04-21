package persistence.uiobjects;

import domain.character.combatants.monsters.Dragon;
import domain.character.combatants.monsters.Dwarfs;
import domain.character.combatants.monsters.Monsters;
import domain.character.combatants.monsters.Trolls;
import domain.items.Item;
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
import domain.location.Location;

public class DomainFactories {

    private DomainFactories() {
        // Utility class.
    }

    public static Item createItem(String typeOrName) {
        // Create an item instance from a saved type/name.
        if (typeOrName == null) return null;
        String key = typeOrName.trim();
        if (key.isEmpty()) return null;

        String simple = key.contains(".") ? key.substring(key.lastIndexOf('.') + 1) : key;

        return switch (simple) {
            case "Apple" -> new Apple();
            case "CookedMeat" -> new CookedMeat();
            case "HealingPotion" -> new HealingPotion();
            case "LeatherArmor" -> new LeatherArmor();
            case "WoodenShield" -> new WoodenShield();
            case "IronSword" -> new IronSword();
            case "BattleAxe" -> new BattleAxe();
            case "LongBow" -> new LongBow();
            case "HealingWand" -> new HealingWand();
            case "FireWand" -> new FireWand();
            case "IceWand" -> new IceWand();
            default -> null;
        };
    }

    public static Monsters createMonster(String typeOrName, String name, Location location) {
        // Create a monster instance from a saved type/name.
        if (typeOrName == null) return null;
        String key = typeOrName.trim();
        if (key.isEmpty()) return null;
        String simple = key.contains(".") ? key.substring(key.lastIndexOf('.') + 1) : key;

        String safeName = (name == null || name.isBlank()) ? simple : name;
        String desc = "";

        return switch (simple) {
            case "Dragon" -> new Dragon(safeName, desc, location);
            case "Trolls" -> new Trolls(safeName, desc, location);
            case "Dwarfs" -> new Dwarfs(safeName, desc, location);
            default -> null;
        };
    }
}

