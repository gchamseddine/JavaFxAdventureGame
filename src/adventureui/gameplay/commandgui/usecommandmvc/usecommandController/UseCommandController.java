package adventureui.gameplay.commandgui.usecommandmvc.usecommandController;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.usecommandmvc.usecommandModel.UseCommandModel;
import adventureui.gameplay.commandgui.usecommandmvc.usecommandView.UseCommandView;
import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.itemModel.ItemModel;
import languagesettings.GeneralLanguageSettings;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.Item;

public class UseCommandController extends mvc.Controller {

    private final UseCommandModel model;
    private final UseCommandView view;

    private final ItemModel itemModel;
    private final Item itemDomain;
    private final Heroes heroDomain;
    private final HeroesModel heroModel;
    private final BagModel bagModel;
    private final Runnable refreshBagAction;

    public UseCommandController(
        UseCommandModel model,
        UseCommandView view,
        ItemModel itemModel,
        Item itemDomain,
        Heroes heroDomain,
        HeroesModel heroModel,
        BagModel bagModel,
        Runnable refreshBagAction
    ) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.itemModel = itemModel;
        this.itemDomain = itemDomain;
        this.heroDomain = heroDomain;
        this.heroModel = heroModel;
        this.bagModel = bagModel;
        this.refreshBagAction = refreshBagAction;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> onUseClicked());
    }

    private void onUseClicked() {
        model.setItem(itemDomain);
        model.run();

        if (model.isEquipped()) {

            if (itemDomain instanceof oldgame.domain.items.weapons.Weapon newWeapon) {
                var oldWeapon = heroDomain.getEquippedWeapon();

                itemModel.use(heroDomain);
                heroDomain.getBag().removeItem(itemDomain);

                if (oldWeapon != null && oldWeapon != newWeapon) {
                    heroDomain.getBag().addItem(oldWeapon);
                }
            }

            else if (itemDomain instanceof oldgame.domain.items.equipment.Equipment newEquipment) {
                var oldEquipment = heroDomain.getEquippedEquipment();

                itemModel.use(heroDomain);
                heroDomain.getBag().removeItem(itemDomain);

                if (oldEquipment != null && oldEquipment != newEquipment) {
                    heroDomain.getBag().addItem(oldEquipment);
                }
            }
        }
        else if (model.isUsed()) {
            itemModel.use(heroDomain);
            heroDomain.getBag().removeItem(itemDomain);
        }

        heroModel.syncFromDomain();
        heroModel.syncHeroProps();

        bagModel.syncBagProps();
        refreshBagAction.run();

        if (model.isEquipped()) {
            view.displayEquipSuccess(
                GeneralLanguageSettings.itemName(model.getUsedItem())
            );
        }
        else if (model.isUsed()) {
            view.displayUseSuccess(
                GeneralLanguageSettings.itemName(model.getUsedItem())
            );
        }

        model.reset();
    }

    @Override
    public UseCommandModel getModel() {
        return model;
    }

    @Override
    public UseCommandView getView() {
        return view;
    }
}