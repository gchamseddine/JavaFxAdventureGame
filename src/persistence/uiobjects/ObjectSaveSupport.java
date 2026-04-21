package persistence.uiobjects;

import domain.character.combatants.heroes.Heroes;
import domain.character.combatants.monsters.Monsters;
import domain.items.Item;
import domain.location.Location;

import java.util.ArrayList;
import java.util.List;

public class ObjectSaveSupport {

    private ObjectSaveSupport() {
        // Utility class.
    }

    static SaveGame.HeroState buildHeroState(Heroes hero) {
        // Convert hero to save state.
        SaveGame.HeroState s = new SaveGame.HeroState();
        s.name = hero.getName();
        s.level = hero.getLevel();
        s.xp = hero.getXP();
        s.currentHp = hero.getCurrentHealth();
        s.maxHp = hero.getMaxHealth();
        s.resourceName = hero.getResourceName();
        s.currentResource = hero.getCurrentResource();
        s.maxResource = hero.getMaxResource();
        s.roomName = hero.getstartingRoom() == null ? null : hero.getstartingRoom().getName();

        for (Item it : hero.getBag().getItems()) {
            if (it == null) continue;
            s.bagItemNames.add(it.getName());
            s.bagItemTypes.add(it.getClass().getName());
        }

        s.equippedWeaponName = hero.getEquippedWeapon() == null ? null : hero.getEquippedWeapon().getName();
        s.equippedArmorName = hero.getEquippedEquipment() == null ? null : hero.getEquippedEquipment().getName();
        s.equippedWeaponType = hero.getEquippedWeapon() == null ? null : hero.getEquippedWeapon().getClass().getName();
        s.equippedArmorType = hero.getEquippedEquipment() == null ? null : hero.getEquippedEquipment().getClass().getName();
        return s;
    }

    static SaveGame.LocationState buildLocationState(Location loc) {
        // Convert location to save state.
        SaveGame.LocationState s = new SaveGame.LocationState();
        s.name = loc.getName();
        s.desc = loc.getDesc();

        for (Item it : loc.getObjects()) {
            if (it == null) continue;
            s.itemNames.add(it.getName());
            s.itemTypes.add(it.getClass().getName());
        }

        for (Monsters m : loc.getMonsters()) {
            if (m == null) continue;
            SaveGame.MonsterState ms = new SaveGame.MonsterState();
            ms.name = m.getName();
            ms.type = m.getClass().getName();
            ms.currentHp = m.getCurrentHealth();
            ms.maxHp = m.getMaxHealth();
            ms.xpReward = m.getXpReward();
            s.monsters.add(ms);
        }

        return s;
    }

    static List<SaveGame.LocationState> buildLocationStates(List<Location> locations) {
        // Convert many locations.
        List<SaveGame.LocationState> out = new ArrayList<>();
        if (locations == null) return out;
        for (Location loc : locations) {
            if (loc == null) continue;
            out.add(buildLocationState(loc));
        }
        return out;
    }
}

