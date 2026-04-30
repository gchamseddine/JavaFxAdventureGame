package adventuretextui.combatantsmvc.combatantsmodel;

import oldgame.domain.character.combatants.Combatants;


public abstract class CombatantModel implements mvc.Model {

    protected final Combatants domain;

    public CombatantModel(Combatants domain) {
        // Garde un lien vers le combattant du domaine.
        this.domain = domain;
    }

    @Override
    public void run() {
        // Rien a lancer ici.
    }

    public abstract void attack(CombatantModel target);

    public abstract void specialAction();

    public void dealDamage(CombatantModel target, int damage) {
        // Inflige des degats sans prints du domaine.
        if (target == null) return;
        if (damage <= 0) return;
        if (!target.isAlive()) return;

        target.takeDamage(damage);
    }

    public void takeDamage(int amount) {
        // Baisse les PV ici; la vue s'occupe d'afficher.
        if (amount <= 0) return;
        if (!isAlive()) return;

        int newHp = Math.max(0, domain.getCurrentHealth() - amount);
        domain.setCurrentHealth(newHp);
    }

    public boolean isAlive() {
        // Vrai si les PV sont au-dessus de 0.
        return domain.isAlive();
    }

    public String getName() {
        // Nom pour l'affichage.
        return domain.getName();
    }

    public int getCurrentHealth() {
        // PV actuels.
        return domain.getCurrentHealth();
    }

    public int getMaxHealth() {
        // PV max.
        return domain.getMaxHealth();
    }

    public void setCurrentHealth(int hp) {
        // Modifie les PV actuels.
        domain.setCurrentHealth(hp);
    }

    public void setMaxHealth(int hp) {
        // Modifie les PV max.
        domain.setMaxHealth(hp);
    }

    public int getBaseAttack() {
        // Attaque de base.
        return domain.getBaseAttack();
    }

    public boolean isSpecialReady() {
        // Peut utiliser le special.
        return domain.isSpecialReady();
    }

    public void setSpecialReady(boolean ready) {
        // Modifie l'etat du special.
        domain.setSpecialReady(ready);
    }

    public Combatants domainCombatant() {
        // Recupere l'objet du domaine.
        return domain;
    }
}

