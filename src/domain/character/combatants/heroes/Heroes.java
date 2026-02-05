package domain.character.combatants.heroes;

import domain.character.combatants.Combatants;
import domain.items.Item;
import domain.items.bag.Bag;
import domain.items.equipment.Equipment;
import domain.items.weapons.Weapon;
import domain.location.Location;
import domain.location.exits.Exit;
import domain.location.exits.SecretCodeExit;

import java.util.Scanner;

public abstract class Heroes extends Combatants{
	
	private Weapon equippedWeapon;
	private Equipment equippedEquipment;
	
	public static final String DEFAULT_RESOURCE_NAME = "Resource";
	public static final int DEFAULT_RESOURCE = 100;
	private Bag bag ;
	private int level ; 
	private int xp ;
	private int maxResource;
	private int currentResource;
	private String resourceName;
	
	
	public Heroes(String name, String description, Location startingRoom, int maxHealth, int baseAttack,
			String resourceName, int maxResource) {
		
	  super(name, description, startingRoom);
	  this.bag = new Bag("Bag", "A simple storage bag.");
	  this.level = 1;
	  this.xp = 0;
	  this.resourceName = resourceName;
	  this.maxResource = maxResource;
	  this.currentResource = maxResource;
	}
	
	public Heroes(String name, String description, Location startingRoom,
	            int maxHealth, int baseAttack) {
	  this(name, description, startingRoom, maxHealth, baseAttack,
	       DEFAULT_RESOURCE_NAME, DEFAULT_RESOURCE);
	}
	
	 public abstract boolean spendResource(int amount);
	 public abstract void recoverResource(int amount);
	 public abstract int getRegenRate();   


	   public void regenerateResource() {
	        recoverResource(getRegenRate());
	    }
	
	   public boolean moveTo(String direction) {
			 
	        if (getstartingRoom() == null) {
	            System.out.println(getName() + " is not in any room!");
	            return false;
	        }
	        
	        direction = direction.toLowerCase();
	        Exit exit = getstartingRoom().getExit(direction);
	        
	        if (exit == null) {
	            System.out.println("No exit that way!");
	            return false;
	        }
	     
	        exit.unlock();	
	        if(exit.open()) {
	        	Location nextRoom = exit.getDestination();
	        	setStartingRoom(nextRoom);
	        	System.out.println(getName() + " moves to " + nextRoom.getName() + ".");
	        	System.out.println("You are now in: " + nextRoom.getDesc());
	        }
	        return true;
	 }

	 
	 	
	 public void pickUp(Item item) {
	        bag.addItem(item);
	        System.out.println(getName() + " picked up " + item.getName() + ".");
		 		}
		
	 public void useItem(String itemName) {
        Item item = bag.findByName(itemName);
        if (item == null) {
            System.out.println("No such item in bag: " + itemName);
            return;
        }
        item.use(this);
	 }

	 public void showBag() { bag.listItems(); }

    // --- Healing & XP ---
	 public void heal(int amount) {
	        setCurrentHealth(getCurrentHealth() + amount);
	        System.out.println(getName() + " heals " + amount + " HP (" +
	                           getCurrentHealth() + "/" + getMaxHealth() + ")");
	    }

    public void gainXP(int gained) {
        xp += gained;
        System.out.println(getName() + " gains " + gained + " XP!");
        if (xp >= xpToNextLevel()) levelUp();
    }

    private int xpToNextLevel() {
    	return level * 100;
    }

    private void levelUp() {
        level++;
        xp = 0;
        setMaxHealth(getMaxHealth() + 10);
        setBaseAttack(getBaseAttack() + 2);
        maxResource += 10;
        currentResource = maxResource;
        setCurrentHealth(getMaxHealth());
        currentResource = maxResource;
        System.out.println("✨ " + getName() + " reached level " + level + "! Stats improved!");
    }

    public void showStatus() {
        System.out.printf("%s — Lvl %d | HP %d/%d | %s %d/%d | XP: %d%n",
        		getName(), level, getCurrentHealth(), getMaxHealth(),
                resourceName, currentResource, maxResource, xp);
    }
    
    public void equipWeapon(Weapon weapon) {
       
        if (this.equippedWeapon == weapon) {
            System.out.println(getName() + " already has " + weapon.getName() + " equipped.");
            return;
        }

        this.equippedWeapon = weapon;
        System.out.println(getName() + " equipped weapon: " + weapon.getName());
    }


    public void equipEquipment(Equipment equipment) {
        this.equippedEquipment = equipment;
        System.out.println(getName() + " equipped: " + equipment.getName());
    }
    
    public void unequipWeapon() {
        this.equippedWeapon = null;
    }

    public void unequipEquipment() {
        this.equippedEquipment = null;
    }
    
    
    public int getTotalDefense() {
        int defense = 0;
        if (equippedEquipment != null)
            defense += equippedEquipment.getDefenseBonus();
        return defense;
    }
    
    public int getTotalAttack() {
        int attack = getBaseAttack();
        if (equippedWeapon != null)
            attack += equippedWeapon.getAttackBonus();
        return attack;
    }
    
    @Override
    public void takeDamage(int amount) {
        int reducedAmount = Math.max(0, amount - getTotalDefense()); // si on est a <0  on prend le 0 comme valeur
        setCurrentHealth(getCurrentHealth() - reducedAmount);

        System.out.println(getName() + " takes " + reducedAmount +
                " damage (" + getCurrentHealth() + "/" + getMaxHealth() + ")");
    }
    
    //GETTERS / SETTERS
    public int getLevel() { return level; }
    public int getXP() { return xp; }
    public int getCurrentResource() { return currentResource; }
    public int getMaxResource() { return maxResource; }
    public String getResourceName() { return resourceName; }
    public Bag getBag() {  return bag;}
    public Weapon getEquippedWeapon() {return equippedWeapon;}
    public Equipment getEquippedEquipment() {return equippedEquipment;}
    
    public void setCurrentResource(int amount) {
        currentResource = Math.max(0, Math.min(amount, maxResource));
    }

    public void setMaxResource(int amount) {
        maxResource = amount;
        if (currentResource > maxResource)
            currentResource = maxResource;
    }

    public void setResourceName(String name) {
        this.resourceName = name;
    }
    
    public void setLevel(int level) {
        this.level = level;
    }

    public void setXP(int xp) {
        this.xp = xp;
    }
}
	
