package adventuretextui.combatantsmvc.heroesmvc.heroesmodel;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.Item;
import oldgame.domain.items.bag.Bag;
import oldgame.domain.items.equipment.Equipment;
import oldgame.domain.items.weapons.Weapon;
import oldgame.domain.location.Location;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.location.exits.SecretCodeExit;

import java.util.List;

public abstract class HeroesModel extends CombatantModel {

    protected final Heroes hero;

    public HeroesModel(Heroes hero) {
        // Garde un lien vers le heros du domaine.
        super(hero);
        this.hero = hero;
    }

    public Heroes domainHero() {
        // Recupere le heros du domaine.
        return hero;
    }

    public Location getCurrentLocation() {
        // Salle actuelle du heros.
        return hero.getstartingRoom();
    }

    public String getLocationName() {
        // Nom de salle pour l'affichage.
        Location loc = getCurrentLocation();
        return loc == null ? "None" : loc.getName();
    }

    public boolean moveTo(Exit exit) {
        // Bouge vers une autre salle, sans prints du domaine.
        if (exit == null) return false;
        if (hero.getstartingRoom() == null) return false;

        if (exit.needsCode()) return false;

        exit.setLocked(false);
        exit.setOpen(true);
        hero.setStartingRoom(exit.getDestination());
        return true;
    }

    public boolean unlockWithCode(SecretCodeExit exit, int code) {
        // Ouvre une porte a code sans demander l'entree ici.
        if (exit == null) return false;
        if (!exit.needsCode()) return true;
        if (!exit.checkCode(code)) return false;

        exit.setLocked(false);
        return true;
    }

    public void pickUp(Item item) {
        // Met un objet dans le sac.
        if (item == null) return;
        hero.getBag().addItem(item);
    }

    public boolean useItem(String itemName) {
        // Utilise un objet par nom s'il existe.
        if (itemName == null || itemName.isBlank()) return false;
        Item item = hero.getBag().findByName(itemName);
        if (item == null) return false;
        item.use(hero);
        return true;
    }

    public List<Item> getBagItems() {
        // Liste d'objets (pas de copie).
        return hero.getBag().getItems();
    }

    public boolean isBagEmpty() {
        // Vrai si le sac est vide.
        return hero.getBag().isEmpty();
    }

    public void heal(int amount) {
        // Ajoute des PV sans prints.
        if (amount <= 0) return;
        int newHp = Math.min(getMaxHealth(), getCurrentHealth() + amount);
        domain.setCurrentHealth(newHp);
    }

    public void gainXP(int gained) {
        // Ajoute l'XP et fait monter de niveau si besoin.
        if (gained <= 0) return;

        hero.setXP(hero.getXP() + gained);
        if (hero.getXP() >= xpToNextLevel()) levelUp();
    }

    public int xpToNextLevel() {
        // XP necessaire pour le niveau suivant.
        return hero.xpToNextLevel();
    }

    public void levelUp() {
        // Regles simples de level up.
        hero.setLevel(hero.getLevel() + 1);
        hero.setXP(0);
        hero.setMaxHealth(hero.getMaxHealth() + 10);
        hero.setBaseAttack(hero.getBaseAttack() + 2);
        hero.setMaxResource(hero.getMaxResource() + 10);
        hero.setCurrentResource(hero.getMaxResource());
        hero.setCurrentHealth(hero.getMaxHealth());
    }

    public void regenerateResource() {
        // Regen auto selon le type de heros.
        recoverResource(getRegenRate());
    }

    public int getLevel() {
        // Niveau du heros.
        return hero.getLevel();
    }

    public void setLevel(int level) {
        // Modifie le niveau.
        hero.setLevel(level);
    }

    public int getXP() {
        // XP actuel.
        return hero.getXP();
    }

    public void setXP(int xp) {
        // Modifie l'XP.
        hero.setXP(xp);
    }

    public int getCurrentResource() {
        // Ressource actuelle.
        return hero.getCurrentResource();
    }

    public void setCurrentResource(int value) {
        // Modifie la ressource actuelle.
        hero.setCurrentResource(value);
    }

    public int getMaxResource() {
        // Ressource max.
        return hero.getMaxResource();
    }

    public void setMaxResource(int value) {
        // Modifie la ressource max.
        hero.setMaxResource(value);
    }

    public String getResourceName() {
        // Nom de la ressource.
        return hero.getResourceName();
    }

    public void setResourceName(String name) {
        // Modifie le nom de la ressource.
        hero.setResourceName(name);
    }

    public int getTotalAttack() {
        // Attaque de base + arme.
        return hero.getTotalAttack();
    }

    public int getTotalDefense() {
        // Defense de l'armure.
        return hero.getTotalDefense();
    }

    public Bag getBag() {
        // Acces direct au sac.
        return hero.getBag();
    }

    public Weapon getEquippedWeapon() {
        // Arme actuelle.
        return hero.getEquippedWeapon();
    }

    public Equipment getEquippedEquipment() {
        // Armure actuelle.
        return hero.getEquippedEquipment();
    }

    public void equipWeapon(Weapon weapon) {
        // Equipe une arme.
        if (weapon == null) return;
        hero.equipWeapon(weapon);
    }

    public void equipEquipment(Equipment equipment) {
        // Equipe une armure.
        if (equipment == null) return;
        hero.equipEquipment(equipment);
    }

    public void unequipWeapon() {
        // Retire l'arme.
        hero.unequipWeapon();
    }

    public void unequipEquipment() {
        // Retire l'armure.
        hero.unequipEquipment();
    }

    @Override
    public void takeDamage(int amount) {
        // Prend des degats avec la defense, sans prints.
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

