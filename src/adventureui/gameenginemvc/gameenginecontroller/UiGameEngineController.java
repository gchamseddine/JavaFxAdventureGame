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
import adventureui.gameplay.commandgui.restartcommandmvc.restartcontroller.RestartCommandController;
import adventureui.gameplay.commandgui.restartcommandmvc.restartmodel.RestartCommandModel;
import adventureui.gameplay.commandgui.restartcommandmvc.restartview.RestartCommandView;
import adventureui.items.bagMVC.bagModel.BagModel;
import audio.BackgroundMusic;
import launcherfx.ModeSelectorController;
import launcherfx.ModeSelectorModel;
import launcherfx.ModeSelectorView;
import oldgame.domain.util.GameLog;
import persistence.halloffame.HallOfFamePersistence;
import languagesettings.GeneralLanguageSettings;
import gamemapMVC.model.DungeonMapModel;
import gamemapMVC.model.GameMapModel;
import gamemapMVC.model.JungleMapModel;
import javafx.event.ActionEvent;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.TextArea;
import javafx.beans.binding.Bindings;
import javafx.geometry.Pos;
import locationMVC.model.LocationModel;
import locationMVC.controller.LocationController;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.combatants.monsters.Dragon;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.location.exits.UiSecretCodeExit;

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

    public boolean start(Stage stage) {
        return start(stage, 0, 0, true);
    }

    public boolean start(Stage stage, double width, double height, boolean maximized) {
        if (stage == null) {
            throw new IllegalArgumentException("stage required");
        }

        GameMapModel chosenMap = promptMap();
        if (chosenMap == null) {
            return false;
        }
        HeroKind kind = promptHeroKind();
        if (kind == null) {
            return false;
        }
        model.resetWorld(kind, chosenMap);

        HeroesModel hero = model.getHeroModel();
        LocationModel locationModel = model.getLocationModel();

        wireScene(stage, hero, locationModel);

        stage.setTitle("Colossal Cave Adventure (UI)");
        // Important: si on vient du launcher, la Scene existante est petite (ex: 420x260).
        // On recree une Scene "propre" avec la bonne taille pour voir la carte + commandes.
        double sceneW = width > 0 ? width : 980;
        double sceneH = height > 0 ? height : 700;
        stage.setScene(new Scene(view, sceneW, sceneH));

        // Fenetre redimensionnable + demarrage en "grand".
        stage.setResizable(true);
        stage.setMinWidth(800);
        stage.setMinHeight(600);

        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        if (maximized) {
            // Maximize ne marche pas toujours pareil selon OS/WM, donc on fixe aussi la taille sur l'ecran.
            stage.setX(bounds.getMinX());
            stage.setY(bounds.getMinY());
            stage.setWidth(bounds.getWidth());
            stage.setHeight(bounds.getHeight());
            stage.setMaximized(true);
        } else {
            stage.setMaximized(false);
            stage.setWidth(sceneW);
            stage.setHeight(sceneH);
            stage.setX(bounds.getMinX() + (bounds.getWidth() - sceneW) / 2.0);
            stage.setY(bounds.getMinY() + (bounds.getHeight() - sceneH) / 2.0);
        }
        stage.show();

        GameLog.setSink(msg -> javafx.application.Platform.runLater(() -> view.appendLog(msg)));
        return true;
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

        var refreshOnly = (javafx.event.EventHandler<ActionEvent>) e -> locationController.refresh();

        // Panneaux (heros toujours visible, monstre seulement si proche)
        HeroView heroView = new HeroView();
        new HeroController(hero, heroView);

        VBox monsterSlot = new VBox(10);
        monsterSlot.setStyle("-fx-padding: 10;");
        monsterSlot.setMaxWidth(260);

        // Codes de la map (affiche a gauche, sous les stats)
        TextArea codesArea = new TextArea(buildCodesText(model.getMap()));
        codesArea.setEditable(false);
        codesArea.setWrapText(true);
        codesArea.setPrefRowCount(6);
        codesArea.setStyle("-fx-font-size: 12;");
        VBox codesBox = new VBox(6, new Label("CODES"), codesArea);
        codesBox.setStyle("-fx-padding: 8; -fx-border-color: #2a2a2a; -fx-border-width: 1;");

        // Commandes de jeu
        MoveCommandView moveView = new MoveCommandView();
        MoveCommandController moveController = new MoveCommandController(hero, locationModel, moveView);

        WiredAttack attack = GameplayWiring.wireAttack(hero, monster);
        AttackCommandView attackView = attack.attackView;
        AttackCommandController attackController = attack.attackController;

        TakeCommandView takeView = GameplayWiring.wireTake(hero, locationModel, refreshOnly);
        BagModel bagModel = new BagModel(hero.getBag());
        BagCommandView bagView = GameplayWiring.wireBag(stage, bagModel, hero);

        // Save / Load (pas indispensable pour jouer, mais pratique pour tester)
        SaveCommandView saveView = new SaveCommandView();
        new SaveCommandController(new SaveCommandModel(), saveView, hero, model.getMap(), locationModel, stage);

        LoadCommandView loadView = new LoadCommandView();
        new LoadCommandController(new LoadCommandModel(), loadView, hero, model.getMap(), stage, () -> {
            // Après un load, on doit recâbler la scène sur la location chargée
            // (grille + monstre + take, etc.)
            model.changeLocation(hero.getCurrentLocation());
            wireScene(stage, hero, model.getLocationModel());
        });

        RestartCommandView restartView = new RestartCommandView();
        new RestartCommandController(new RestartCommandModel(), restartView, hero, model.getMap(), () -> {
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
            restartView,
            quitView
        );
        commands.setStyle("-fx-padding: 10;");
        commands.setMaxWidth(220);

        // Changement de salle : on reconstruit tout ce qui depend du LocationModel.
        moveView.getChangeLocationButton().setOnAction(e -> {
            // IMPORTANT: on prend l'exit depuis le model courant du move controller
            // (evite les desync si la reference de LocationModel change).
            Exit nearbyExit = moveController.getLocationModel().getNearbyExit();
            if (nearbyExit instanceof UiSecretCodeExit && ((UiSecretCodeExit) nearbyExit).needsCode()) {
                UiSecretCodeExit uiExit = (UiSecretCodeExit) nearbyExit;
                TextInputDialog d = new TextInputDialog();
                d.setTitle("Secret code");
                d.setHeaderText("This door needs a secret code");
                d.setContentText("Code:");

                String input = d.showAndWait().orElse(null);
                if (input == null) return;

                int code;
                try {
                    code = Integer.parseInt(input.trim());
                } catch (NumberFormatException ex) {
                    Alert a = new Alert(Alert.AlertType.ERROR);
                    a.setHeaderText(null);
                    a.setContentText("Code must be a number.");
                    a.showAndWait();
                    return;
                }

                boolean ok = uiExit.unlockWithCode(code);
                if (!ok) return;
            }

            boolean changed = moveController.tryChangeLocation();
            if (!changed) return;

            // Recable l'UI sur la nouvelle location.
            wireScene(stage, hero, moveController.getLocationModel());
            view.requestFocus();
        });

        // Mise a jour du monstre affiche (proximite) + cible d'attaque
        final Runnable updateEncounter = () -> {
            Monsters nearby = locationModel.getNearbyMonster();
            MonstersModel mm = UiGameEngineModel.createMonsterModelFor(nearby);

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

        // Quand un monstre meurt, on le retire de la carte + du domaine.
        if (attackController != null) {
            attackController.monsterDeadProperty().addListener((obs, oldV, newV) -> {
                if (!Boolean.TRUE.equals(newV)) return;

                Monsters m = locationModel.getNearbyMonster();
                if (m != null && !m.isAlive()) {
                    // Victoire si c'est le boss final (Dragon)
                    if (m instanceof Dragon) {
                        int score = HallOfFamePersistence.calculateScore(hero.getHero());
                        HallOfFamePersistence.record(hero.getHero());

                        Alert a = new Alert(Alert.AlertType.INFORMATION);
                        a.setHeaderText(null);
                        a.setContentText("VICTORY! Game completed.\n\nYour score: " + score);
                        a.showAndWait();

                        stage.close();
                        return;
                    }
                    locationModel.removeMonsterFromGrid(m);
                }

                locationController.refresh();
                updateEncounter.run();
            });

            attackController.heroDeadProperty().addListener((obs, oldV, newV) -> {
                if (!Boolean.TRUE.equals(newV)) return;

                moveView.setDisable(true);
                attackView.setDisable(true);
                bagView.setDisable(true);
                takeView.setDisable(true);
                saveView.setDisable(true);
                loadView.setDisable(true);
                quitView.setDisable(true);

                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setHeaderText(null);
                a.setContentText("GAME OVER");
                a.showAndWait();
                BackgroundMusic.stop();
                new ModeSelectorController(new ModeSelectorModel(), new ModeSelectorView()).start(stage);
            });
        }

        // initial
        updateEncounter.run();

        // Apres chaque deplacement : on refresh la carte + on met a jour la rencontre.
        var afterMove = (javafx.event.EventHandler<ActionEvent>) e ->
    javafx.application.Platform.runLater(() -> {
        locationController.refresh();
        updateEncounter.run();
    });
        hookMoveRefresh(moveView, afterMove);

        VBox leftPanel = new VBox(15, heroView, monsterSlot, codesBox);
        leftPanel.setStyle("-fx-padding: 10;");
        leftPanel.setMaxWidth(300);

        view.setGameLeft(leftPanel);
        StackPane center = new StackPane(locationController.getLocationView());
        center.setStyle("-fx-padding: 10;");
        center.setAlignment(Pos.CENTER);

        // Fait grossir/reduire la carte pour occuper la zone centrale
        // en recalculant la taille des cases (plus fiable qu'un scale transform).
        if (locationController.getLocationView() instanceof locationMVC.view.LocationView) {
            locationMVC.view.LocationView lv = (locationMVC.view.LocationView) locationController.getLocationView();
            StackPane.setAlignment(lv, Pos.CENTER);

            Runnable resizeGrid = () -> {
                double w = Math.max(1.0, center.getWidth());
                double h = Math.max(1.0, center.getHeight());
                double target = Math.min(w, h);

                // Retire padding + gaps pour garder une taille proportionnee.
                // Puis on limite la taille max pour eviter une map "gigante" sur grand ecran.
                double pad = 80; // marge globale (StackPane + padding interne de la map)
                double gaps = (9 - 1) * Math.max(0.0, lv.getHgap());
                double size = (target - pad - gaps) / 9.0;
                size = Math.max(60, Math.min(140, size));

                if (lv.setCellSize(size)) {
                    locationController.refresh();
                }
            };

            center.widthProperty().addListener((o, a, b) -> resizeGrid.run());
            center.heightProperty().addListener((o, a, b) -> resizeGrid.run());
            resizeGrid.run();
        }
        view.setGameCenter(center);
        view.setGameRight(commands);
    }

    private String buildCodesText(GameMapModel map) {
        if (map == null) return "";
        String name = map.getNameOfMap() == null ? "" : map.getNameOfMap().trim().toUpperCase();

        if ("JUNGLE".equals(name)) {
            return "JUNGLE\n"
                + "- Losttemple -> rootcavern : 1234\n"
                + "- village -> DragonLairZone : 2313\n"
                + "- tower -> Mirage : 234\n";
        }
        if ("DUNGEON".equals(name)) {
            return "DUNGEON\n"
                + "- DarkEntrance -> SecretTunnel : 9999\n"
                + "- AncientCrypt -> DarkLaboratory : 666\n"
                + "- DarkLaboratory -> ThroneRoom : 1313\n"
                + "- OldPrison -> ThroneRoom : 4242\n";
        }
        return name;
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
        dialog.setTitle(GeneralLanguageSettings.text("ui.hero_choice.title"));
        dialog.setHeaderText(GeneralLanguageSettings.text("ui.hero_choice.header"));
        dialog.setContentText(GeneralLanguageSettings.text("ui.hero_choice.content"));
        return dialog.showAndWait().orElse(null);
    }

    private GameMapModel promptMap() {
        // Note: ChoiceDialog n'a pas setConverter dans certaines versions JavaFX.
        // On passe donc par une liste de noms, puis on reconstruit le bon modele.
        List<String> names = List.of("JUNGLE", "DUNGEON");
        ChoiceDialog<String> dialog = new ChoiceDialog<>(names.get(0), names);
        dialog.setTitle(GeneralLanguageSettings.text("ui.map_choice.title"));
        dialog.setHeaderText(GeneralLanguageSettings.text("ui.map_choice.header"));
        dialog.setContentText(GeneralLanguageSettings.text("ui.map_choice.content"));

        String picked = dialog.showAndWait().orElse(null);
        if (picked == null) return null;
        if ("DUNGEON".equalsIgnoreCase(picked)) {
            return new DungeonMapModel();
        }
        return new JungleMapModel();
    }
}

