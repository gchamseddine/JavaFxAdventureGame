package adventuretextui.combatantsmvc.heroesmvc.heroescontroller;

import adventuretextui.combatantsmvc.combatantscontroller.CombatantController;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;
import domain.items.Item;
import domain.items.equipment.Equipment;
import domain.items.weapons.Weapon;
import domain.location.exits.Exit;
import domain.location.exits.SecretCodeExit;

public class HeroesController extends CombatantController {

    protected final HeroesModel model;
    protected final HeroesView view;

    public HeroesController(HeroesModel model, HeroesView view) {
        // Connect the hero model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public HeroesModel getModel() {
        // Get the hero model.
        return model;
    }

    @Override
    public HeroesView getView() {
        // Get the hero view.
        return view;
    }

    @Override
    public void render() {
        // Print the base combatant line + hero extras.
        view.render(
                model.getName(),
                model.getCurrentHealth(),
                model.getMaxHealth(),
                model.getTotalAttack()
        );
        view.renderHeroExtras(
                model.getTotalAttack(),
                model.getTotalDefense(),
                model.getLevel(),
                model.getXP(),
                model.getResourceName(),
                model.getCurrentResource(),
                model.getMaxResource(),
                model.getLocationName()
        );
    }

    public void renderBag() {
        // Print bag items.
        view.renderBag(model.getBagItems());
    }

    public boolean tryMove(Exit exit) {
        // Try to move to another room.
        boolean ok = model.moveTo(exit);
        if (!ok) view.showMoveFailed();
        return ok;
    }

    public boolean tryUnlock(SecretCodeExit exit, int code) {
        // Try to unlock a code door.
        boolean ok = model.unlockWithCode(exit, code);
        if (!ok) view.showWrongCode();
        return ok;
    }

    public void pickUp(Item item) {
        // Pick up one item.
        model.pickUp(item);
        if (item != null) view.showPickedUp(item.getName());
    }

    public boolean useItem(String name) {
        // Use one item by name.
        boolean ok = model.useItem(name);
        if (!ok) view.showItemNotFound();
        return ok;
    }

    public void heal(int amount) {
        // Heal some HP.
        model.heal(amount);
    }

    public void gainXP(int amount) {
        // Gain XP and maybe level up.
        model.gainXP(amount);
    }

    public void levelUp() {
        // Force a level up.
        model.levelUp();
        view.showLevelUp();
    }

    public void regenerateResource() {
        // Regen some resource.
        model.regenerateResource();
    }

    public void equipWeapon(Weapon weapon) {
        // Equip a weapon.
        model.equipWeapon(weapon);
        if (weapon != null) view.showWeaponEquipped(weapon.getName());
    }

    public void equipEquipment(Equipment equipment) {
        // Equip an armor.
        model.equipEquipment(equipment);
        if (equipment != null) view.showArmorEquipped(equipment.getName());
    }

    public void unequipWeapon() {
        // Remove weapon.
        model.unequipWeapon();
        view.showWeaponRemoved();
    }

    public void unequipEquipment() {
        // Remove armor.
        model.unequipEquipment();
        view.showArmorRemoved();
    }
}

