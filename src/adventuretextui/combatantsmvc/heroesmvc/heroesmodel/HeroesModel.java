package adventuretextui.combatantsmvc.heroesmvc.heroesmodel;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import domain.character.combatants.heroes.Heroes;
import domain.items.Item;
import domain.items.bag.Bag;
import domain.items.equipment.Equipment;
import domain.items.weapons.Weapon;
import domain.location.Location;
import domain.location.exits.Exit;
import domain.location.exits.SecretCodeExit;

import java.util.List;

public abstract class HeroesModel extends CombatantModel {

    protected final Heroes hero;

    public HeroesModel(Heroes hero) {
        // Keep a link to the domain hero.
        super(hero);
        this.hero = hero;
    }

    public Heroes domainHero() {
        // Get the domain hero.
        return hero;
    }

    public Location getCurrentLocation() {
        // Current room of the hero.
        return hero.getstartingRoom();
    }

    public String getLocationName() {
        // Room name for display.
        Location loc = getCurrentLocation();
        return loc == null ? "None" : loc.getName();
    }

    public boolean moveTo(Exit exit) {
        // Move to another room without domain prints.
        if (exit == null) return false;
        if (hero.getstartingRoom() == null) return false;

        if (exit.needsCode()) return false;

        exit.setLocked(false);
        exit.setOpen(true);
        hero.setStartingRoom(exit.getDestination());
        return true;
    }

    public boolean unlockWithCode(SecretCodeExit exit, int code) {
        // Unlock a coded door without asking input here.
        if (exit == null) return false;
        if (!exit.needsCode()) return true;
        if (!exit.checkCode(code)) return false;

        exit.setLocked(false);
        return true;
    }

    public void pickUp(Item item) {
        // Put an item in the bag.
        if (item == null) return;
        hero.getBag().addItem(item);
    }

    public boolean useItem(String itemName) {
        // Use an item by name if it exists.
        if (itemName == null || itemName.isBlank()) return false;
        Item item = hero.getBag().findByName(itemName);
        if (item == null) return false;
        item.use(hero);
        return true;
    }

    public List<Item> getBagItems() {
        // Safe list of items.
        return hero.getBag().getItems();
    }

    public boolean isBagEmpty() {
        // True if there is no item.
        return hero.getBag().isEmpty();
    }

    public void heal(int amount) {
        // Add HP without prints.
        if (amount <= 0) return;
        int newHp = Math.min(getMaxHealth(), getCurrentHealth() + amount);
        domain.setCurrentHealth(newHp);
    }

    public void gainXP(int gained) {
        // Add XP and level up if needed.
        if (gained <= 0) return;

        hero.setXP(hero.getXP() + gained);
        if (hero.getXP() >= xpToNextLevel()) levelUp();
    }

    public int xpToNextLevel() {
        // XP needed for next level.
        return hero.xpToNextLevel();
    }

    public void levelUp() {
        // Simple level up rules.
        hero.setLevel(hero.getLevel() + 1);
        hero.setXP(0);
        hero.setMaxHealth(hero.getMaxHealth() + 10);
        hero.setBaseAttack(hero.getBaseAttack() + 2);
        hero.setMaxResource(hero.getMaxResource() + 10);
        hero.setCurrentResource(hero.getMaxResource());
        hero.setCurrentHealth(hero.getMaxHealth());
    }

    public void regenerateResource() {
        // Auto regen based on hero type.
        recoverResource(getRegenRate());
    }

    public int getLevel() {
        // Hero level.
        return hero.getLevel();
    }

    public void setLevel(int level) {
        // Set hero level.
        hero.setLevel(level);
    }

    public int getXP() {
        // Current XP.
        return hero.getXP();
    }

    public void setXP(int xp) {
        // Set current XP.
        hero.setXP(xp);
    }

    public int getCurrentResource() {
        // Current resource.
        return hero.getCurrentResource();
    }

    public void setCurrentResource(int value) {
        // Set current resource.
        hero.setCurrentResource(value);
    }

    public int getMaxResource() {
        // Max resource.
        return hero.getMaxResource();
    }

    public void setMaxResource(int value) {
        // Set max resource.
        hero.setMaxResource(value);
    }

    public String getResourceName() {
        // Resource name.
        return hero.getResourceName();
    }

    public void setResourceName(String name) {
        // Set resource name.
        hero.setResourceName(name);
    }

    public int getTotalAttack() {
        // Base attack + weapon.
        return hero.getTotalAttack();
    }

    public int getTotalDefense() {
        // Armor defense.
        return hero.getTotalDefense();
    }

    public Bag getBag() {
        // Bag access for advanced use.
        return hero.getBag();
    }

    public Weapon getEquippedWeapon() {
        // Current weapon.
        return hero.getEquippedWeapon();
    }

    public Equipment getEquippedEquipment() {
        // Current armor.
        return hero.getEquippedEquipment();
    }

    public void equipWeapon(Weapon weapon) {
        // Equip a weapon.
        if (weapon == null) return;
        hero.equipWeapon(weapon);
    }

    public void equipEquipment(Equipment equipment) {
        // Equip an armor.
        if (equipment == null) return;
        hero.equipEquipment(equipment);
    }

    public void unequipWeapon() {
        // Remove weapon.
        hero.unequipWeapon();
    }

    public void unequipEquipment() {
        // Remove armor.
        hero.unequipEquipment();
    }

    @Override
    public void takeDamage(int amount) {
        // Take damage with defense, without prints.
        if (amount <= 0) return;
        if (!isAlive()) return;

        int reduced = Math.max(0, amount - hero.getTotalDefense());
        int newHp = Math.max(0, hero.getCurrentHealth() - reduced);
        hero.setCurrentHealth(newHp);
    }

    public abstract boolean spendResource(int amount);

    public abstract void recoverResource(int amount);

    public abstract int getRegenRate();
}

