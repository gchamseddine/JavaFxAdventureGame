package oldgame.application.commands;
import oldgame.application.GameEngine;

public class GoCommand implements Command  {

	@Override
    public String getName() {
        return "go";
    }
	
	@Override
    public void execute(GameEngine engine, String[] args) {
        if (args.length == 0) {
            System.out.println("Go where?");
            return;
        }

        String direction = args[0];
        engine.getPlayer().moveTo(direction); //moveto qui est dans la classe heroes toutes verifications sur la location si elle est
        											//accessible ou si elle existe on doit le fairte dans la methode move to ici  c est juste des commandes 
        
    }
}
