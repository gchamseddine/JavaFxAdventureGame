package adventuretextui.gameenginemvc.gameenginecontroller;

import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;
import adventuretextui.combatantsmvc.heroesmvc.assassins.AssassinsController;
import adventuretextui.combatantsmvc.heroesmvc.assassins.AssassinsModel;
import adventuretextui.combatantsmvc.heroesmvc.mages.MagesController;
import adventuretextui.combatantsmvc.heroesmvc.mages.MagesModel;
import adventuretextui.combatantsmvc.heroesmvc.warriors.WarriorsController;
import adventuretextui.combatantsmvc.heroesmvc.warriors.WarriorsModel;
import adventuretextui.commandmanagermvc.commandmanagercontroller.CommandManagerController;
import adventuretextui.commandmanagermvc.commandmanagermodel.Command;
import adventuretextui.commandmanagermvc.commandmanagermodel.CommandManagerModel;
import adventuretextui.commandmanagermvc.commandmanagerview.CommandManagerView;
import adventuretextui.commands.attack.AttackCommandController;
import adventuretextui.commands.attack.AttackCommandModel;
import adventuretextui.commands.attack.AttackCommandView;
import adventuretextui.commands.bag.BagCommandController;
import adventuretextui.commands.bag.BagCommandModel;
import adventuretextui.commands.bag.BagCommandView;
import adventuretextui.commands.go.GoCommandController;
import adventuretextui.commands.go.GoCommandModel;
import adventuretextui.commands.go.GoCommandView;
import adventuretextui.commands.help.HelpCommandController;
import adventuretextui.commands.help.HelpCommandModel;
import adventuretextui.commands.help.HelpCommandView;
import adventuretextui.commands.look.LookCommandController;
import adventuretextui.commands.look.LookCommandModel;
import adventuretextui.commands.look.LookCommandView;
import adventuretextui.commands.language.LanguageCommandController;
import adventuretextui.commands.language.LanguageCommandModel;
import adventuretextui.commands.language.LanguageCommandView;
import adventuretextui.commands.music.MusicCommandController;
import adventuretextui.commands.music.MusicCommandModel;
import adventuretextui.commands.music.MusicCommandView;
import adventuretextui.commands.load.LoadCommandController;
import adventuretextui.commands.load.LoadCommandModel;
import adventuretextui.commands.load.LoadCommandView;
import adventuretextui.commands.quit.QuitCommandController;
import adventuretextui.commands.quit.QuitCommandModel;
import adventuretextui.commands.quit.QuitCommandView;
import adventuretextui.commands.restart.RestartCommandController;
import adventuretextui.commands.restart.RestartCommandModel;
import adventuretextui.commands.restart.RestartCommandView;
import adventuretextui.commands.status.StatusCommandController;
import adventuretextui.commands.status.StatusCommandModel;
import adventuretextui.commands.status.StatusCommandView;
import adventuretextui.commands.take.TakeCommandController;
import adventuretextui.commands.take.TakeCommandModel;
import adventuretextui.commands.take.TakeCommandView;
import adventuretextui.commands.talk.TalkCommandController;
import adventuretextui.commands.talk.TalkCommandModel;
import adventuretextui.commands.talk.TalkCommandView;
import adventuretextui.commands.use.UseCommandController;
import adventuretextui.commands.use.UseCommandModel;
import adventuretextui.commands.use.UseCommandView;
import adventuretextui.gameenginemvc.gameenginemodel.TextGameEngineModel;
import adventuretextui.gameenginemvc.gameengineview.TextGameEngineView;
import adventuretextui.parser.CommandParser;
import adventuretextui.world.World;
import adventuretextui.world.WorldFactory;
import oldgame.domain.character.combatants.heroes.Assassins;
import oldgame.domain.character.combatants.heroes.Mages;
import oldgame.domain.character.combatants.heroes.Warriors;
import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import persistence.uiobjects.UiObjectPersistence;

import java.io.File;
import java.util.Scanner;

public class TextGameEngineController extends mvc.Controller {

    private final TextGameEngineModel model;
    private final TextGameEngineView view;

    public TextGameEngineController(TextGameEngineModel model, TextGameEngineView view) {
        // Liaison MVC : on garde aussi les versions typees en attributs.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public TextGameEngineModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public TextGameEngineView getView() {
        // Acces type a la vue.
        return view;
    }

    public void start() {
        // Boucle principale : "quit" ferme l'appli, "restart" redemarre une session.
        Scanner sc = new Scanner(System.in);
        boolean sessionActive = true;
        boolean firstSession = true;

        while (sessionActive) {
            World world = WorldFactory.createDefaultWorld();
            CommandParser parser = new CommandParser();
            CommandManagerController cmdManager = new CommandManagerController(
                    new CommandManagerModel(),
                    new CommandManagerView()
            );

            if (firstSession) {
                view.showBanner();
                firstSession = false;
            } else {
                view.showRestartSession();
            }

            HeroesController hero = createHero(sc, world);
            registerCommands(cmdManager, hero, world);
            startAutoSaveThread(hero, world, SAVE_FILE_UIOBJECTS, 30_000);

            model.setRunning(true);
            while (model.isRunning()) {
                cmdManager.getView().showPrompt();
                String line = sc.nextLine();
                var parsed = parser.parse(line);
                boolean quit = cmdManager.handle(parsed);
                if (quit) {
                    boolean saved = UiObjectPersistence.save(
                            SAVE_FILE_UIOBJECTS,
                            hero.getModel().domainHero(),
                            world.getAllLocations()
                    );
                    view.showQuitSave(new File(SAVE_FILE_UIOBJECTS).getAbsolutePath(), saved);
                    sessionActive = false;
                    model.setRunning(false);
                } else if (model.consumeRestart()) {
                    model.setRunning(false);
                    break;
                }
            }
        }
        sc.close();
    }

    private static final String SAVE_FILE_UIOBJECTS = "savegame_uiobjects.dat";

    private void startAutoSaveThread(HeroesController hero, World world, String fileName, long sleepMs) {
        // Sauvegarde auto en fond pendant le jeu.
        Thread t = new Thread(() -> {
            while (model.isRunning()) {
                try {
                    Thread.sleep(sleepMs);
                } catch (InterruptedException e) {
                    return;
                }
                if (!model.isRunning()) return;
                UiObjectPersistence.save(fileName, hero.getModel().domainHero(), world.getAllLocations());
            }
        });
        t.setDaemon(true);
        t.start();
    }

    private HeroesController createHero(Scanner sc, World world) {
        // Construit le MVC du heros choisi.
        if (sc == null) throw new IllegalArgumentException("scanner required");
        if (world == null) throw new IllegalArgumentException("world required");

        view.showHeroChoice();
        int choice;
        try {
            choice = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            choice = 1;
        }

        HeroesView heroView = new HeroesView();

        return switch (choice) {
            case 2 -> {
                Mages heroDomain = new Mages("Merlin", "Wise and powerful", world.getStartingLocation());
                MagesModel heroModel = new MagesModel(heroDomain);
                HeroesController hero = new MagesController(heroModel, heroView);
                view.showHeroChosen(heroDomain.getName(), heroDomain.getstartingRoom().getName());
                yield hero;
            }
            case 3 -> {
                Assassins heroDomain = new Assassins("Legolas", "Swift and precise", world.getStartingLocation());
                AssassinsModel heroModel = new AssassinsModel(heroDomain);
                HeroesController hero = new AssassinsController(heroModel, heroView);
                view.showHeroChosen(heroDomain.getName(), heroDomain.getstartingRoom().getName());
                yield hero;
            }
            case 1 -> {
                Warriors heroDomain = new Warriors("Hercule", "Strong and fearless", world.getStartingLocation());
                WarriorsModel heroModel = new WarriorsModel(heroDomain);
                HeroesController hero = new WarriorsController(heroModel, heroView);
                view.showHeroChosen(heroDomain.getName(), heroDomain.getstartingRoom().getName());
                yield hero;
            }
            default -> {
                view.showInvalidHeroChoice();
                Warriors heroDomain = new Warriors("Hercule", "Strong and fearless", world.getStartingLocation());
                WarriorsModel heroModel = new WarriorsModel(heroDomain);
                HeroesController hero = new WarriorsController(heroModel, heroView);
                view.showHeroChosen(heroDomain.getName(), heroDomain.getstartingRoom().getName());
                yield hero;
            }
        };
    }

    private void registerCommands(CommandManagerController cmdManager, HeroesController hero, World world) {
        // Enregistre toutes les commandes.
        cmdManager.register(new Command() {
            public String getName() { return "status"; }
            public boolean execute(String[] args) {
                new StatusCommandController(new StatusCommandModel(), new StatusCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "attack"; }
            public boolean execute(String[] args) {
                String target = args.length >= 1 ? args[0] : "";
                new AttackCommandController(new AttackCommandModel(target), new AttackCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "look"; }
            public boolean execute(String[] args) {
                new LookCommandController(new LookCommandModel(), new LookCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "take"; }
            public boolean execute(String[] args) {
                String item = args.length >= 1 ? args[0] : "";
                new TakeCommandController(new TakeCommandModel(item), new TakeCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "use"; }
            public boolean execute(String[] args) {
                String item = args.length >= 1 ? args[0] : "";
                new UseCommandController(new UseCommandModel(item), new UseCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "go"; }
            public boolean execute(String[] args) {
                new GoCommandController(new GoCommandModel(args), new GoCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "move"; }
            public boolean execute(String[] args) {
                new GoCommandController(new GoCommandModel(args), new GoCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "bag"; }
            public boolean execute(String[] args) {
                new BagCommandController(new BagCommandModel(), new BagCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "talk"; }
            public boolean execute(String[] args) {
                String name = args.length >= 1 ? args[0] : "";
                new TalkCommandController(new TalkCommandModel(name), new TalkCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "help"; }
            public boolean execute(String[] args) {
                new HelpCommandController(new HelpCommandModel(), new HelpCommandView()).execute();
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "lang"; }
            public boolean execute(String[] args) {
                String choice = args.length >= 1 ? args[0] : "";
                new LanguageCommandController(new LanguageCommandModel(choice), new LanguageCommandView()).execute();
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "music"; }
            public boolean execute(String[] args) {
                String arg = args.length >= 1 ? args[0] : "";
                new MusicCommandController(new MusicCommandModel(arg), new MusicCommandView()).execute();
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "load"; }
            public boolean execute(String[] args) {
                String file = args.length >= 1 ? args[0] : "";
                new LoadCommandController(new LoadCommandModel(file), new LoadCommandView())
                        .execute(hero, world.getAllLocations(), SAVE_FILE_UIOBJECTS);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "restart"; }
            public boolean execute(String[] args) {
                new RestartCommandController(new RestartCommandModel(), new RestartCommandView()).execute(model);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "quit"; }
            public boolean execute(String[] args) {
                return new QuitCommandController(new QuitCommandModel(), new QuitCommandView()).execute();
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "exit"; }
            public boolean execute(String[] args) {
                return new QuitCommandController(new QuitCommandModel(), new QuitCommandView()).execute();
            }
        });
    }
}

