package adventureui.Apptest;

import domain.location.Location;
import domain.character.combatants.heroes.Assassins;
import domain.character.combatants.monsters.Trolls;

import domain.items.food.CookedMeat;
import domain.items.food.HealingPotion; 
import adventureui.items.foodMVC.foodModel.CookedMeatModel;
import adventureui.items.foodMVC.foodModel.HealingPotionModel;
import adventureui.items.foodMVC.foodView.FoodView; 
import adventureui.items.foodMVC.foodController.FoodController;

import domain.items.equipment.LeatherArmor;
import domain.items.equipment.WoodenShield;
import adventureui.items.equipmentMVC.equipmentController.EquipmentController;
import adventureui.items.equipmentMVC.equipmentModel.LeatherArmorModel;
import adventureui.items.equipmentMVC.equipmentModel.WoodenShieldModel;
import adventureui.items.equipmentMVC.equipmentView.EquipmentView;

import domain.items.weapons.IronSword;
import domain.items.weapons.LongBow;
import adventureui.items.weaponsMVC.weaponsModel.IronSwordModel;
import adventureui.items.weaponsMVC.weaponsModel.LongBowModel;
import adventureui.items.weaponsMVC.weaponsView.WeaponsView;
import adventureui.items.weaponsMVC.weaponsController.WeaponsController;

import domain.items.magic.FireWand;
import domain.items.magic.HealingWand;
import domain.items.magic.IceWand;
import adventureui.items.magicMVC.magicView.MagicView;
import adventureui.items.magicMVC.magicController.MagicController;
import adventureui.items.magicMVC.magicModel.FireWandModel;
import adventureui.items.magicMVC.magicModel.HealingWandModel;
import adventureui.items.magicMVC.magicModel.IceWandModel;

import adventureui.combatantsmvc.heroesmvc.assassins.AssassinsModel;
import adventureui.combatantsmvc.heroesmvc.heroescontroller.HeroController;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;

import adventureui.combatantsmvc.monstersmvc.trollsmvc.TrollsModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monsterscontroller.MonsterController;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Location start = new Location("StartRoom", "First room");

        // ----- HERO -----
        Assassins assassinDomain = new Assassins("Ezio", "Test assassin", start);
        HeroesModel hero = new AssassinsModel(assassinDomain);

        HeroView heroView = new HeroView();
        new HeroController(hero, heroView);

        // ----- MONSTER (TROLL) -----
        Trolls trollDomain = new Trolls("Grom", "Big troll", start);
        MonstersModel monster = new TrollsModel(trollDomain);

        MonsterView monsterView = new MonsterView();
        new MonsterController(monster, monsterView);

        // ----- FOOD (MEAT) -----
        CookedMeat meatDomain = new CookedMeat();
        CookedMeatModel meatModel = new CookedMeatModel(meatDomain);

        FoodView meatView = new FoodView();
        new FoodController(meatModel, meatView);

        // ----- FOOD (POTION) -----
        HealingPotion potionDomain = new HealingPotion();
        HealingPotionModel potionModel = new HealingPotionModel(potionDomain);

        FoodView potionView = new FoodView();
        new FoodController(potionModel, potionView);

        // ----- EQUIPMENT (ARMOR) -----
        LeatherArmor armorDomain = new LeatherArmor();
        LeatherArmorModel armorModel = new LeatherArmorModel(armorDomain);

        EquipmentView armorView = new EquipmentView();
        new EquipmentController(armorModel, armorView);


        // ----- EQUIPMENT (SHIELD) -----
        WoodenShield shieldDomain = new WoodenShield();
        WoodenShieldModel shieldModel = new WoodenShieldModel(shieldDomain);

        EquipmentView shieldView = new EquipmentView();
        new EquipmentController(shieldModel, shieldView);

        // ----- WEAPONS (SWORD) -----
        IronSword swordDomain = new IronSword();
        IronSwordModel swordModel = new IronSwordModel(swordDomain);

        WeaponsView swordView = new WeaponsView();
        new WeaponsController(swordModel, swordView);

        // ----- WEAPONS (BOW) -----
        LongBow bowDomain = new LongBow();
        LongBowModel bowModel = new LongBowModel(bowDomain);

        WeaponsView bowView = new WeaponsView();
        new WeaponsController(bowModel, bowView);

        // ----- MAGIC (HEALING WAND) -----
        HealingWand healingWandDomain = new HealingWand();
        HealingWandModel healingWandModel = new HealingWandModel(healingWandDomain);

        MagicView healingWandView = new MagicView();
        new MagicController(healingWandModel, healingWandView);

        // ----- MAGIC (FIRE WAND) -----
        FireWand fireWandDomain = new FireWand();
        FireWandModel fireWandModel = new FireWandModel(fireWandDomain);

        MagicView fireWandView = new MagicView();
        new MagicController(fireWandModel, fireWandView);

        // ----- MAGIC (ICE WAND) -----
        IceWand iceWandDomain = new IceWand();
        IceWandModel iceWandModel = new IceWandModel(iceWandDomain);

        MagicView iceWandView = new MagicView();
        new MagicController(iceWandModel, iceWandView);

        // ----- HERO TEST BUTTONS -----
        Button dmgHero = new Button("Hero takes 15 dmg");
        dmgHero.setOnAction(e -> hero.takeDamage(15));

        Button healHero = new Button("Hero heal 10");
        healHero.setOnAction(e -> hero.heal(10));

        Button xpHero = new Button("Hero gain 40 XP");
        xpHero.setOnAction(e -> hero.gainXP(40));

        Button regenHero = new Button("Hero regen resource");
        regenHero.setOnAction(e -> hero.regenerateResource());


        Button useMeat = new Button("Use Meat");
        useMeat.setOnAction(e -> {
            meatModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        Button usePotion = new Button("Use Potion");
        usePotion.setOnAction(e -> {
            potionModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });
        
        Button equipArmor = new Button("Equip Armor");
        equipArmor.setOnAction(e -> {
            armorModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        Button equipShield = new Button("Equip Shield");
        equipShield.setOnAction(e -> {
            shieldModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        Button equipSword = new Button("Equip Sword");
        equipSword.setOnAction(e -> {
            swordModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        Button equipBow = new Button("Equip Bow");
        equipBow.setOnAction(e -> {
            bowModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        Button useHealingWand = new Button("Use Healing Wand");
        useHealingWand.setOnAction(e -> {
            healingWandModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        Button useFireWand = new Button("Use Fire Wand");
        useFireWand.setOnAction(e -> {
            fireWandModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        Button useIceWand = new Button("Use Ice Wand");
        useIceWand.setOnAction(e -> {
            iceWandModel.use(assassinDomain);
            hero.syncFromDomain();
            hero.syncHeroProps();
        });

        HBox heroControls = new HBox(10, dmgHero, healHero, xpHero, regenHero);

        // ----- FIGHT TEST BUTTONS -----
        Button heroAttacks = new Button("Hero attacks Troll");
        heroAttacks.setOnAction(e -> hero.attack(monster));

        Button trollAttacks = new Button("Troll attacks Hero");
        trollAttacks.setOnAction(e -> monster.attack(hero));

        Button trollRage = new Button("Troll Rage");
        trollRage.setOnAction(e -> monster.specialAction());

        HBox fightControls = new HBox(10, heroAttacks, trollAttacks, trollRage);

        // ----- LAYOUT -----
        HBox panels = new HBox(30, heroView, monsterView);
        
        HBox itemsPanel = new HBox(20, meatView, potionView, 
            armorView, shieldView,
            swordView, bowView,
            healingWandView, fireWandView, iceWandView);
        HBox itemControls = new HBox(75, useMeat, usePotion, 
            equipArmor, equipShield,
            equipSword, equipBow,
            useHealingWand, useFireWand, useIceWand);

        VBox root = new VBox(15, panels, heroControls, fightControls, itemsPanel, itemControls);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 1000, 520));
        stage.setTitle("Hero vs Monster MVC Test");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}