package adventureui.gameenginemvc.gameenginecontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroescontroller.HeroController;
import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monsterscontroller.MonsterController;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel.HeroKind;
import adventureui.gameenginemvc.gameengineview.UiGameEngineView;
import adventureui.gameplay.GameplayWiring;
import adventureui.gameplay.GameplayWiring.WiredAttack;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView.BagCommandView;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview.AttackCommandView;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandcontroller.AttackCommandController;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller.MoveCommandController;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandview.TakeCommandView;
import adventureui.gameplay.commandgui.loadcommandmvc.loadcommandController.LoadCommandController;
import adventureui.gameplay.commandgui.loadcommandmvc.loadcommandModel.LoadCommandModel;
import adventureui.gameplay.commandgui.loadcommandmvc.loadcommandView.LoadCommandView;
import adventureui.gameplay.commandgui.savecommandmvc.savecommandController.SaveCommandController;
import adventureui.gameplay.commandgui.savecommandmvc.savecommandModel.SaveCommandModel;
import adventureui.gameplay.commandgui.savecommandmvc.savecommandView.SaveCommandView;
import adventureui.items.bagMVC.bagModel.BagModel;
import gamemapMVC.model.DungeonMapModel;
import gamemapMVC.model.GameMapModel;
import gamemapMVC.model.JungleMapModel;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import locationMVC.model.LocationModel;
import locationMVC.controller.LocationController;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import oldgame.domain.character.combatants.monsters.Monsters;

import java.util.List;

public class UiGameEngineController extends mvc.Controller {

    private final UiGameEngineModel model;
    private final UiGameEngineView view;

    public UiGameEngineController(UiGameEngineModel model, UiGameEngineView view) {
        // Liaison MVC classique : on garde les references typees pour le reste.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public UiGameEngineModel getModel() {
        return model;
    }

    @Override
    public UiGameEngineView getView() {
        return view;
    }

    public void start(Stage stage) {
        if (stage == null) {
            throw new IllegalArgumentException("stage required");
        }

        GameMapModel chosenMap = promptMap();
        HeroKind kind = promptHeroKind();
        model.resetWorld(kind, chosenMap);

        HeroesModel hero = model.getHeroModel();
        LocationModel locationModel = model.getLocationModel();

        wireScene(stage, hero, locationModel);

        stage.setTitle("Colossal Cave Adventure (UI)");
        // Important: si on vient du launcher, la Scene existante est petite (ex: 420x260).
        // On recree une Scene "propre" avec la bonne taille pour voir la carte + commandes.
        stage.setScene(new Scene(view, 980, 700));
        stage.setMaximized(true);
        stage.show();
    }

    private void wireScene(Stage stage, HeroesModel hero, LocationModel locationModel) {
        MonstersModel monster = null;

        // Carte (grille) de la location courante
        locationMVC.view.LocationView mapView = new locationMVC.view.LocationView();
        mapView.setPlayerObject(hero.getHero());
        LocationController locationController = new LocationController(locationModel, mapView);
        GameMapModel map = model.getMap();
        if (map != null) {
            locationController.applyTheme(map.getBackgroundColor(), map.getBorderColor(), map.getEmptyCellColor());
        }
        locationController.start();

        var refresh = (javafx.event.EventHandler<ActionEvent>) e -> locationController.refresh();

        // Panneaux (heros toujours visible, monstre seulement si proche)
        HeroView heroView = new HeroView();
        new HeroController(hero, heroView);

        VBox monsterSlot = new VBox(10);
        monsterSlot.setStyle("-fx-padding: 10;");
        monsterSlot.setMaxWidth(260);

        // Commandes de jeu
        MoveCommandView moveView = new MoveCommandView();
        MoveCommandController moveController = new MoveCommandController(hero, locationModel, moveView);
        hookMoveRefresh(moveView, e -> {
            refresh.handle(e);
        });

        WiredAttack attack = GameplayWiring.wireAttack(hero, monster);
        AttackCommandView attackView = attack.attackView;
        AttackCommandController attackController = attack.attackController;

        TakeCommandView takeView = GameplayWiring.wireTake(hero, locationModel, refresh);
        BagModel bagModel = new BagModel(hero.getBag());
        BagCommandView bagView = GameplayWiring.wireBag(stage, bagModel, hero);

        // Save / Load (pas indispensable pour jouer, mais pratique pour tester)
        SaveCommandView saveView = new SaveCommandView();
        new SaveCommandController(new SaveCommandModel(), saveView, hero, model.getMap(), stage);

        LoadCommandView loadView = new LoadCommandView();
        new LoadCommandController(new LoadCommandModel(), loadView, hero, model.getMap(), stage, () -> {
            // Après un load, on doit recâbler la scène sur la location chargée
            // (grille + monstre + take, etc.)
            model.changeLocation(hero.getCurrentLocation());
            wireScene(stage, hero, model.getLocationModel());
        });

        QuitCommandView quitView = GameplayWiring.wireQuit(stage).quitView;

        VBox commands = new VBox(
            10,
            new Label("COMMANDES"),
            moveView,
            attackView,
            bagView,
            takeView,
            saveView,
            loadView,
            quitView
        );
        commands.setStyle("-fx-padding: 10;");
        commands.setMaxWidth(220);

        // Changement de salle : on reconstruit tout ce qui depend du LocationModel.
        moveView.getChangeLocationButton().addEventHandler(ActionEvent.ACTION, e -> {
            moveController.reset();

            LocationModel newLocModel = moveController.getLocationModel();
            model.changeLocation(hero.getCurrentLocation());

            // On recable tout sur la nouvelle location (grille, take, etc.)
            wireScene(stage, hero, newLocModel);

            // Petit confort : on remet le focus sur la fenetre
            view.requestFocus();
        });

        // Mise a jour du monstre affiche (proximite) + cible d'attaque
        final Runnable updateEncounter = () -> {
            Monsters nearby = locationModel.getNearbyMonster();
            MonstersModel mm = nearby == null ? null : UiGameEngineModel.createMonsterModelFor(nearby);

            if (mm == null) {
                monsterSlot.getChildren().clear();
            } else {
                MonsterView mv = new MonsterView();
                new MonsterController(mm, mv);
                monsterSlot.getChildren().setAll(mv);
            }

            if (attackController != null) {
                attackController.setTarget(mm);
            }
        };

        // initial
        updateEncounter.run();

        // a chaque deplacement dans la grille, on refresh la carte + rencontre
        moveView.getNorthButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());
        moveView.getSouthButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());
        moveView.getWestButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());
        moveView.getEastButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());
        moveView.getNorthWestButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());
        moveView.getNorthEastButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());
        moveView.getSouthWestButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());
        moveView.getSouthEastButton().addEventHandler(ActionEvent.ACTION, e -> updateEncounter.run());

        VBox leftPanel = new VBox(15, heroView, monsterSlot);
        leftPanel.setStyle("-fx-padding: 10;");
        leftPanel.setMaxWidth(300);

        view.setLeft(leftPanel);
        view.setCenter(locationController.getLocationView());
        view.setRight(commands);
    }

    private void hookMoveRefresh(MoveCommandView moveView, javafx.event.EventHandler<ActionEvent> refresh) {
        if (moveView == null || refresh == null) return;

        moveView.getNorthButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getSouthButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getWestButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getEastButton().addEventHandler(ActionEvent.ACTION, refresh);

        moveView.getNorthWestButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getNorthEastButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getSouthWestButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getSouthEastButton().addEventHandler(ActionEvent.ACTION, refresh);
    }

    private HeroKind promptHeroKind() {
        ChoiceDialog<HeroKind> dialog = new ChoiceDialog<>(HeroKind.WARRIOR, List.of(HeroKind.WARRIOR, HeroKind.MAGE, HeroKind.ASSASSIN));
        dialog.setTitle("Choix du héros");
        dialog.setHeaderText("Choisissez votre héros");
        dialog.setContentText("Classe :");
        return dialog.showAndWait().orElse(HeroKind.WARRIOR);
    }

    private GameMapModel promptMap() {
        // Note: ChoiceDialog n'a pas setConverter dans certaines versions JavaFX.
        // On passe donc par une liste de noms, puis on reconstruit le bon modele.
        List<String> names = List.of("JUNGLE", "DUNGEON");
        ChoiceDialog<String> dialog = new ChoiceDialog<>(names.get(0), names);
        dialog.setTitle("Choix de la map");
        dialog.setHeaderText("Choisissez une map");
        dialog.setContentText("Map :");

        String picked = dialog.showAndWait().orElse(names.get(0));
        if ("DUNGEON".equalsIgnoreCase(picked)) {
            return new DungeonMapModel();
        }
        return new JungleMapModel();
    }

    public void wire(Stage stage, HeroesModel hero, MonstersModel monster, LocationModel locationModel) {
        HeroMonsterPanels panels = GameplayWiring.wireHeroAndMonster(hero, monster);

        MoveCommandView moveView = new MoveCommandView();
        new MoveCommandController(hero, locationModel, moveView);

        WiredAttack attack = GameplayWiring.wireAttack(hero, monster);
        AttackCommandView attackView = attack.attackView;

        QuitCommandView quitView = GameplayWiring.wireQuit(stage).quitView;

        HBox top = new HBox(20, panels.heroView, panels.monsterView);
        VBox bottom = new VBox(10, moveView, attackView, quitView);

        view.setCenter(top);
        view.setBottom(bottom);
    }
}

