package oldgame.presentation;

public class CommandParser {
	
	//transforme un ligne de commande en parsedcommand
	public ParsedCommand parse(String input) {
		
		
        if (input == null || input.trim().isEmpty()) {
        		String[] emptyargs = {};
            return new ParsedCommand("", emptyargs);
        }
        
     // Supprime les espaces et divise le texte 1er mot la commande le les autre mots sont les arguments
        String[] parts = input.trim().split("\\s+");
        
        //le premier mot qui est command 
        String command = parts[0].toLowerCase();
        
        //les mots arguments
        String[] args = {};
        
        if(parts.length > 1 ) {
        	
        		//si on a plusieurs arguments on cree un tableau String pour les stocker de taille le nombre d arguments -1 qui est le premier command 
        		args = new String[parts.length -1 ];	
        		
        		// on parcours les argumetns dans parts et on les copies dans args
        		for(int i = 0 ; i < args.length ; i++) {
        			args[i] = parts[i + 1];
        		}
        }
		//retourne  l'object parsedcommand
		return new ParsedCommand(command , args);
	}
}