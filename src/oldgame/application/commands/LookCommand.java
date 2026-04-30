package oldgame.application.commands;

import oldgame.application.GameEngine;
import oldgame.domain.location.Location;
import oldgame.domain.items.Item;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.npcs.Creatures;

public class LookCommand implements Command {

    @Override
    public String getName() {
        return "look";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        Location current = engine.getPlayer().getstartingRoom();

        // Description du lieu
        System.out.println("you are in: " + current.getName());
        System.out.println(current.getDesc());

        // Sorties disponibles
        	if (current.getExits().isEmpty()) {
        	    System.out.println("No visible exits.");
        	} else {
        	    System.out.print("Exits: ");
        	    for (String dir : current.getExits().keySet()) {
        	        System.out.print(dir + " ");
        	    }
        	    System.out.println();
        	}

        // Objets dans la pièce
        if (current.getObjects().isEmpty()) {
            System.out.println("No items here.");
        } else {
            System.out.println("Items:");
            for (Item item : current.getObjects()) {
                System.out.println(" - " + item.getName() + ": " + item.getDescription());
            }
        }

        //  Monstres dans la pièce
        if (current.getMonsters().isEmpty()) {
            System.out.println("No Monsters around.");
        } else {
            System.out.println("Monsters:");
            for (Monsters m : current.getMonsters()) {
                System.out.println(" - " + m.getName());
            }
        }
        
        //les creatures dans chaque location pièce
        if (current.getNPCs().isEmpty()) {
            System.out.println("No creatures around.");
        } else {
            System.out.println("You see the following creatures:");
            for (Creatures c : current.getNPCs()) {
                String friendlyTag = c.isFriendly() ? "(friendly)" : "(hostile)";
                System.out.println(" - " + c.getName() + " " + friendlyTag + ": " + c.getDescription());
            }
        }
    }
}