package oldgame.application;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import oldgame.application.commands.Command;
import oldgame.presentation.ParsedCommand;

public class CommandManager {

	   private Map<String, Command> commands = new HashMap<>();

	   //on ajoute dans la hashmap une nouvelle commande
	    public void register(Command command) {
	        commands.put(command.getName().toLowerCase(), command);
	    }
	    
	
	    public void handleCommand(GameEngine engine, ParsedCommand parsed) {
	    	  //Vérifie si la commande est vide ou nulle — on ne fait rien dans ce cas
	        if (parsed == null || parsed.isEmpty()) {
	            return;
	        }

	        // Recherche dans la HashMap "commands" la commande correspondant au mot saisi 
	        Command command = commands.get(parsed.getCommand());
	        
	        // Si la commande n’existe pas dans la liste des commandes enregistrées, on affiche un message d’erreur
	        if (command == null) {
	            System.out.println("Unknown command: " + parsed.getCommand());
	            return;
	        }
	    
	        //Si la commande existe, on l’exécute
	        command.execute(engine, parsed.getArgs());
	    }

	    
	    //affiche toute les commandes qui sont dant la hashmap
	    public void listCommands() {
	        for (String name : commands.keySet()) {
	            System.out.println(" - " + name);
	        }
	    }
}
