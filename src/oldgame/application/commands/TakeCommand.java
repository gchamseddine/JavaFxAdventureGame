package oldgame.application.commands;

import oldgame.application.GameEngine;
import oldgame.domain.items.Item;
import oldgame.domain.location.Location;

public class TakeCommand implements Command {

    @Override
    public String getName() {
        return "take";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        if (args.length == 0) {
            System.out.println("Take what?");
            return;
        }

        String itemName = args[0];
        Location current = engine.getPlayer().getstartingRoom();

        // Recherche dans la pièce un objet dont le nom correspond à celui saisi par le joueur.
        // On ignore la casse (majuscule/minuscule). Si aucun n’est trouvé, on obtient null.
        Item target = current.getObjects().stream()
                .filter(i -> i.getName().equalsIgnoreCase(itemName))
                .findFirst()
                .orElse(null);

        if (target == null) {
            System.out.println("There’s no such item here.");
            return;
        }

        engine.getPlayer().pickUp(target);
        current.getObjects().remove(target);
    }
}
