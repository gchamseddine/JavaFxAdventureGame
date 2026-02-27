package app;

import domain.location.Location;
import heroes.model.HeroesModel;
import heroes.model.AssassinModel;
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

        // 1) Create a starting room (adapt constructor if needed)
        Location start = new Location("StartRoom", "First room");

        // 2) Create a concrete hero model
        HeroesModel hero = new AssassinModel("Ezio", "Test assassin", start);

        // 3) Create the view and bind
        HeroView heroView = new HeroView();
        heroView.bind(hero);

        // 4) Buttons to simulate gameplay changes
        Button dmg = new Button("Take 15 dmg");
        dmg.setOnAction(e -> {
            hero.takeDamage(15);   // must exist in CombatantModel (recommended)
        });

        Button heal = new Button("Heal 10");
        heal.setOnAction(e -> hero.heal(10)); // must exist in HeroesModel (or add it)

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