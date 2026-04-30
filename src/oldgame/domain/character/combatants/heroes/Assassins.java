package oldgame.domain.character.combatants.heroes;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.util.GameLog;

public class Assassins extends Heroes {

    public static final String RESOURCE_NAME = "Energy";
    public static final int DEFAULT_ENERGY = 80;
    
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
            GameLog.log(getName() + " est trop fatigue pour attaquer !");
            return;
        }

        int damage = getTotalAttack() + 4;
        GameLog.log(getName() + " effectue une frappe rapide !");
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

        GameLog.log(getName() + " recovers " + amount + " " + getResourceName() +
                " (" + getCurrentResource() + "/" + getMaxResource() + ")");
    }

    @Override
    public int getRegenRate() {
        return 5;   // fast regeneration
    }

    @Override
    public void act() {
        GameLog.log(getName() + " lurks in the shadows...");
    }

    @Override
    public void specialAction() {
        // Prépare le coup spécial pour la prochaine attaque
        if (!spendResource(12)) {
            GameLog.log(getName() + " n'a pas assez d'energie pour preparer un Backstab !");
            return;
        }

        GameLog.log(getName() + " se fond dans les ombres le prochain coup sera devastateur !");
        setSpecialReady(true);
    }
    // Attaque spéciale Backstab
    public void useBackstab(Combatants target) {
        int damage = (getTotalAttack() + 10) * 2;
        GameLog.log(getName() + " surgit derriere sa cible et execute un BACKSTAB mortel !");
        dealDamage(target, damage);
    }

    
}
