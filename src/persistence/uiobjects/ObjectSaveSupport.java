package persistence.uiobjects;

import oldgame.domain.character.combatants.heroes.Heroes;
import locationMVC.model.LocationModel;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.items.Item;
import oldgame.domain.location.Location;

import java.util.ArrayList;
import java.util.List;

public class ObjectSaveSupport {

    private ObjectSaveSupport() {
        // Classe utilitaire.
    }

    static SaveGame.HeroState buildHeroState(Heroes hero) {
        // Convertit le heros en etat de sauvegarde.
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
        // Convertit la location en etat de sauvegarde.
        SaveGame.LocationState s = new SaveGame.LocationState();
        s.name = loc.getName();
        s.desc = loc.getDesc();

        for (Item it : loc.getObjects()) {
            if (it == null) continue;
            s.itemNames.add(it.getName());
            s.itemTypes.add(it.getClass().getName());
        }

        for (Item it : loc.getObjects()) {
            if (it == null) continue;
            int[] rc = LocationModel.cachedCellForItem(loc, it);
            if (rc != null) {
                s.itemGridRows.add(rc[0]);
                s.itemGridCols.add(rc[1]);
            } else {
                s.itemGridRows.add(-1);
                s.itemGridCols.add(-1);
            }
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

        for (Monsters m : loc.getMonsters()) {
            if (m == null) continue;
            int[] rc = LocationModel.cachedCellForMonster(loc, m);
            if (rc != null) {
                s.monsterGridRows.add(rc[0]);
                s.monsterGridCols.add(rc[1]);
            } else {
                s.monsterGridRows.add(-1);
                s.monsterGridCols.add(-1);
            }
        }

        return s;
    }

    static List<SaveGame.LocationState> buildLocationStates(List<Location> locations) {
        // Convertit plusieurs locations.
        List<SaveGame.LocationState> out = new ArrayList<>();
        if (locations == null) return out;
        for (Location loc : locations) {
            if (loc == null) continue;
            out.add(buildLocationState(loc));
        }
        return out;
    }
}

