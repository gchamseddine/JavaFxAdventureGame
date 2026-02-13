package combatants.model;

import domain.location.Location;

public abstract class CombatantModel {

    public static final int DEFAULT_HEALTH = 100;
    public static final int DEFAULT_ATTACK = 10;

    protected String name;
    protected String description;
    protected Location startingRoom;

    protected int maxhealth;
    protected int currenthealth;
    protected int baseAttack;

    protected boolean specialReady = false;

    public CombatantModel(String name, String description, Location startingRoom,
                          int maxHealth, int baseAttack) {
        this.name = name;
        this.description = description;
        this.startingRoom = startingRoom;
        this.maxhealth = maxHealth;
        this.currenthealth = maxHealth;
        this.baseAttack = baseAttack;
    }

    public CombatantModel(String name, String description, Location startingRoom) {
        this(name, description, startingRoom, DEFAULT_HEALTH, DEFAULT_ATTACK);
    }

    /* -------- ABSTRACT ACTIONS -------- */

    public abstract void specialAction();
    public abstract void attack(CombatantModel target);

    /* -------- COMBAT LOGIC -------- */

    public void dealDamage(CombatantModel target, int damage) {
        if (target == null || !target.isAlive()) return;
        target.takeDamage(damage);
    }

    public void takeDamage(int amount) {
        if (amount <= 0) return;
        currenthealth = Math.max(0, currenthealth - amount);
    }

    public boolean isAlive() {
        return currenthealth > 0;
    }

    /* -------- GETTERS -------- */

    public String getName() { return name; }
    public Location getStartingRoom() { return startingRoom; }
    public int getCurrentHealth() { return currenthealth; }
    public int getMaxHealth() { return maxhealth; }
    public int getBaseAttack() { return baseAttack; }

    /* -------- SETTERS -------- */

    public void setCurrentHealth(int hp) {
        currenthealth = Math.max(0, Math.min(hp, maxhealth));
    }

    public void setMaxHealth(int max) {
        maxhealth = max;
        if (currenthealth > maxhealth) currenthealth = maxhealth;
    }

    public void setBaseAttack(int atk) {
        baseAttack = atk;
    }

    public boolean isSpecialReady() { return specialReady; }
    public void setSpecialReady(boolean ready) { specialReady = ready; }
}