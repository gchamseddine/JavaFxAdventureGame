package adventureui.Apptest;

import domain.location.Location;
import domain.character.combatants.heroes.Assassins;
import domain.character.combatants.monsters.Trolls;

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

        // ----- HERO TEST BUTTONS -----
        Button dmgHero = new Button("Hero takes 15 dmg");
        dmgHero.setOnAction(e -> hero.takeDamage(15));

        Button healHero = new Button("Hero heal 10");
        healHero.setOnAction(e -> hero.heal(10));

        Button xpHero = new Button("Hero gain 40 XP");
        xpHero.setOnAction(e -> hero.gainXP(40));

        Button regenHero = new Button("Hero regen resource");
        regenHero.setOnAction(e -> hero.regenerateResource());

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

        VBox root = new VBox(15, panels, heroControls, fightControls);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 1000, 520));
        stage.setTitle("Hero vs Monster MVC Test");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}