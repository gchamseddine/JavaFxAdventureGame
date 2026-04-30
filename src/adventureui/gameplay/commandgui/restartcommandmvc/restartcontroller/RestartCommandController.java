package adventureui.gameplay.commandgui.restartcommandmvc.restartcontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.restartcommandmvc.restartmodel.RestartCommandModel;
import adventureui.gameplay.commandgui.restartcommandmvc.restartview.RestartCommandView;
import oldgame.domain.items.Item;
import oldgame.domain.items.bag.Bag;
import oldgame.domain.location.Location;
import gamemapMVC.model.GameMapModel;
import languagesettings.GeneralLanguageSettings;

import java.util.ArrayList;
import mvc.Controller;

public class RestartCommandController extends Controller {

    private final RestartCommandModel model;
    private final RestartCommandView view;
    private final HeroesModel hero;
    private final GameMapModel mapModel;
    private final Runnable afterRestart;

    public RestartCommandController(
            RestartCommandModel model,
            RestartCommandView view,
            HeroesModel hero,
            GameMapModel mapModel,
            Runnable afterRestart) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.hero = hero;
        this.mapModel = mapModel;
        this.afterRestart = afterRestart;
        initView();
    }

    @Override
    public RestartCommandModel getModel() {
        return model;
    }

    @Override
    public RestartCommandView getView() {
        return view;
    }

    private void initView() {
        view.getRestartButton().setOnAction(e -> restart());
    }

    private void restart() {
        if (hero == null || mapModel == null) {
            view.displayRestartFailed(
                GeneralLanguageSettings.text("restart.missing_state")
            );
            return;
        }

        view.displayRestarting();

        // Rebuild the map world (locations/items/monsters) from scratch.
        mapModel.getAllLocations().clear();
        mapModel.run();

        Location start = mapModel.getStartingLocation();
        if (start != null) {
            hero.getHero().setStartingRoom(start);
        }

        // Reset hero progression + inventory/equipment (keep same hero type instance).
        hero.setLevel(1);
        hero.setXP(0);
        hero.setMaxHealth(100);
        hero.setCurrentHealth(hero.getMaxHealth());

        hero.getHero().unequipWeapon();
        hero.getHero().unequipEquipment();

        Bag bag = hero.getHero().getBag();
        for (Item it : new ArrayList<>(bag.getItems())) {
            bag.removeItem(it);
        }

        hero.setCurrentResource(hero.getMaxResource());
        hero.syncFromDomain();
        hero.syncHeroProps();

        if (afterRestart != null) {
            afterRestart.run();
        }

        view.displayRestarted();
    }
}

