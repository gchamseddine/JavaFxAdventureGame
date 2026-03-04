package heroes.Apptest;

import domain.location.Location;
import domain.character.combatants.heroes.Assassins;
import heroes.controller.HeroController;
import heroes.model.HeroesModel;
import heroes.model.AssassinsModel;
import heroes.view.HeroView;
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

        Assassins assassinDomain = new Assassins("Ezio", "Test assassin", start);

        HeroesModel hero = new AssassinsModel(assassinDomain);

        HeroView heroView = new HeroView();
        HeroController heroController = new HeroController(hero, heroView);

        Button dmg = new Button("Take 15 dmg");
        dmg.setOnAction(e -> hero.takeDamage(15));

        Button heal = new Button("Heal 10");
        heal.setOnAction(e -> hero.heal(10));

        Button xp = new Button("Gain 40 XP");
        xp.setOnAction(e -> hero.gainXP(40));

        Button regen = new Button("Regen Resource");
        regen.setOnAction(e -> hero.regenerateResource());

        HBox controls = new HBox(10, dmg, heal, xp, regen);

        VBox root = new VBox(15, heroView, controls);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 500, 450));
        stage.setTitle("Hero MVC Test");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}