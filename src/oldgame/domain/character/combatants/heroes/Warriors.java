package oldgame.domain.character.combatants.heroes;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.Combatants;
import oldgame.domain.util.GameLog;

public class Warriors extends Heroes {

    public static final String RESOURCE_NAME = "Stamina";
    public static final int DEFAULT_STAMINA = 100;
    
    public Warriors(String name, String description, Location startingRoom) {
        super(name, description, startingRoom,
              DEFAULT_HEALTH, DEFAULT_ATTACK,
              RESOURCE_NAME, DEFAULT_STAMINA);
    }

    @Override
    public void attack(Combatants target) {
        // Si une attaque speciale a ete preparee, on l'utilise.
        if (isSpecialReady()) {
            useRageStrike(target);
            setSpecialReady(false);
            return;
        }

        //  Attaque normale
        if (!spendResource(10)) {
            GameLog.log(getName() + " est trop epuisé pour attaquer !");
            return;
        }

        int damage = getTotalAttack() + 5;
        GameLog.log(getName() + " frappe puissamment avec son epee !");
        dealDamage(target, damage);
    }


    @Override
    public boolean spendResource(int amount) {
        if (getCurrentResource() < amount) return false;
        int newValue = getCurrentResource() - amount;
        setCurrentResource(newValue);
        return true;
    }

    @Override
    public void recoverResource(int amount) {
        if (amount <= 0) return;

        // Calcule la nouvelle valeur de ressource.
        int newValue = Math.min(getCurrentResource() + amount, getMaxResource()); // si la valeur est >getMaxResource on prend MaxResource comme valeur

        // Applique avec le setter.
        setCurrentResource(newValue);

        GameLog.log(getName() + " recovers " + amount + " " + getResourceName() +
                " (" + getCurrentResource() + "/" + getMaxResource() + ")");
    }


    @Override
    public int getRegenRate() {
        return 3;
    }

    @Override
    public void act() {
        GameLog.log(getName() + " stands ready for battle.");
    }

    @Override
    public void specialAction() {
        // Prepare l'attaque speciale pour la prochaine frappe.
        if (!spendResource(15)) {
            GameLog.log(getName() + " n'a pas assez d'endurance pour liberer sa rage !");
            return;
        }

        GameLog.log(getName() + " pousse un cri de guerre furieux... sa prochaine attaque sera surpuissante !");
        setSpecialReady(true);
    }
    
    private void useRageStrike(Combatants target) {
        int damage = (getTotalAttack() + 10) * 2;
        GameLog.log(getName() + " libere sa RAGE et assene un COUP COLOSSAL !");
        dealDamage(target, damage);
    }
}
