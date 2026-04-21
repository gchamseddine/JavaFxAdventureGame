package adventuretextui.gameenginemvc.gameenginecontroller;

import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;
import adventuretextui.combatantsmvc.heroesmvc.mages.MagesController;
import adventuretextui.combatantsmvc.heroesmvc.mages.MagesModel;
import adventuretextui.combatantsmvc.monstersmvc.dragons.DragonController;
import adventuretextui.combatantsmvc.monstersmvc.dragons.DragonModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;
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
import adventuretextui.commands.quit.QuitCommandController;
import adventuretextui.commands.quit.QuitCommandModel;
import adventuretextui.commands.quit.QuitCommandView;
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
import domain.character.combatants.heroes.Mages;
import domain.character.combatants.monsters.Dragon;
import domain.location.Direction;
import domain.location.Location;
import domain.location.exits.SimpleExit;

import java.util.Scanner;

public class TextGameEngineController extends mvc.Controller {

    private final TextGameEngineModel model;
    private final TextGameEngineView view;

    public TextGameEngineController(TextGameEngineModel model, TextGameEngineView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public TextGameEngineModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public TextGameEngineView getView() {
        // Get the view.
        return view;
    }

    public void start() {
        // Create a tiny world and start the loop.
        Location roomA = new Location("Start", "A simple test room.");
        Location roomB = new Location("Hall", "Another room to test moves.");
        roomA.addExits("north", new SimpleExit(Direction.NORTH, roomB));
        roomB.addExits("south", new SimpleExit(Direction.SOUTH, roomA));

        Mages heroDomain = new Mages("Merlin", "A test mage.", roomA);
        Dragon monsterDomain = new Dragon("Smaug", "A test dragon.", roomB);

        MagesModel heroModel = new MagesModel(heroDomain);
        HeroesView heroView = new HeroesView();
        MagesController hero = new MagesController(heroModel, heroView);

        DragonModel monsterModel = new DragonModel(monsterDomain);
        MonstersView monsterView = new MonstersView();
        DragonController monster = new DragonController(monsterModel, monsterView);

        CommandParser parser = new CommandParser();

        CommandManagerController cmdManager = new CommandManagerController(
                new CommandManagerModel(),
                new CommandManagerView()
        );

        registerCommands(cmdManager, hero, monster);

        model.setRunning(true);
        view.showBanner();

        Scanner sc = new Scanner(System.in);
        cmdManager.getView().showBanner();
        while (model.isRunning()) {
            cmdManager.getView().showPrompt();
            String line = sc.nextLine();
            var parsed = parser.parse(line);
            boolean quit = cmdManager.handle(parsed);
            if (quit) model.setRunning(false);
        }
    }

    private void registerCommands(CommandManagerController cmdManager, MagesController hero, DragonController monster) {
        // Register all commands.
        cmdManager.register(new Command() {
            public String getName() { return "status"; }
            public boolean execute(String[] args) {
                new StatusCommandController(new StatusCommandModel(), new StatusCommandView()).execute(hero, monster);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "attack"; }
            public boolean execute(String[] args) {
                String target = args.length >= 1 ? args[0] : "";
                new AttackCommandController(new AttackCommandModel(target), new AttackCommandView()).execute(hero, monster);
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
            public String getName() { return "special"; }
            public boolean execute(String[] args) {
                hero.specialAction();
                hero.render();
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
                String dir = args.length >= 1 ? args[0] : "";
                new GoCommandController(new GoCommandModel(dir), new GoCommandView()).execute(hero);
                return false;
            }
        });

        cmdManager.register(new Command() {
            public String getName() { return "move"; }
            public boolean execute(String[] args) {
                String dir = args.length >= 1 ? args[0] : "";
                new GoCommandController(new GoCommandModel(dir), new GoCommandView()).execute(hero);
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

