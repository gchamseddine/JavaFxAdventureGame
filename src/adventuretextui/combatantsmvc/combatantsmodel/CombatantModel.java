package adventuretextui.combatantsmvc.combatantsmodel;

import domain.character.combatants.Combatants;


public abstract class CombatantModel implements mvc.Model {

    protected final Combatants domain;

    public CombatantModel(Combatants domain) {
        // Keep a link to the domain fighter.
        this.domain = domain;
    }

    @Override
    public void run() {
        // Nothing to run here.
    }

    public abstract void attack(CombatantModel target);

    public abstract void specialAction();

    public void dealDamage(CombatantModel target, int damage) {
        // Hurt the target without printing from the domain.
        if (target == null) return;
        if (damage <= 0) return;
        if (!target.isAlive()) return;

        target.takeDamage(damage);
    }

    public void takeDamage(int amount) {
        // Lower HP here; the view handles prints.
        if (amount <= 0) return;
        if (!isAlive()) return;

        int newHp = Math.max(0, domain.getCurrentHealth() - amount);
        domain.setCurrentHealth(newHp);
    }

    public boolean isAlive() {
        // True if HP is above 0.
        return domain.isAlive();
    }

    public String getName() {
        // Name for display.
        return domain.getName();
    }

    public int getCurrentHealth() {
        // Current HP.
        return domain.getCurrentHealth();
    }

    public int getMaxHealth() {
        // Max HP.
        return domain.getMaxHealth();
    }

    public void setCurrentHealth(int hp) {
        // Set current HP.
        domain.setCurrentHealth(hp);
    }

    public void setMaxHealth(int hp) {
        // Set max HP.
        domain.setMaxHealth(hp);
    }

    public int getBaseAttack() {
        // Base attack.
        return domain.getBaseAttack();
    }

    public boolean isSpecialReady() {
        // Can use special move.
        return domain.isSpecialReady();
    }

    public void setSpecialReady(boolean ready) {
        // Set if special move is ready.
        domain.setSpecialReady(ready);
    }

    public Combatants domainCombatant() {
        // Get the domain object.
        return domain;
    }
}

