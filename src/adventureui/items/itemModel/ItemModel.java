package adventureui.items.itemModel;

import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.Item;
import javafx.beans.property.*;
import javafx.scene.image.Image;
import mvc.Model;

public abstract class ItemModel implements Model {

    protected final Item domain;

    private final StringProperty nameProperty = new SimpleStringProperty();
    private final StringProperty descriptionProperty = new SimpleStringProperty();
    private final ObjectProperty<Image> imageProperty = new SimpleObjectProperty<>();

    public ItemModel(Item domain) {
        this.domain = domain;
        syncFromDomain();
    }

    @Override
    public void run() {
        // empty
    }

    public final void syncFromDomain() {
        nameProperty.set(domain.getName());
        descriptionProperty.set(domain.getDescription());
    }

    public void use(Heroes hero) {
        domain.use(hero);
        syncFromDomain();
    }

    public String getName() {
        return domain.getName();
    }

    public String getDescription() {
        return domain.getDescription();
    }

    public Item domainItem() {
        return domain;
    }

    public ObjectProperty<Image> imageProperty() {
        return imageProperty;
    }

    public Image getImage() {
        return imageProperty.get();
    }

    public void setImage(Image image) {
        imageProperty.set(image);
    }

    public StringProperty nameProperty() {
        return nameProperty;
    }

    public StringProperty descriptionProperty() {
        return descriptionProperty;
    }
}