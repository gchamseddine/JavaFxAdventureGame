package oldgame.application.commands;

import oldgame.application.GameEngine;
import oldgame.domain.items.Item;
import oldgame.domain.items.bag.Bag;
import oldgame.domain.items.weapons.Weapon;
import oldgame.domain.items.equipment.Equipment;
public class UseCommand implements Command {

    @Override
    public String getName() {
        return "use";
    }

    @Override
    public void execute(GameEngine engine, String[] args) {
        if (args.length == 0) {
            System.out.println("Use what?");
            return;
        }

        String itemName = args[0];
        Bag bag = engine.getPlayer().getBag();
        Item item = bag.findByName(itemName);
        
        if (item == null) {
            System.out.println("You don’t have that item.");
            return;
        }
     // polymorphism s en occupe de la methode use implementer dans les sous classe 
        item.use(engine.getPlayer());
    }
}
