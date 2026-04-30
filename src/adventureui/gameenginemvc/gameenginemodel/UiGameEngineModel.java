package adventureui.gameenginemvc.gameenginemodel;

import adventureui.combatantsmvc.heroesmvc.assassins.AssassinsModel;
import adventureui.combatantsmvc.heroesmvc.mages.MagesModel;
import adventureui.combatantsmvc.heroesmvc.warriors.WarriorsModel;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.monstersmvc.dragonsmvc.DragonModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.trollsmvc.TrollsModel;
import oldgame.domain.character.combatants.heroes.Assassins;
import oldgame.domain.character.combatants.heroes.Mages;
import oldgame.domain.character.combatants.heroes.Warriors;
import oldgame.domain.character.combatants.monsters.Dragon;
import oldgame.domain.character.combatants.monsters.Dwarfs;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.combatants.monsters.Trolls;
import oldgame.domain.location.Location;
import java.util.ArrayList;
import java.util.List;
import gamemapMVC.model.GameMapModel;
import locationMVC.model.LocationModel;
import mvc.Model;

public class UiGameEngineModel implements Model {

    private boolean initialized = false;

    private GameMapModel map;
    private List<Location> allLocations = new ArrayList<>();

    private HeroesModel heroModel;
    private MonstersModel monsterModel;
    private LocationModel locationModel;

    public enum HeroKind {
        WARRIOR,
        MAGE,
        ASSASSIN
    }

    @Override
    public void run() {
        if (initialized) {
            return;
        }
        initWorld(HeroKind.ASSASSIN, null);
        initialized = true;
    }

    public void initWorld(HeroKind heroKind, GameMapModel mapModel) {
        LocationModel.clearPlacementSeeds();
        if (mapModel == null) {
            // Par defaut on prend la jungle (map simple et deja prete)
            mapModel = new gamemapMVC.model.JungleMapModel();
        }
        mapModel.run();

        map = mapModel;
        allLocations = mapModel.getAllLocations();

        Location start = mapModel.getStartingLocation();
        heroModel = createHeroModelFor(heroKind, start);

        locationModel = new LocationModel(start);
        locationModel.run();

        monsterModel = createMonsterModelFor(start);
    }

    public void resetWorld(HeroKind heroKind) {
        initialized = false;
        initWorld(heroKind, map);
        initialized = true;
    }

    public void resetWorld(HeroKind heroKind, GameMapModel mapModel) {
        initialized = false;
        initWorld(heroKind, mapModel);
        initialized = true;
    }

    public void changeLocation(Location newLocation) {
        if (newLocation == null) {
            monsterModel = null;
            return;
        }
        locationModel = new LocationModel(newLocation);
        locationModel.run();
        monsterModel = createMonsterModelFor(newLocation);
    }

    private static HeroesModel createHeroModelFor(HeroKind kind, Location start) {
        if (kind == null) kind = HeroKind.ASSASSIN;
        return switch (kind) {
            case WARRIOR -> new WarriorsModel(new Warriors("Hercule", "Strong and fearless", start));
            case MAGE -> new MagesModel(new Mages("Merlin", "Wise and powerful", start));
            case ASSASSIN -> new AssassinsModel(new Assassins("Legolas", "Swift and precise", start));
        };
    }

    public static MonstersModel createMonsterModelFor(Location location) {
        if (location == null || location.getMonsters() == null || location.getMonsters().isEmpty()) {
            return null;
        }

        Monsters monster = location.getMonsters().get(0);
        return createMonsterModelFor(monster);
    }

    public static MonstersModel createMonsterModelFor(Monsters monster) {
        if (monster == null) {
            return null;
        }

        if (monster instanceof Trolls troll) {
            return new TrollsModel(troll);
        }
        if (monster instanceof Dragon dragon) {
            return new DragonModel(dragon);
        }
        if (monster instanceof Dwarfs dwarfs) {
            return new adventureui.combatantsmvc.monstersmvc.dwarfsmvc.DwarfsModel(dwarfs);
        }

        // Type de monstre non gere : on n'affiche pas de panneau de combat.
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

    public GameMapModel getMap() {
        run();
        return map;
    }

    public List<Location> getAllLocations() {
        run();
        return allLocations;
    }
}

