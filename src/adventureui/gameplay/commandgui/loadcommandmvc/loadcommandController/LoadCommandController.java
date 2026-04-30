package adventureui.gameplay.commandgui.loadcommandmvc.loadcommandController;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.loadcommandmvc.loadcommandModel.LoadCommandModel;
import adventureui.gameplay.commandgui.loadcommandmvc.loadcommandView.LoadCommandView;
import gamemapMVC.model.GameMapModel;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import locationMVC.model.LocationModel;
import mvc.Controller;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.items.Item;
import oldgame.domain.items.bag.Bag;
import oldgame.domain.location.Location;
import persistence.uiobjects.DomainFactories;
import persistence.uiobjects.SaveGame;
import persistence.uiobjects.UiObjectPersistence;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class LoadCommandController extends Controller {

    private final LoadCommandModel model;
    private final LoadCommandView view;
    private final HeroesModel heroModel;
    private final GameMapModel mapModel;
    private final Stage ownerStage;
    private final Runnable afterLoad;

    public LoadCommandController(
            LoadCommandModel model,
            LoadCommandView view,
            HeroesModel heroModel,
            GameMapModel mapModel,
            Stage ownerStage,
            Runnable afterLoad
    ) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.heroModel = heroModel;
        this.mapModel = mapModel;
        this.ownerStage = ownerStage;
        this.afterLoad = afterLoad;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> loadAction());
    }

    private void loadAction() {
        if (heroModel == null || mapModel == null) {
            view.displayLoadFailed("missing game state");
            return;
        }

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Load Game");
        File file = chooser.showOpenDialog(ownerStage);

        if (file == null) return;

        model.setFileName(file.getAbsolutePath());

        SaveGame save;
        try {
            save = UiObjectPersistence.load(model.getFileName());
        } catch (RuntimeException e) {
            view.displayLoadFailed(e.getMessage());
            return;
        }

        if (save == null || save.hero == null) {
            view.displayNoSave();
            return;
        }

        List<Location> allLocations = mapModel.getAllLocations();

        applyWorld(allLocations, save);
        LocationModel.armExplicitLayoutsFromSave(save.locations);
        applyHero(allLocations, save.hero);
        LocationModel.restorePlacementSeeds(save.locationPlacementSeeds);
        LocationModel.restoreLoadedPlayerPosition(save.hero.roomName, save.hero.playerRow, save.hero.playerCol);

        heroModel.syncFromDomain();
        heroModel.syncHeroProps();

        if (afterLoad != null) {
            afterLoad.run();
        }

        view.displayLoadedHero(
            heroModel.getHero().getName(),
            heroModel.getLevel(),
            heroModel.getCurrentHealth(),
            heroModel.getMaxHealth(),
            heroModel.locationProperty().get()
        );

        model.reset();
    }

    private void applyHero(List<Location> allLocations, SaveGame.HeroState s) {
        heroModel.setLevel(s.level);
        heroModel.setXP(s.xp);
        heroModel.setMaxHealth(s.maxHp);
        heroModel.setCurrentHealth(s.currentHp);
        heroModel.setResourceName(s.resourceName);
        heroModel.setMaxResource(s.maxResource);
        heroModel.setCurrentResource(s.currentResource);

        Bag bag = heroModel.getHero().getBag();

        for (Item it : new ArrayList<>(bag.getItems())) {
            bag.removeItem(it);
        }

        int n = (s.bagItemTypes != null && !s.bagItemTypes.isEmpty())
                ? s.bagItemTypes.size()
                : (s.bagItemNames == null ? 0 : s.bagItemNames.size());

        for (int i = 0; i < n; i++) {
            String key = (s.bagItemTypes != null && i < s.bagItemTypes.size() && s.bagItemTypes.get(i) != null)
                    ? s.bagItemTypes.get(i)
                    : (s.bagItemNames != null && i < s.bagItemNames.size() ? s.bagItemNames.get(i) : null);

            Item item = DomainFactories.createItem(key);
            if (item != null) bag.addItem(item);
        }

        heroModel.getHero().unequipWeapon();
        heroModel.getHero().unequipEquipment();

        Item weapon = DomainFactories.createItem(
            s.equippedWeaponType != null ? s.equippedWeaponType : s.equippedWeaponName
        );

        if (weapon instanceof oldgame.domain.items.weapons.Weapon w) {
            heroModel.getHero().equipWeapon(w);
        }

        Item armor = DomainFactories.createItem(
            s.equippedArmorType != null ? s.equippedArmorType : s.equippedArmorName
        );

        if (armor instanceof oldgame.domain.items.equipment.Equipment e) {
            heroModel.getHero().equipEquipment(e);
        }

        if (s.roomName != null) {
            Location loc = allLocations.stream()
                    .filter(l -> l != null && l.getName().equalsIgnoreCase(s.roomName))
                    .findFirst()
                    .orElse(null);

            if (loc != null) {
                heroModel.getHero().setStartingRoom(loc);
            }
        }
    }

    private void applyWorld(List<Location> allLocations, SaveGame save) {
        if (save.locations == null) return;

        for (SaveGame.LocationState ls : save.locations) {
            if (ls == null || ls.name == null) continue;

            Location loc = allLocations.stream()
                    .filter(l -> l != null && l.getName().equalsIgnoreCase(ls.name))
                    .findFirst()
                    .orElse(null);

            if (loc == null) continue;

            loc.getObjects().clear();

            if (ls.itemTypes != null && !ls.itemTypes.isEmpty()) {
                for (String type : ls.itemTypes) {
                    Item it = DomainFactories.createItem(type);
                    if (it != null) loc.addObject(it);
                }
            } else if (ls.itemNames != null) {
                for (String name : ls.itemNames) {
                    Item it = DomainFactories.createItem(name);
                    if (it != null) loc.addObject(it);
                }
            }

            loc.getMonsters().clear();

            if (ls.monsters != null) {
                for (SaveGame.MonsterState ms : ls.monsters) {
                    if (ms == null) continue;

                    Monsters m = DomainFactories.createMonster(
                        ms.type != null ? ms.type : ms.name,
                        ms.name,
                        loc
                    );

                    if (m == null) continue;

                    m.setMaxHealth(ms.maxHp);
                    m.setCurrentHealth(ms.currentHp);
                    m.setXpReward(ms.xpReward);
                    loc.addMonster(m);
                }
            }
        }
    }

    @Override
    public LoadCommandModel getModel() {
        return model;
    }

    @Override
    public LoadCommandView getView() {
        return view;
    }
}
