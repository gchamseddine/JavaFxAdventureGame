package adventureui.gameplay.commandgui.usecommandmvc.usecommandModel;

import adventureui.gameplay.commandgui.MyCommand;
import oldgame.domain.items.Item;

public class UseCommandModel implements MyCommand {

    private boolean useRequested = false;    
    private boolean used = false;
    private boolean equipped = false;
    private Item usedItem;

    @Override
    public void run() {
        useRequested = true;

        if (usedItem == null) return;

        if (usedItem instanceof oldgame.domain.items.weapons.Weapon ||
            usedItem instanceof oldgame.domain.items.equipment.Equipment) {
            equipped = true;
        } else {
            used = true;
        }
    }

    public boolean isUseRequested() {
        return useRequested;
    }

    public boolean isUsed() { 
        return used; 
    }
    
    public boolean isEquipped() {
         return equipped; 
        }
    
    public Item getUsedItem() {
         return usedItem; 
        }

    public void setItem(Item item) {
        this.usedItem = item;
    }

    public void reset() {
        useRequested = false;
        used = false;
        equipped = false;
        usedItem = null;
    }
}