package adventuretextui.commands.load;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import oldgame.domain.items.Item;
import oldgame.domain.items.bag.Bag;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.location.Location;
import locationMVC.model.LocationModel;
import persistence.uiobjects.DomainFactories;
import persistence.uiobjects.SaveGame;
import persistence.uiobjects.UiObjectPersistence;

import java.io.File;
import java.util.List;

public class LoadCommandController extends mvc.Controller {

    private final LoadCommandModel model;
    private final LoadCommandView view;

    public LoadCommandController(LoadCommandModel model, LoadCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public LoadCommandModel getModel() {
        return model;
    }

    @Override
    public LoadCommandView getView() {
        return view;
    }

    public void execute(HeroesController hero, List<Location> allLocations, String defaultFileName) {
        // Charge une sauvegarde puis re-applique tout l'etat (heros + monde).
        if (hero == null) return;
        if (allLocations == null) return;

        String file = model.getFileName().isBlank() ? defaultFileName : model.getFileName();
        view.showLookingForSave(new File(file).getAbsolutePath());
        SaveGame save;
        try {
            save = UiObjectPersistence.load(file);
        } catch (RuntimeException e) {
            view.showLoadFailed(e.getMessage());
            return;
        }
        if (save == null || save.hero == null) {
            view.showNoSave();
            return;
        }

        applyWorld(allLocations, save);
        LocationModel.armExplicitLayoutsFromSave(save.locations);
        applyHero(hero, allLocations, save.hero);
        view.showLoadedHero(
                hero.getModel().getName(),
                hero.getModel().getLevel(),
                hero.getModel().getCurrentHealth(),
                hero.getModel().getMaxHealth(),
                hero.getModel().getLocationName()
        );
        hero.render();
    }

    private void applyHero(HeroesController hero, List<Location> allLocations, SaveGame.HeroState s) {
        // Applique l'etat sauvegarde au heros courant.
        hero.getModel().setLevel(s.level);
        hero.getModel().setXP(s.xp);
        hero.getModel().setMaxHealth(s.maxHp);
        hero.getModel().setCurrentHealth(s.currentHp);
        hero.getModel().setResourceName(s.resourceName);
        hero.getModel().setMaxResource(s.maxResource);
        hero.getModel().setCurrentResource(s.currentResource);

        // Contenu du sac
        Bag bag = hero.getModel().domainHero().getBag();
        for (Item it : bag.getItems()) {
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

        // Equipement
        hero.getModel().domainHero().unequipWeapon();
        hero.getModel().domainHero().unequipEquipment();

        Item weapon = DomainFactories.createItem(s.equippedWeaponType != null ? s.equippedWeaponType : s.equippedWeaponName);
        if (weapon instanceof oldgame.domain.items.weapons.Weapon w) {
            hero.getModel().domainHero().equipWeapon(w);
        }

        Item armor = DomainFactories.createItem(s.equippedArmorType != null ? s.equippedArmorType : s.equippedArmorName);
        if (armor instanceof oldgame.domain.items.equipment.Equipment e) {
            hero.getModel().domainHero().equipEquipment(e);
        }

        if (s.roomName != null) {
            Location loc = allLocations.stream()
                    .filter(l -> l != null && l.getName().equalsIgnoreCase(s.roomName))
                    .findFirst()
                    .orElse(null);
            if (loc != null) hero.getModel().domainHero().setStartingRoom(loc);
        }
    }

    private void applyWorld(List<Location> allLocations, SaveGame save) {
        // Re-applique les objets et monstres dans chaque location.
        if (save.locations == null) return;

        for (SaveGame.LocationState ls : save.locations) {
            if (ls == null || ls.name == null) continue;
            Location loc = allLocations.stream()
                    .filter(l -> l != null && l.getName().equalsIgnoreCase(ls.name))
                    .findFirst()
                    .orElse(null);
            if (loc == null) continue;

            // Objets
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

            // Monstres
            loc.getMonsters().clear();
            if (ls.monsters != null) {
                for (SaveGame.MonsterState ms : ls.monsters) {
                    if (ms == null) continue;
                    Monsters m = DomainFactories.createMonster(ms.type != null ? ms.type : ms.name, ms.name, loc);
                    if (m == null) continue;
                    m.setMaxHealth(ms.maxHp);
                    m.setCurrentHealth(ms.currentHp);
                    m.setXpReward(ms.xpReward);
                    loc.addMonster(m);
                }
            }
        }
    }
}

