package adventureui.Apptest;

import adventureui.combatantsmvc.heroesmvc.assassins.AssassinsModel;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.trollsmvc.TrollsModel;
import adventureui.gameplay.GameplayWiring;
import adventureui.gameplay.GameplayWiring.HeroMonsterPanels;
import adventureui.gameplay.GameplayWiring.WiredAttack;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandview.TakeCommandView;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView.BagCommandView;
import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandView.LanguageCommandView;
import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandModel.LanguageCommandModel;
import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandController.LanguageCommandController;
import adventureui.items.bagMVC.bagModel.BagModel;
import domain.character.combatants.heroes.Assassins;
import domain.character.combatants.monsters.Trolls;
import domain.location.Location;
import domain.items.bag.Bag;
import domain.items.food.HealingPotion;
import domain.items.food.Apple;
import domain.items.magic.FireWand;
import domain.items.equipment.LeatherArmor;
import domain.items.weapons.IronSword;
import domain.items.weapons.BattleAxe;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import locationMVC.model.LocationModel;

/**
 * Standalone JavaFX smoke test: hero vs troll, attack / bag / take / quit.
 */
public class AttackCommandTestApp extends Application {

    @Override
    public void start(Stage stage) {
        Location start = new Location("StartRoom", "First room");

        Assassins heroDomain = new Assassins("Ezio", "Test assassin", start);
        Bag bagDomain = heroDomain.getBag();
        bagDomain.addItem(new HealingPotion());
        bagDomain.addItem(new Apple());
        bagDomain.addItem(new Apple());
        bagDomain.addItem(new Apple());
        bagDomain.addItem(new LeatherArmor());
        bagDomain.addItem(new IronSword());
        bagDomain.addItem(new IronSword());
        bagDomain.addItem(new BattleAxe());
        bagDomain.addItem(new FireWand());

        BagModel bagModel = new BagModel(bagDomain);
        Trolls trollDomain = new Trolls("Grom", "Big troll", start);

        HeroesModel heroModel = new AssassinsModel(heroDomain);
        MonstersModel monsterModel = new TrollsModel(trollDomain);

        LocationModel locationModel = new LocationModel(start);
        locationModel.run();

        HeroMonsterPanels panels = GameplayWiring.wireHeroAndMonster(heroModel, monsterModel);
        WiredAttack attack = GameplayWiring.wireAttack(heroModel, monsterModel);
        QuitCommandView quitView = GameplayWiring.wireQuit(stage).quitView;

        TakeCommandView takeView = GameplayWiring.wireTake(heroModel, locationModel, null);

        BagCommandView bagView = GameplayWiring.wireBag(stage, bagModel, heroModel);

        LanguageCommandModel languageModel = new LanguageCommandModel();
        LanguageCommandView languageView = new LanguageCommandView();
        new LanguageCommandController(languageModel, languageView, stage);

        attack.attackController.monsterDeadProperty().addListener((obs, oldV, dead) -> {
            if (dead) {
                panels.monsterView.hide();
            }
        });

        attack.attackController.heroDeadProperty().addListener((obs, oldV, dead) -> {
            if (dead) {
                stage.setTitle("GAME OVER");
                attack.attackView.setDisable(true);
                takeView.setDisable(true);
            }
        });

        HBox commands = new HBox(10, attack.attackView, bagView, takeView, languageView, quitView);
        HBox combatRow = new HBox(30, panels.heroView, panels.monsterView);
        VBox root = new VBox(15, combatRow, commands);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 1000, 520);
        stage.setScene(scene);
        stage.setTitle("Attack + Take + Quit MVC Test");
        stage.show();

        root.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
