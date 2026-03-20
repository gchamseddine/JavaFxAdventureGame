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

import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandcontroller.QuitCommandController;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandmodel.QuitCommandModel;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;

import adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller.MoveCommandController;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;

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

        AttackCommandView attackView = new AttackCommandView("ATTACK", true);
        QuitCommandView quitView = new QuitCommandView();
        MoveCommandView moveView = new MoveCommandView();

        // --- Controllers ---
        new HeroController(heroModel, heroView);
        new MonsterController(monsterModel, monsterView);

        AttackCommandController attackController =
                new AttackCommandController(heroModel, monsterModel, attackView);

        QuitCommandModel quitModel = new QuitCommandModel();
        new QuitCommandController(quitModel, quitView, stage);

        new MoveCommandController(heroModel, moveView);

        // --- React to monster death ---
        attackController.monsterDeadProperty().addListener((obs, oldV, dead) -> {
            if (dead) {
                monsterView.setVisible(false);
                monsterView.setManaged(false);
            }
        });

        // --- React to hero death ---
        attackController.heroDeadProperty().addListener((obs, oldV, dead) -> {
            if (dead) {
                stage.setTitle("GAME OVER");
                attackView.setDisable(true);
                moveView.setDisable(true);
            }
        });

        // --- Command bar ---
        HBox commands = new HBox(10, attackView, quitView);

        // --- Layout ---
        HBox panels = new HBox(30, heroView, monsterView);
        VBox root = new VBox(15, panels, commands, moveView);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 1000, 520);
        stage.setScene(scene);
        stage.setTitle("Attack + Move + Quit MVC Test");
        stage.show();

        root.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}