package oldgame.application.commands;

import oldgame.application.GameEngine;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.character.npcs.Creatures;
import oldgame.domain.location.Location;

public class TalkCommand implements Command {

    @Override
    public String getName() {
        return "talk";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        if (args.length == 0) {
            System.out.println("Talk to whom?");
            return;
        }

        String targetName = args[0].toLowerCase();
        Heroes hero = engine.getPlayer();
        Location current = hero.getstartingRoom();

        // recherche de npc
        Creatures targetNPC = current.getNPCs().stream()
                .filter(npc -> npc.getName().equalsIgnoreCase(targetName))
                .findFirst()
                .orElse(null);

        if (targetNPC == null) {
            System.out.println("There is no one named " + targetName + " here.");
            return;
        }

        // Interact
        targetNPC.interact(hero);
    }
}
