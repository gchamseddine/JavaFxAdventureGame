package domain.character.combatants.heroes;
import domain.location.Location;
import domain.character.combatants.Combatants;

public class Assassins extends Heroes {

    public static final String RESOURCE_NAME = "Energy";
    public static final int DEFAULT_ENERGY = 80;
    private boolean specialReady = false;
    
    public Assassins(String name, String description, Location startingRoom) {
        super(name, description, startingRoom,
              DEFAULT_HEALTH - 20,   // moins de vie
              DEFAULT_ATTACK + 3,    // plus d'attaque
              RESOURCE_NAME, DEFAULT_ENERGY);
    }

    @Override
    public void attack(Combatants target) {
        // Si une attaque spéciale est prete, on l'utilise immédiatement
        if (isSpecialReady()) {
            useBackstab(target);
            setSpecialReady(false);
            return;
        }

        // Attaque normale
        if (!spendResource(8)) {
            System.out.println(getName() + " est trop fatigué pour attaquer !");
            return;
        }

        int damage = getTotalAttack() + 4;
        System.out.println(getName() + " effectue une frappe rapide !");
        dealDamage(target, damage);
    }


    @Override
    public boolean spendResource(int amount) {
        if (getCurrentResource() < amount) return false;
        setCurrentResource(getCurrentResource() - amount);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        if (amount <= 0) return;

        int newValue = Math.min(getCurrentResource() + amount, getMaxResource());
        setCurrentResource(newValue);

        System.out.println(getName() + " recovers " + amount + " " + getResourceName() +
                " (" + getCurrentResource() + "/" + getMaxResource() + ")");
    }

    @Override
    public int getRegenRate() {
        return 5;   // fast regeneration
    }

    @Override
    public void act() {
        System.out.println(getName() + " lurks in the shadows...");
    }

    @Override
    public void specialAction() {
        // Prépare le coup spécial pour la prochaine attaque
        if (!spendResource(12)) {
            System.out.println(getName() + " n’a pas assez d’énergie pour préparer un Backstab !");
            return;
        }

        System.out.println(getName() + " se fond dans les ombres le prochain coup sera dévastateur !");
        specialReady = true;
    }
    // Attaque spéciale Backstab
    private void useBackstab(Combatants target) {
        int damage = (getTotalAttack() + 10) * 2;
        System.out.println(" mort  " + getName() + " surgit derrière sa cible et exécute un BACKSTAB mortel !");
        dealDamage(target, damage);
    }

    
}
