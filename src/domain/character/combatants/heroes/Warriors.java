package domain.character.combatants.heroes;
import domain.location.Location;
import domain.character.combatants.Combatants;

public class Warriors extends Heroes {

    public static final String RESOURCE_NAME = "Stamina";
    public static final int DEFAULT_STAMINA = 100;
    private boolean specialReady = false;
    
    public Warriors(String name, String description, Location startingRoom) {
        super(name, description, startingRoom,
              DEFAULT_HEALTH, DEFAULT_ATTACK,
              RESOURCE_NAME, DEFAULT_STAMINA);
    }

    @Override
    public void attack(Combatants target) {
        // Si une attaque spéciale a été préparée, on l’utilise
        if (specialReady) {
            useRageStrike(target);
            specialReady = false;
            return;
        }

        //  Attaque normale
        if (!spendResource(10)) {
            System.out.println(getName() + " est trop épuisé pour attaquer !");
            return;
        }

        int damage = getTotalAttack() + 5;
        System.out.println(getName() + " frappe puissamment avec son épée !");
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

        // calculate new resource value
        int newValue = Math.min(getCurrentResource() + amount, getMaxResource()); // si la valeur est >getMaxResource on prend MaxResource comme valeur

        // apply using setter
        setCurrentResource(newValue);

        System.out.println(getName() + " recovers " + amount + " " + getResourceName() +
                " (" + getCurrentResource() + "/" + getMaxResource() + ")");
    }


    @Override
    public int getRegenRate() {
        return 3;
    }

    @Override
    public void act() {
        System.out.println(getName() + " stands ready for battle.");
    }

    @Override
    public void specialAction() {
        // Prépare l'attaque spéciale pour la prochaine frappe
        if (!spendResource(15)) {
            System.out.println(getName() + " n’a pas assez d’endurance pour libérer sa rage !");
            return;
        }

        System.out.println(getName() + " pousse un cri de guerre furieux... sa prochaine attaque sera surpuissante !");
        specialReady = true;
    }
    
    private void useRageStrike(Combatants target) {
        int damage = (getTotalAttack() + 10) * 2;
        System.out.println("mort " + getName() + " libère sa RAGE et assène un COUP COLOSSAL !");
        dealDamage(target, damage);
    }
}
