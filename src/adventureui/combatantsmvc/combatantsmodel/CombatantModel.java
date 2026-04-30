package adventureui.combatantsmvc.combatantsmodel;
import oldgame.domain.character.combatants.Combatants;
import javafx.beans.property.*;
import javafx.scene.image.Image;
import mvc.Model;

public abstract class CombatantModel implements Model {

    protected final Combatants domain;

    //bindings
    private final StringProperty nameProperty = new SimpleStringProperty();
    private final ObjectProperty<Image> imageProperty = new SimpleObjectProperty<>();


    private final IntegerProperty hpProperty = new SimpleIntegerProperty();
    private final IntegerProperty maxHpProperty = new SimpleIntegerProperty();
    private final IntegerProperty baseAttackProperty = new SimpleIntegerProperty();
    private final BooleanProperty specialReadyProperty = new SimpleBooleanProperty();

    public CombatantModel(Combatants domain) {
        this.domain = domain;
        syncFromDomain();
    }

    @Override
    public void run() {
        // empty
    }

    public abstract void attack(CombatantModel target);
    public abstract void specialAction();
    
    // methode to synchro values from domaine 

    public final void syncFromDomain() {

         nameProperty.set(domain.getName());
        hpProperty.set(domain.getCurrentHealth());
        maxHpProperty.set(domain.getMaxHealth());
        baseAttackProperty.set(domain.getBaseAttack());
        specialReadyProperty.set(domain.isSpecialReady());
    }

    // Methodes that needs to be redefined in the domaine they use console output

    public void dealDamage(CombatantModel target, int damage) {
        if (target == null) return;
        if (!target.isAlive()) return;
        target.takeDamage(damage);
    }

    public void takeDamage(int amount) {
        if (amount <= 0) return;
        domain.setCurrentHealth(domain.getCurrentHealth() - amount);
        syncFromDomain();
    }


    public boolean isAlive() {
        return domain.isAlive();
    }

    public int getCurrentHealth() { return domain.getCurrentHealth(); }
    public int getMaxHealth() { return domain.getMaxHealth(); }
    public int getBaseAttack() { return domain.getBaseAttack(); }

    public void setCurrentHealth(int hp) {
        domain.setCurrentHealth(hp);
        syncFromDomain();
    }

    public void setMaxHealth(int max) {
        domain.setMaxHealth(max);
        syncFromDomain();
    }

    public void setBaseAttack(int atk) {
        domain.setBaseAttack(atk);
        syncFromDomain();
    }

    public boolean isSpecialReady() {
        return domain.isSpecialReady();
    }

    public void setSpecialReady(boolean ready) {
        domain.setSpecialReady(ready);
        syncFromDomain();
    }

    public Combatants domainCombatant() {
        return domain;
    }

    //properties for Views

     public StringProperty nameProperty() { return nameProperty; }        

    public ObjectProperty<Image> imageProperty() { return imageProperty; } 
    public Image getImage() { return imageProperty.get(); }              
    public void setImage(Image image) { imageProperty.set(image); } 

    public IntegerProperty hpProperty() { return hpProperty; }
    public IntegerProperty maxHpProperty() { return maxHpProperty; }
    public IntegerProperty baseAttackProperty() { return baseAttackProperty; }
    public BooleanProperty specialReadyProperty() { return specialReadyProperty; }

}