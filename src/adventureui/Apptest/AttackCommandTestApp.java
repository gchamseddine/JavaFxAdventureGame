package adventureui.Apptest;

import adventureui.combatantsmvc.heroesmvc.assassins.AssassinsModel;
import adventureui.combatantsmvc.heroesmvc.heroescontroller.HeroController;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;

import adventureui.combatantsmvc.monstersmvc.monsterscontroller.MonsterController;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;
import adventureui.combatantsmvc.monstersmvc.trollsmvc.TrollsModel;

import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandcontroller.AttackCommandController;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview.AttackCommandView;

import domain.character.combatants.heroes.Assassins;
import domain.character.combatants.monsters.Trolls;
import domain.location.Location;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AttackCommandTestApp extends Application {

    @Override
    public void start(Stage stage) {

        // --- Domain objects ---
        Location start = new Location("StartRoom", "First room");

        Assassins heroDomain = new Assassins("Ezio", "Test assassin", start);
        Trolls trollDomain = new Trolls("Grom", "Big troll", start);

        // --- Models ---
        HeroesModel heroModel = new AssassinsModel(heroDomain);
        MonstersModel monsterModel = new TrollsModel(trollDomain);

        // --- Views ---
        HeroView heroView = new HeroView();
        MonsterView monsterView = new MonsterView();

        // --- Controllers (bind hero/monster UI) ---
        new HeroController(heroModel, heroView);
        new MonsterController(monsterModel, monsterView);

        // --- Attack command MVC ---
        AttackCommandView attackView = new AttackCommandView("ATTACK", true, new javafx.scene.control.Button("ATTACK"));
        AttackCommandController attackController = new AttackCommandController(heroModel, monsterModel, attackView);

        // --- React to monster death ---
        attackController.monsterDeadProperty().addListener((obs, oldV, dead) -> {
            if (dead) {
                // For test: hide the monster panel when dead
                monsterView.setVisible(false);
                monsterView.setManaged(false);
            }
        });

        // --- React to hero death ---
        attackController.heroDeadProperty().addListener((obs, oldV, dead) -> {
            if (dead) {
                stage.setTitle("GAME OVER");
            }
        });

        // --- Layout ---
        HBox panels = new HBox(30, heroView, monsterView);
        VBox root = new VBox(15, panels, attackView);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 1000, 520));
        stage.setTitle("AttackCommand MVC Test");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}