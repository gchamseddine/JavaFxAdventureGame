package heroes.model;

import domain.character.combatants.monsters.Monsters;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.image.Image;

public abstract class MonstersModel extends CombatantModel {

    protected final Monsters monster;

    private final StringProperty nameProperty = new SimpleStringProperty();
    private final IntegerProperty xpRewardProperty = new SimpleIntegerProperty();
    private final ObjectProperty<Image> imageProperty = new SimpleObjectProperty<>();

    public MonstersModel(Monsters monster) {
        super(monster);
        this.monster = monster;
        syncMonsterProps();
    }

    public void syncMonsterProps() {
        nameProperty.set(monster.getName());
        xpRewardProperty.set(monster.getXpReward());
    }

    public String getName() {
        return monster.getName();
    }

    public int getXpReward() {
        return monster.getXpReward();
    }

    public void setXpReward(int xpReward) {
        monster.setXpReward(xpReward);
        syncMonsterProps();
    }

    public StringProperty nameProperty() {
        return nameProperty;
    }

    public IntegerProperty xpRewardProperty() {
        return xpRewardProperty;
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
}