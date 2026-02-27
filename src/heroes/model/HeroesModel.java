package heroes.model;

import javafx.beans.property.*;
import combatants.model.CombatantModel;
import domain.items.Item;
import domain.items.bag.Bag;
import domain.items.equipment.Equipment;
import domain.items.weapons.Weapon;
import domain.location.Location;
import domain.location.exits.Exit;

public abstract class HeroesModel extends CombatantModel {

    protected Weapon equippedWeapon;
    protected Equipment equippedEquipment;

    protected Bag bag;

    protected int level;
    protected int xp;
    protected int maxResource;
    protected int currentResource;
    protected String resourceName;

    /* ===================== PROPERTIES ===================== */

    private final StringProperty nameProperty = new SimpleStringProperty();
    private final IntegerProperty hpProperty = new SimpleIntegerProperty();
    private final IntegerProperty maxHpProperty = new SimpleIntegerProperty();
    private final IntegerProperty levelProperty = new SimpleIntegerProperty();
    private final IntegerProperty xpProperty = new SimpleIntegerProperty();
    private final IntegerProperty resourceProperty = new SimpleIntegerProperty();
    private final IntegerProperty maxResourceProperty = new SimpleIntegerProperty();
    private final StringProperty resourceNameProperty = new SimpleStringProperty();
    private final IntegerProperty attackProperty = new SimpleIntegerProperty();
    private final StringProperty locationProperty = new SimpleStringProperty();

    /* ====================================================== */

    public HeroesModel(String name, String description, Location startingRoom,
                     int maxHealth, int baseAttack,
                     String resourceName, int maxResource) {

        super(name, description, startingRoom, maxHealth, baseAttack);

        this.bag = new Bag("Bag", "A simple storage bag.");
        this.level = 1;
        this.xp = 0;
        this.resourceName = resourceName;
        this.maxResource = maxResource;
        this.currentResource = maxResource;

        // initial values
        nameProperty.set(name);
        hpProperty.set(currenthealth);
        maxHpProperty.set(maxhealth);
        levelProperty.set(level);
        xpProperty.set(xp);
        resourceProperty.set(currentResource);
        maxResourceProperty.set(maxResource);
        attackProperty.set(getTotalAttack());
        resourceNameProperty.set(resourceName);

        if (startingRoom == null) {
            locationProperty.set("None");
        } else {
            locationProperty.set(startingRoom.getName());
        }
    }

    /* -------- RESOURCE -------- */

    public abstract boolean spendResource(int amount);
    public abstract void recoverResource(int amount);
    public abstract int getRegenRate();

    public void regenerateResource() {
        recoverResource(getRegenRate());
        resourceProperty.set(currentResource);
    }

    /* -------- MOVEMENT -------- */

    public boolean moveTo(String direction) {

        if (startingRoom == null) return false;

        Exit exit = startingRoom.getExit(direction.toLowerCase());
        if (exit == null) return false;

        exit.unlock();
        if (!exit.open()) return false;

        startingRoom = exit.getDestination();

        if (startingRoom == null) {
            locationProperty.set("None");
        } else {
            locationProperty.set(startingRoom.getName());
        }

        return true;
    }

    /* -------- INVENTORY -------- */

    public void pickUp(Item item) {
        bag.addItem(item);
    }

    public boolean useItem(String name) {
        Item item = bag.findByName(name);
        if (item == null) return false;

        item.use(null);

        hpProperty.set(currenthealth);
        resourceProperty.set(currentResource);

        return true;
    }

    public Bag getBag() { return bag; }

    /* -------- EQUIPMENT -------- */

    public boolean equipWeapon(Weapon weapon) {
        if (equippedWeapon == weapon) return false;

        equippedWeapon = weapon;
        attackProperty.set(getTotalAttack());
        return true;
    }

    public void equipEquipment(Equipment equipment) {
        equippedEquipment = equipment;
    }

    /* -------- XP -------- */

    public boolean gainXP(int gained) {

        xp += gained;
        xpProperty.set(xp);

        if (xp >= level * 100) {
            levelUp();
            return true;
        }

        return false;
    }

    protected void levelUp() {

        level++;
        xp = 0;
        maxhealth += 10;
        baseAttack += 2;
        maxResource += 10;
        currentResource = maxResource;
        currenthealth = maxhealth;

        levelProperty.set(level);
        xpProperty.set(xp);
        hpProperty.set(currenthealth);
        maxHpProperty.set(maxhealth);
        resourceProperty.set(currentResource);
        maxResourceProperty.set(maxResource);
        attackProperty.set(getTotalAttack());
    }

    /* -------- HEALING -------- */

public void heal(int amount) {
    if (amount <= 0) return;

    currenthealth = Math.min(maxhealth, currenthealth + amount);
    hpProperty.set(currenthealth);
}

/* -------- UNEQUIP -------- */

public void unequipWeapon() {
    equippedWeapon = null;
    attackProperty.set(getTotalAttack());
}

public void unequipEquipment() {
    equippedEquipment = null;
}

/* -------- XP TO NEXT LEVEL -------- */

protected int xpToNextLevel() {
    return level * 100;
}

    /* ================= PROPERTY GETTERS ================= */

    public StringProperty nameProperty() { return nameProperty; }
    public IntegerProperty hpProperty() { return hpProperty; }
    public IntegerProperty maxHpProperty() { return maxHpProperty; }
    public IntegerProperty levelProperty() { return levelProperty; }
    public IntegerProperty xpProperty() { return xpProperty; }
    public IntegerProperty resourceProperty() { return resourceProperty; }
    public IntegerProperty maxResourceProperty() { return maxResourceProperty; }
    public StringProperty resourceNameProperty() { return resourceNameProperty; }
    public IntegerProperty attackProperty() { return attackProperty; }
    public StringProperty locationProperty() { return locationProperty; }



    public int getTotalDefense() {
    
    	if (equippedEquipment == null) {
        return 0;
    
    	}
    	else {
    		return equippedEquipment.getDefenseBonus();
    	}

    }


    public int getTotalAttack() {
    
    	if (equippedWeapon == null) {
    		return baseAttack;
    	} else {
    		return baseAttack + equippedWeapon.getAttackBonus();
    
    	}

    }

}
