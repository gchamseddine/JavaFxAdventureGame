package oldgame.application.commands;

import oldgame.application.GameEngine;
import oldgame.domain.character.combatants.monsters.Dragon;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.location.Location;

public class AttackCommand implements Command {

    @Override
    public String getName() {
        return "attack";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        if (args.length == 0) {
            System.out.println("Attack who ?");
            return;
        }

        String targetName = args[0];
        Location current = engine.getPlayer().getstartingRoom();

        // Recherche du monstre dans la pièce actuelle
        Monsters target = current.getMonsters().stream()
                .filter(m -> m.getName().equalsIgnoreCase(targetName))
                .findFirst()
                .orElse(null);

        if (target == null) {
            System.out.println("There’s no such monster here!");
            return;
        }

        Heroes hero = engine.getPlayer();

        System.out.println("Combat begins between " + hero.getName() + " and " + target.getName() + "!");

        //Combat tour par tour 
        while (hero.isAlive() && target.isAlive()) {
            System.out.println("\n New Round");

            
            
            // PHASE 1 : Preparation des actionsspeciale
            if (!hero.isSpecialReady()) hero.specialAction();
            if (!target.isSpecialReady()) target.specialAction();

            // PHASE 2 on attaccke
            hero.attack(target);
            if (!target.isAlive()) break;

            target.attack(hero);
            if (!hero.isAlive()) break;

            // PHASE 3 on regenere de ressource
            hero.regenerateResource();
        }

        //Résultat du combat
        if (!target.isAlive()) {
            current.getMonsters().remove(target);
            hero.gainXP(target.getXpReward());
            System.out.println(target.getName() + " has been defeated!");

            // Vérifie si c'est le boss final Dragon
            if (target instanceof Dragon) {
                System.out.println("\n  You have slain the mighty Dragon!");
                System.out.println(" Congratulations, you’ve won the game!");
                engine.stopGame();
            }

        } else if (!hero.isAlive()) {
            System.out.println(hero.getName() + " has been slain...");
            engine.stopGame();
        }
    }
}
