package persistence.uiobjects;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SaveGame implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public HeroState hero;
    public List<LocationState> locations = new ArrayList<>();

    public static class HeroState implements Serializable {
        @Serial private static final long serialVersionUID = 1L;

        public String name;
        public int level;
        public int xp;
        public int currentHp;
        public int maxHp;
        public String resourceName;
        public int currentResource;
        public int maxResource;
        public String roomName;

        public List<String> bagItemNames = new ArrayList<>();
        public List<String> bagItemTypes = new ArrayList<>();
        public String equippedWeaponName;
        public String equippedArmorName;
        public String equippedWeaponType;
        public String equippedArmorType;
    }

    public static class LocationState implements Serializable {
        @Serial private static final long serialVersionUID = 1L;

        public String name;
        public String desc;
        public List<String> itemNames = new ArrayList<>();
        public List<String> itemTypes = new ArrayList<>();
        public List<MonsterState> monsters = new ArrayList<>();
    }

    public static class MonsterState implements Serializable {
        @Serial private static final long serialVersionUID = 1L;

        public String name;
        public String type;
        public int currentHp;
        public int maxHp;
        public int xpReward;
    }
}

