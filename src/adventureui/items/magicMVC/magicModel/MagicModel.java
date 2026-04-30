package adventureui.items.magicMVC.magicModel;

import adventureui.items.itemModel.ItemModel;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.magic.HealingWand;
import oldgame.domain.items.magic.MagicItem;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class MagicModel extends ItemModel {
    
    protected final MagicItem magicItem;

    private final IntegerProperty powerAmountProperty = new SimpleIntegerProperty();

    public MagicModel(MagicItem magicItem){
        super(magicItem);
        this.magicItem = magicItem;
        syncMagicProps();
    }

    public final void syncMagicProps(){
        powerAmountProperty.set(magicItem.getPower());
    }

    @Override
    public void use(Heroes hero) {
        if (hero == null) return;

        if (magicItem instanceof HealingWand){
            hero.setCurrentHealth(hero.getCurrentHealth() + magicItem.getPower());
        }
        else hero.setCurrentResource(hero.getCurrentResource() + magicItem.getPower());
        syncFromDomain();
    }

    public int getPower(){
        return magicItem.getPower();
    }

    public IntegerProperty powerAmountProperty(){
        return powerAmountProperty;
    }

    public MagicItem domainMagicItem(){
        return magicItem;
    }
}
