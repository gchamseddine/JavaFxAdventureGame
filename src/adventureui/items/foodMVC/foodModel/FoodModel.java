package adventureui.items.foodMVC.foodModel;

import adventureui.items.itemModel.ItemModel;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.food.Food;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class FoodModel extends ItemModel {

    protected final Food food;

    private final IntegerProperty healAmountProperty = new SimpleIntegerProperty();

    public FoodModel(Food food) {
        super(food);
        this.food = food;
        syncFoodProps();
    }

    public final void syncFoodProps() {
        healAmountProperty.set(food.getHealAmount());
    }

    @Override
    public void use(Heroes hero) {
        if (hero == null) {
            return;
        }

        hero.setCurrentHealth(hero.getCurrentHealth() + food.getHealAmount());
        syncFromDomain();
    }

    public int getHealAmount() {
        return food.getHealAmount();
    }

    public IntegerProperty healAmountProperty() {
        return healAmountProperty;
    }

    public Food domainFood() {
        return food;
    }
}