    package adventureui.combatantsmvc.heroesmvc.heroesmodel;

    import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
    import oldgame.domain.character.combatants.heroes.Heroes;
    import oldgame.domain.items.Item;
    import oldgame.domain.items.bag.Bag;
    import oldgame.domain.items.equipment.Equipment;
    import oldgame.domain.items.weapons.Weapon;
    import oldgame.domain.location.Location;
    import oldgame.domain.location.exits.Exit;
    import javafx.beans.property.IntegerProperty;
    import javafx.beans.property.SimpleIntegerProperty;
    import javafx.beans.property.SimpleStringProperty;
    import javafx.beans.property.StringProperty;


    public abstract class HeroesModel extends CombatantModel {

        protected final Heroes hero;

        // properties

        private final IntegerProperty levelProperty = new SimpleIntegerProperty();
        private final IntegerProperty xpProperty = new SimpleIntegerProperty();

        private final IntegerProperty resourceProperty = new SimpleIntegerProperty();
        private final IntegerProperty maxResourceProperty = new SimpleIntegerProperty();
        private final StringProperty resourceNameProperty = new SimpleStringProperty();

        private final IntegerProperty totalAttackProperty = new SimpleIntegerProperty();
        private final IntegerProperty totalDefenseProperty = new SimpleIntegerProperty();

        private final StringProperty locationProperty = new SimpleStringProperty("None");


        public HeroesModel(Heroes hero) {
            super(hero);
            this.hero = hero;
            syncHeroProps();
        }

        public final void syncHeroProps() {

            levelProperty.set(hero.getLevel());
            xpProperty.set(hero.getXP());

            resourceProperty.set(hero.getCurrentResource());
            maxResourceProperty.set(hero.getMaxResource());
            resourceNameProperty.set(hero.getResourceName());

            totalAttackProperty.set(hero.getTotalAttack());
            totalDefenseProperty.set(hero.getTotalDefense());

            Location room = hero.getstartingRoom();
            locationProperty.set(room == null ? "None" : room.getName());
        }

        // ---------- domain delegation with sync ----------

        public Location getCurrentLocation() { //this should be in the characters but for now we leave it here 
            return hero.getstartingRoom();
        }

        public Heroes getHero() {
            return hero;
        }

       public boolean moveTo(Exit exit) {
            if (exit == null || hero.getstartingRoom() == null) {
                return false;
            }

            exit.unlock();
            if (!exit.open()) {
                return false;
            }

            hero.setStartingRoom(exit.getDestination());
            syncFromDomain();
            syncHeroProps();
            return true;
        }


        public void pickUp(Item item) {
            if (item == null) return;
            hero.getBag().addItem(item);
            syncFromDomain();
            syncHeroProps();
        }

        public void useItem(String itemName) {
            if (itemName == null || itemName.isBlank()) return;

            Item item = hero.getBag().findByName(itemName);
            if (item == null) return;

            item.use(hero);
            syncFromDomain();
            syncHeroProps();
        }


        public void gainXP(int gained) {
        if (gained <= 0) return;

        hero.setXP(hero.getXP() + gained);

        if (hero.getXP() >= xpToNextLevel()) {
            levelUp();
        }

        syncFromDomain();
        syncHeroProps();
    }


    public void heal(int amount) {
        if (amount <= 0) return;

        hero.setCurrentHealth(hero.getCurrentHealth() + amount);

        syncFromDomain();
        syncHeroProps();
    }

        public int xpToNextLevel() {
            return hero.xpToNextLevel();
        }

        public void levelUp() {
            hero.setLevel(hero.getLevel() + 1);
            hero.setXP(0);
            hero.setMaxHealth(hero.getMaxHealth() + 10);
            hero.setBaseAttack(hero.getBaseAttack() + 2);
            hero.setMaxResource(hero.getMaxResource() + 10);
            hero.setCurrentResource(hero.getMaxResource());
            hero.setCurrentHealth(hero.getMaxHealth());

            syncFromDomain();
            syncHeroProps();
        }

        public void equipWeapon(Weapon weapon) {
            if (weapon == null) return;
            hero.equipWeapon(weapon);
            syncHeroProps();
        }

        public void equipEquipment(Equipment equipment) {
            if (equipment == null) return;
            hero.equipEquipment(equipment);
            syncHeroProps();
        }

        public void unequipWeapon() {
            hero.unequipWeapon();
            syncHeroProps();
        }

        public void unequipEquipment() {
            hero.unequipEquipment();
            syncHeroProps();
        }

        
        @Override
        public void takeDamage(int amount) {
            if (amount <= 0) return;

            int reduced = Math.max(0, amount - hero.getTotalDefense());
            hero.setCurrentHealth(hero.getCurrentHealth() - reduced);

            syncFromDomain();
            syncHeroProps();
        }

        public void regenerateResource() {
            recoverResource(getRegenRate());
            syncHeroProps();
        }

        // ---------- getters ----------

        public int getLevel() {
            return hero.getLevel();
        }

        public int getXP() {
            return hero.getXP();
        }

        public int getCurrentResource() {
            return hero.getCurrentResource();
        }

        public int getMaxResource() {
            return hero.getMaxResource();
        }

        public String getResourceName() {
            return hero.getResourceName();
        }

        public Bag getBag() {
            return hero.getBag();
        }

        public Weapon getEquippedWeapon() {
            return hero.getEquippedWeapon();
        }

        public Equipment getEquippedEquipment() {
            return hero.getEquippedEquipment();
        }

        public int getTotalAttack() {
            return hero.getTotalAttack();
        }

        public int getTotalDefense() {
            return hero.getTotalDefense();
        }

        // ---------- setters ----------

        public void setCurrentResource(int amount) {
            hero.setCurrentResource(amount);
            syncHeroProps();
        }

        public void setMaxResource(int amount) {
            hero.setMaxResource(amount);
            syncHeroProps();
        }

        public void setResourceName(String name) {
            hero.setResourceName(name);
            syncHeroProps();
        }

        public void setLevel(int level) {
            hero.setLevel(level);
            syncHeroProps();
        }

        public void setXP(int xp) {
            hero.setXP(xp);
            syncHeroProps();
        }

        // ---------- abstract hero-specific behavior ----------

        public abstract boolean spendResource(int amount);
        public abstract void recoverResource(int amount);
        public abstract int getRegenRate();

        // ---------- properties ----------


        public IntegerProperty levelProperty() {
            return levelProperty;
        }

        public IntegerProperty xpProperty() {
            return xpProperty;
        }

        public IntegerProperty resourceProperty() {
            return resourceProperty;
        }

        public IntegerProperty maxResourceProperty() {
            return maxResourceProperty;
        }

        public StringProperty resourceNameProperty() {
            return resourceNameProperty;
        }

        public IntegerProperty totalAttackProperty() {
            return totalAttackProperty;
        }

        public IntegerProperty totalDefenseProperty() {
            return totalDefenseProperty;
        }

        public StringProperty locationProperty() {
            return locationProperty;
        }


    }