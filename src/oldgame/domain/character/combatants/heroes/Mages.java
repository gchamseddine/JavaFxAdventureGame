package oldgame.domain.character.combatants.heroes;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.Combatants;

public class Mages extends Heroes {

    public static final String RESOURCE_NAME = "Mana";
    public static final int DEFAULT_MANA = 120;
    
    public Mages(String name, String description, Location startingRoom) {
        super(name, description, startingRoom,
              DEFAULT_HEALTH - 30,    
              DEFAULT_ATTACK - 2,     
              RESOURCE_NAME, DEFAULT_MANA);
    }

    @Override
    public void attack(Combatants target) {
        if (isSpecialReady()) {
            useArcaneBurst(target);
            setSpecialReady(false);
            return;
        }

        if (!spendResource(12)) {
            System.out.println(getName() + " n’a pas assez de mana pour lancer un sort !");
            return;
        }

        int damage = getTotalAttack() + 12;
        System.out.println(getName() + " lance une boule de feu !");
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

        System.out.println(getName() + " restores " + amount + " " + getResourceName() +
                " (" + getCurrentResource() + "/" + getMaxResource() + ")");
    }

    @Override
    public int getRegenRate() {
        return 8;   // mages regenerate ressources le plus vite  (par seconde)
    }


    @Override
    public void act() {
        System.out.println(getName() + " studies arcane energies...");
    }

    @Override
    public void specialAction() {
        // Le Mage se concentre pour préparer une explosion arcanique
        if (!spendResource(20)) {
            System.out.println(getName() + " n’a pas assez de mana pour canaliser une Explosion Arcanique !");
            return;
        }

        System.out.println(getName() + " ferme les yeux et concentre son énergie... une puissance mystique se rassemble !");
        setSpecialReady(true);
    }
    
    private void useArcaneBurst(Combatants target) {
        int damage = (getTotalAttack() + 20) * 2;
        System.out.println(" mort " + getName() + " libère une EXPLOSION ARCANIQUE dévastatrice !");
        dealDamage(target, damage);
    }
}
