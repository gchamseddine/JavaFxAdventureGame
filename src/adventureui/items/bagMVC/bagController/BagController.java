package adventureui.items.bagMVC.bagController;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javafx.beans.binding.Bindings;
import languagesettings.GeneralLanguageSettings;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.bagMVC.bagView.BagView;
import adventureui.items.equipmentMVC.equipmentController.EquipmentController;
import adventureui.items.equipmentMVC.equipmentModel.EquipmentModel;
import adventureui.items.equipmentMVC.equipmentView.EquipmentView;
import adventureui.items.foodMVC.foodController.FoodController;
import adventureui.items.foodMVC.foodModel.FoodModel;
import adventureui.items.foodMVC.foodView.FoodView;
import adventureui.items.itemController.ItemController;
import adventureui.items.magicMVC.magicController.MagicController;
import adventureui.items.magicMVC.magicModel.MagicModel;
import adventureui.items.magicMVC.magicView.MagicView;
import adventureui.items.weaponsMVC.weaponsController.WeaponsController;
import adventureui.items.weaponsMVC.weaponsModel.WeaponsModel;
import adventureui.items.weaponsMVC.weaponsView.WeaponsView;
import adventureui.gameplay.commandgui.usecommandmvc.usecommandController.UseCommandController;
import adventureui.gameplay.commandgui.usecommandmvc.usecommandModel.UseCommandModel;
import adventureui.gameplay.commandgui.usecommandmvc.usecommandView.UseCommandView;

import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.Item;
import oldgame.domain.items.equipment.Equipment;
import oldgame.domain.items.food.Food;
import oldgame.domain.items.magic.MagicItem;
import oldgame.domain.items.weapons.Weapon;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;

public class BagController extends ItemController {

    private final BagModel model;
    private final BagView view;

    private final BagCountController countController;

    private Heroes heroDomain;
    private HeroesModel heroModel;

    public BagController(BagModel model, BagView view) {
        super(model, view);
        this.model = model;
        this.view = view;

        this.countController = new BagCountController(model, view.getCountView());
        subControllers.add(countController);
    }

    public void setUseContext(Heroes heroDomain, HeroesModel heroModel) {
        this.heroDomain = heroDomain;
        this.heroModel = heroModel;
    }

    public void refreshBagView() {
        model.syncBagProps();
        refreshItemsView();
    }

    private void refreshItemsView() {
        view.getItemsView().getChildren().clear();
        subControllers.removeIf(controller -> controller != countController);

        Map<String, Integer> counts = new HashMap<>();
        for (Item item : model.domainBag().getItems()) {
            String key = item.getClass().getSimpleName();
            counts.put(key, counts.getOrDefault(key, 0) + 1);
        }

        Set<String> displayed = new HashSet<>();

        for (Item item : model.domainBag().getItems()) {
            String itemKey = item.getClass().getSimpleName();

            if (displayed.contains(itemKey)) continue;
            displayed.add(itemKey);

            int quantity = counts.get(itemKey);

            if (item instanceof Food food) {
                FoodModel foodModel = new FoodModel(food);
                foodModel.setImage(resolveImage(item));

                FoodView foodView = new FoodView();
                FoodController foodController = new FoodController(foodModel, foodView);

                foodView.getNameView().textProperty().unbind();
                foodView.getNameView().textProperty().bind(
                    Bindings.createStringBinding(
                        () -> GeneralLanguageSettings.itemName(item) + " x" + quantity,
                        GeneralLanguageSettings.currentLanguageProperty()
                    )
                );

                UseCommandModel useModel = new UseCommandModel();
                UseCommandView useView = new UseCommandView();

                UseCommandController useController = new UseCommandController(
                        useModel,
                        useView,
                        foodModel,
                        item,
                        heroDomain,
                        heroModel,
                        model,
                        this::refreshBagView
                );

                VBox box = new VBox(5, foodView, useView);

                subControllers.add(foodController);
                subControllers.add(useController);
                view.getItemsView().getChildren().add(box);
            }

            else if (item instanceof Equipment equipment) {
                EquipmentModel equipmentModel = new EquipmentModel(equipment);
                equipmentModel.setImage(resolveImage(item));

                EquipmentView equipmentView = new EquipmentView();
                EquipmentController equipmentController = new EquipmentController(equipmentModel, equipmentView);

                equipmentView.getNameView().textProperty().unbind();
                equipmentView.getNameView().textProperty().bind(
                    Bindings.createStringBinding(
                        () -> GeneralLanguageSettings.itemName(item) + " x" + quantity,
                        GeneralLanguageSettings.currentLanguageProperty()
                    )
                );

                UseCommandModel useModel = new UseCommandModel();
                UseCommandView useView = new UseCommandView();

                UseCommandController useController = new UseCommandController(
                        useModel,
                        useView,
                        equipmentModel,
                        item,
                        heroDomain,
                        heroModel,
                        model,
                        this::refreshBagView
                );

                VBox box = new VBox(5, equipmentView, useView);

                subControllers.add(equipmentController);
                subControllers.add(useController);
                view.getItemsView().getChildren().add(box);
            }

            else if (item instanceof Weapon weapon) {
                WeaponsModel weaponModel = new WeaponsModel(weapon);
                weaponModel.setImage(resolveImage(item));

                WeaponsView weaponView = new WeaponsView();
                WeaponsController weaponController = new WeaponsController(weaponModel, weaponView);

                weaponView.getNameView().textProperty().unbind();
                weaponView.getNameView().textProperty().bind(
                    Bindings.createStringBinding(
                        () -> GeneralLanguageSettings.itemName(item) + " x" + quantity,
                        GeneralLanguageSettings.currentLanguageProperty()
                    )
                );

                UseCommandModel useModel = new UseCommandModel();
                UseCommandView useView = new UseCommandView();

                UseCommandController useController = new UseCommandController(
                        useModel,
                        useView,
                        weaponModel,
                        item,
                        heroDomain,
                        heroModel,
                        model,
                        this::refreshBagView
                );

                VBox box = new VBox(5, weaponView, useView);

                subControllers.add(weaponController);
                subControllers.add(useController);
                view.getItemsView().getChildren().add(box);
            }

            else if (item instanceof MagicItem magicItem) {
                MagicModel magicModel = new MagicModel(magicItem);
                magicModel.setImage(resolveImage(item));

                MagicView magicView = new MagicView();
                MagicController magicController = new MagicController(magicModel, magicView);

                magicView.getNameView().textProperty().unbind();
                magicView.getNameView().textProperty().bind(
                    Bindings.createStringBinding(
                        () -> GeneralLanguageSettings.itemName(item) + " x" + quantity,
                        GeneralLanguageSettings.currentLanguageProperty()
                    )
                );

                UseCommandModel useModel = new UseCommandModel();
                UseCommandView useView = new UseCommandView();

                UseCommandController useController = new UseCommandController(
                        useModel,
                        useView,
                        magicModel,
                        item,
                        heroDomain,
                        heroModel,
                        model,
                        this::refreshBagView
                );

                VBox box = new VBox(5, magicView, useView);

                subControllers.add(magicController);
                subControllers.add(useController);
                view.getItemsView().getChildren().add(box);
            }
        }
    }

    private Image resolveImage(Item item) {
        String path = switch (item.getClass().getSimpleName()) {
            case "Apple" -> "/ressources/images/apple.png";
            case "CookedMeat" -> "/ressources/images/cookedmeat.png";
            case "HealingPotion" -> "/ressources/images/potion.png";
            case "LeatherArmor" -> "/ressources/images/armor.png";
            case "WoodenShield" -> "/ressources/images/shield.png";
            case "IronSword" -> "/ressources/images/sword.png";
            case "BattleAxe" -> "/ressources/images/battleaxe.png";
            case "LongBow" -> "/ressources/images/longbow.png";
            case "HealingWand" -> "/ressources/images/healingwand.png";
            case "FireWand" -> "/ressources/images/firewand.png";
            case "IceWand" -> "/ressources/images/icewand.png";
            default -> "/ressources/images/apple.png";
        };

        return new Image(
                java.util.Objects.requireNonNull(
                        getClass().getResourceAsStream(path)
                )
        );
    }

    @Override
    public BagModel getModel() {
        return model;
    }

    @Override
    public BagView getView() {
        return view;
    }
}