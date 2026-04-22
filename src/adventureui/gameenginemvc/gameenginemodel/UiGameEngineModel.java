package adventureui.gameenginemvc.gameenginemodel;

import adventureui.combatantsmvc.heroesmvc.assassins.AssassinsModel;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.monstersmvc.dragonsmvc.DragonModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.trollsmvc.TrollsModel;
import domain.character.combatants.heroes.Assassins;
import domain.character.combatants.monsters.Dragon;
import domain.character.combatants.monsters.Dwarfs;
import domain.character.combatants.monsters.Monsters;
import domain.character.combatants.monsters.Trolls;
import domain.location.GameMap;
import domain.location.Location;
import java.util.ArrayList;
import java.util.List;
import locationMVC.model.LocationModel;
import mvc.Model;

public class UiGameEngineModel implements Model {

    private boolean initialized = false;

    private GameMap map;
    private List<Location> allLocations = new ArrayList<>();

    private HeroesModel heroModel;
    private MonstersModel monsterModel;
    private LocationModel locationModel;

    @Override
    public void run() {
        if (initialized) {
            return;
        }
        initWorld();
        initialized = true;
    }

    public void initWorld() {
        map = new GameMap();
        allLocations = map.getAllLocation();

        Location start = map.getStartingLocation();
        Assassins hero = new Assassins("Player", "Default hero", start);
        heroModel = new AssassinsModel(hero);

        locationModel = new LocationModel(start);
        locationModel.run();

        monsterModel = createMonsterModelFor(start);
    }

    private static MonstersModel createMonsterModelFor(Location location) {
        if (location == null || location.getMonsters() == null || location.getMonsters().isEmpty()) {
            return null;
        }

        Monsters monster = location.getMonsters().get(0);

        if (monster instanceof Trolls troll) {
            return new TrollsModel(troll);
        }
        if (monster instanceof Dragon dragon) {
            return new DragonModel(dragon);
        }
        if (monster instanceof Dwarfs dwarfs) {
            return new adventureui.combatantsmvc.monstersmvc.dwarfsmvc.DwarfsModel(dwarfs);
        }

        // Unknown monster type: no combat panel until a supported model exists.
        return null;
    }

    public HeroesModel getHeroModel() {
        run();
        return heroModel;
    }

    public MonstersModel getMonsterModel() {
        run();
        return monsterModel;
    }

    public LocationModel getLocationModel() {
        run();
        return locationModel;
    }

    public List<Location> getAllLocations() {
        run();
        return allLocations;
    }
}

