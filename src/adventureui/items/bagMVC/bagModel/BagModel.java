package adventureui.items.bagMVC.bagModel;

import adventureui.items.itemModel.ItemModel;
import domain.character.combatants.heroes.Heroes;
import domain.items.Item;
import domain.items.bag.Bag;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;

public class BagModel extends ItemModel {

    protected final Bag bag;

    private final IntegerProperty itemCountProperty = new SimpleIntegerProperty();
    private final StringProperty contentsProperty = new SimpleStringProperty();

    public BagModel(Bag bag) {
        super(bag);
        this.bag = bag;
        syncBagProps();
    }

    public final void syncBagProps() {
        itemCountProperty.set(bag.getItems().size());
        contentsProperty.set(buildContentsText());
    }

    private String buildContentsText() {
        if (bag.isEmpty()) {
            return "Bag is empty";
        }

        StringBuilder sb = new StringBuilder();
        for (Item item : bag.getItems()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(item.getName());
        }
        return sb.toString();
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

    public StringProperty contentsProperty() {
        return contentsProperty;
    }

    public Bag domainBag() {
        return bag;
    }
}