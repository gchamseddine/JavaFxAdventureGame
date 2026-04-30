package adventureui.items.bagMVC.bagModel;

import adventureui.items.itemModel.ItemModel;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.bag.Bag;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class BagModel extends ItemModel {

    protected final Bag bag;

    private final IntegerProperty itemCountProperty = new SimpleIntegerProperty();

    public BagModel(Bag bag) {
        super(bag);
        this.bag = bag;
        syncBagProps();
    }

    public final void syncBagProps() {
        itemCountProperty.set(bag.getItems().size());
    }

    @Override
    public void use(Heroes hero) {
        if (hero == null) return;

        syncFromDomain();
        syncBagProps();
    }

    public IntegerProperty itemCountProperty() {
        return itemCountProperty;
    }

    public Bag domainBag() {
        return bag;
    }
}