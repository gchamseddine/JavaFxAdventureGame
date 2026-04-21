package adventureui.items.bagMVC.bagController;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.bagMVC.bagView.BagView;
import adventureui.items.equipmentMVC.equipmentController.EquipmentController;
import adventureui.items.equipmentMVC.equipmentModel.EquipmentModel;
import adventureui.items.equipmentMVC.equipmentView.EquipmentView;
import adventureui.items.foodMVC.foodController.FoodController;
import adventureui.items.foodMVC.foodModel.FoodModel;
import adventureui.items.foodMVC.foodView.FoodView;
import adventureui.items.itemController.ItemController;
import adventureui.items.itemModel.ItemModel;
import adventureui.items.magicMVC.magicController.MagicController;
import adventureui.items.magicMVC.magicModel.MagicModel;
import adventureui.items.magicMVC.magicView.MagicView;
import adventureui.items.weaponsMVC.weaponsController.WeaponsController;
import adventureui.items.weaponsMVC.weaponsModel.WeaponsModel;
import adventureui.items.weaponsMVC.weaponsView.WeaponsView;
import domain.items.Item;
import domain.items.equipment.Equipment;
import domain.items.food.Food;
import domain.items.magic.MagicItem;
import domain.items.weapons.Weapon;
import javafx.scene.image.Image;

public class BagController extends ItemController {

    private final BagModel model;
    private final BagView view;

    private final BagCountController countController;

    public BagController(BagModel model, BagView view) {
        super(model, view);
        this.model = model;
        this.view = view;

        this.countController = new BagCountController(model, view.getCountView());
        subControllers.add(countController);

        refreshItemsView();
    }

    private void refreshItemsView() {
        view.getItemsView().getChildren().clear();
        subControllers.removeIf(controller -> controller != countController);

        Map<String, Integer> counts = new HashMap<>();
        for (Item item : model.domainBag().getItems()) {
            counts.put(item.getName(), counts.getOrDefault(item.getName(), 0) + 1);
        }

        Set<String> displayed = new HashSet<>();

        for (Item item : model.domainBag().getItems()) {
            String itemName = item.getName();

            if (displayed.contains(itemName)) {
                continue;
            }
            displayed.add(itemName);

            int quantity = counts.get(itemName);

            if (item instanceof Food food) {
                FoodModel foodModel = new FoodModel(food);
                foodModel.setImage(resolveImage(item));

                FoodView foodView = new FoodView();
                FoodController foodController = new FoodController(foodModel, foodView);

                foodView.getNameView().textProperty().unbind();
                foodView.getNameView().setText(itemName + " x" + quantity);

                subControllers.add(foodController);
                view.getItemsView().getChildren().add(foodView);
            }
            else if (item instanceof Equipment equipment) {
                EquipmentModel equipmentModel = new EquipmentModel(equipment);
                equipmentModel.setImage(resolveImage(item));

                EquipmentView equipmentView = new EquipmentView();
                EquipmentController equipmentController = new EquipmentController(equipmentModel, equipmentView);

                equipmentView.getNameView().textProperty().unbind();
                equipmentView.getNameView().setText(itemName + " x" + quantity);

                subControllers.add(equipmentController);
                view.getItemsView().getChildren().add(equipmentView);
            }
            else if (item instanceof Weapon weapon) {
                WeaponsModel weaponModel = new WeaponsModel(weapon);
                weaponModel.setImage(resolveImage(item));

                WeaponsView weaponView = new WeaponsView();
                WeaponsController weaponController = new WeaponsController(weaponModel, weaponView);

                weaponView.getNameView().textProperty().unbind();
                weaponView.getNameView().setText(itemName + " x" + quantity);

                subControllers.add(weaponController);
                view.getItemsView().getChildren().add(weaponView);
            }
            else if (item instanceof MagicItem magicItem) {
                MagicModel magicModel = new MagicModel(magicItem);
                magicModel.setImage(resolveImage(item));

                MagicView magicView = new MagicView();
                MagicController magicController = new MagicController(magicModel, magicView);

                magicView.getNameView().textProperty().unbind();
                magicView.getNameView().setText(itemName + " x" + quantity);

                subControllers.add(magicController);
                view.getItemsView().getChildren().add(magicView);
            }
        }
    }

   private Image resolveImage(Item item) {
        String path = switch (item.getName()) {
            case "Apple" -> "/ressources/images/apple.png";
            case "CookedMeat" -> "/ressources/images/cookedmeat.png";
            case "Potiondesoin" -> "/ressources/images/potion.png";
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

        var stream = getClass().getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalStateException("Image not found for item " + item.getName() + " at path: " + path);
        }

        return new Image(stream);
    }

    public void refreshBagView() {
        model.syncBagProps();
        refreshItemsView();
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