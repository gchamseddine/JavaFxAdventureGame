package heroes.model;


import combatants.model.CombatantModel;
import domain.location.Location;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class AssassinModel extends HeroesModel {

    public static final String RESOURCE_NAME = "Energy";
    public static final int DEFAULT_ENERGY = 80;

    // UI can bind to this if you want (optional)
    private final BooleanProperty specialReadyProperty = new SimpleBooleanProperty(false);

    public AssassinModel(String name, String description, Location startingRoom) {
        super(
                name, description, startingRoom,
                DEFAULT_HEALTH - 20,
                DEFAULT_ATTACK + 3,
                RESOURCE_NAME, DEFAULT_ENERGY
        );
    }


    /* ===================== COMBAT ===================== */

    public void attack(CombatantModel target) {

        if (target == null) return;
        if (!target.isAlive()) return;

        // If special is ready -> use it
        if (isSpecialReady()) {
            useBackstab(target);
            setSpecialReady(false);
            return;
        }

        // Normal attack cost
        if (!spendResource(8)) {
            return; // controller/view may display "too tired"
        }

        int damage = getTotalAttack() + 4;
        dealDamage(target, damage);

        // sync UI properties (resource already updated in spendResource)
        attackProperty().set(getTotalAttack());
    }

    @Override
    public void specialAction() {

        if (!spendResource(12)) {
            return;
        }

        setSpecialReady(true);
        // resourceProperty updated in spendResource
    }

    private void useBackstab(CombatantModel target) {
        int damage = (getTotalAttack() + 10) * 2;
        dealDamage(target, damage);
        attackProperty().set(getTotalAttack());
    }


    

     @Override
    public boolean spendResource(int amount) {
        if (currentResource < amount) return false;

        currentResource -= amount;
        resourceProperty().set(currentResource);
        return true;
    }

     @Override
    public void recoverResource(int amount) {
        if (amount <= 0) return;

        currentResource = Math.min(currentResource + amount, maxResource);
        resourceProperty().set(currentResource);
    }

    @Override
    public int getRegenRate() {
        return 5;
    }

    public boolean isSpecialReady() {
        return specialReadyProperty.get();
    }

    public void setSpecialReady(boolean ready) {
        specialReadyProperty.set(ready);
    }

    public BooleanProperty specialReadyProperty() {
        return specialReadyProperty;
    }
}
