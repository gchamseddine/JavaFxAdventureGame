package persistence.uiobjects;

import oldgame.domain.character.combatants.monsters.Dragon;
import oldgame.domain.character.combatants.monsters.Dwarfs;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.combatants.monsters.Trolls;
import oldgame.domain.items.Item;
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
import oldgame.domain.location.Location;

public class DomainFactories {

    private DomainFactories() {
        // Classe utilitaire.
    }

    public static Item createItem(String typeOrName) {
        // Cree un objet a partir d'un type/nom sauvegarde.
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
        // Cree un monstre a partir d'un type/nom sauvegarde.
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

