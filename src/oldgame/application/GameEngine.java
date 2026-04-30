package oldgame.application;

import oldgame.application.commands.*;
import java.util.List; 
import java.util.ArrayList;

import oldgame.domain.location.GameMap;
import oldgame.domain.location.Location;
import oldgame.persistence.SaveManager;
import oldgame.presentation.CommandParser;
import oldgame.presentation.ParsedCommand;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.character.npcs.Creatures;
import oldgame.domain.character.combatants.heroes.*;
import java.util.Scanner;
public class GameEngine {
	
	private boolean running = false;
    private Heroes player;
    private CommandManager commandManager;
    
    //utiliser pour la sauveguarde des location dans un jeu on doit avoir la liste de toutes les loations presente pour qu on puisse les sauveguarder 
    private List<Location> allLocations = new ArrayList<>();
    public List<Location> getAllLocations() { return allLocations; }

    public GameEngine() {
        this.commandManager = new CommandManager();
        registerDefaultCommands();
    }

    private void registerDefaultCommands() {
        commandManager.register(new GoCommand());
        commandManager.register(new HelpCommand());
        commandManager.register(new LookCommand());
        commandManager.register(new TakeCommand());
        commandManager.register(new UseCommand());
        commandManager.register(new AttackCommand());
        commandManager.register(new QuitCommand());
        commandManager.register(new LoadCommand());
        commandManager.register(new BagShowCommand());
        commandManager.register(new StatusHeroCommand());
        commandManager.register(new TalkCommand());
    }

    public void start() {
    	initWorld();
    	running = true;
        Scanner scanner = new Scanner(System.in);

        // on instancie un nouveau thread et on commence la sauvegarde automatic chaque 30secondes grace au thread cree
        Thread autoSaveThread = new Thread(new oldgame.persistence.AutoSaveThread(this));
        
        autoSaveThread.setDaemon(true); // Un thread daemon est un thread qui s’execute en arrière-plan. des que le programme principal se termine, le thread daemon s’arrete automatiquement.
        autoSaveThread.start(); //on demarre le thread avec start 

        System.out.println("Welcome to the Adventure Game!");
        System.out.println("Type 'help' to see available commands.\n");

        //Création du parser (qui appartient à la couche presentation)
        	CommandParser parser = new CommandParser();
        while (running) {
            System.out.print("> ");
            String input = scanner.nextLine();

            // Étape 1 : on parse la ligne saisie  transforme "attack dragon" en ParsedCommand("attack", ["dragon"])
            ParsedCommand parsed = parser.parse(input);

            	// tape 2 : on envoie la commande parsée au CommandManager pour exécution
            //this  designe la reference sur l instace de la gamengine actuelle parceque on a besoind que les copmmandes aient acces au gamengine comme engine.getplayer() 
            commandManager.handleCommand(this, parsed);
            
            if (!running) break; // dragon mort boss finale  stopped the game
        }

        scanner.close();
        System.out.println("Game stopped.");
    }


    public void stopGame() {
    		if (!running) return; 
    		running = false;
        System.out.println("Saving before exit...");
        SaveManager.save(this);
        System.exit(0);
    }

    
    public boolean isRunning() {
        return running;
    }
    
    public Heroes getPlayer() {
        return player;
    }
    public void setPlayer(Heroes hero) {
    		this.player = hero ;
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }
    
    private void initWorld() {
    	    // creation du monde de toute les locations 
    	    GameMap map = new GameMap();
    	    this.allLocations = map.getAllLocation();

    	    // choix du hero
    	    Scanner sc = new Scanner(System.in);
    	    System.out.println("Choose your hero type:");
    	    System.out.println("type 1 for  Warrior");
    	    System.out.println("type 2 for  Mage");
    	    System.out.println("type 3 for  Assassins ");
    	    System.out.print("> ");
    	    int choice = sc.nextInt();
    	    sc.nextLine(); //interpreter la ligne ecrite

    	    Heroes chosenhero;

    	    switch (choice) {
	    	    case 1 -> chosenhero = new Warriors("Hercule", "Strong and fearless", map.getStartingLocation());
	    	    case 2 -> chosenhero = new Mages("Merlin", "Wise and powerful", map.getStartingLocation());
	    	    case 3 -> chosenhero = new Assassins("Legolas", "Swift and precise", map.getStartingLocation());
	    	    default -> {
	    	        System.out.println("Invalid choice. Default hero: Warrior.");
	    	        chosenhero = new Warriors("Hercule", "Strong and fearless", map.getStartingLocation());
	    	    }
    	    }

    	    // associer le hero au hero du gameengine qui est le moteur du jeu
    	    setPlayer(chosenhero);

    	    // Message de confirmation
    	    System.out.println("\n World initialized successfully!");
    	    System.out.println("Starting in: " + player.getstartingRoom().getName());
    	    System.out.println("Good luck, " + player.getName() + "!\n");
    	}

}
