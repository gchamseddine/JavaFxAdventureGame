package adventuretextui.combatantsmvc.heroesmvc.heroescontroller;

import adventuretextui.combatantsmvc.combatantscontroller.CombatantController;
import adventuretextui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventuretextui.combatantsmvc.heroesmvc.heroesview.HeroesView;
import oldgame.domain.items.Item;
import oldgame.domain.items.equipment.Equipment;
import oldgame.domain.items.weapons.Weapon;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.location.exits.SecretCodeExit;

public class HeroesController extends CombatantController {

    protected final HeroesModel model;
    protected final HeroesView view;

    public HeroesController(HeroesModel model, HeroesView view) {
        // Lie le modele et la vue du heros.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public HeroesModel getModel() {
        // Recupere le modele.
        return model;
    }

    @Override
    public HeroesView getView() {
        // Recupere la vue.
        return view;
    }

    @Override
    public void render() {
        // Affiche la ligne de base + infos du heros.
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
        // Affiche le contenu du sac.
        view.renderBag(model.getBagItems());
    }

    public boolean tryMove(Exit exit) {
        // Essaie d'aller dans une autre salle.
        boolean ok = model.moveTo(exit);
        if (!ok) view.showMoveFailed();
        return ok;
    }

    public boolean tryUnlock(SecretCodeExit exit, int code) {
        // Essaie d'ouvrir une porte a code.
        boolean ok = model.unlockWithCode(exit, code);
        if (!ok) view.showWrongCode();
        return ok;
    }

    public void pickUp(Item item) {
        // Ramasse un objet.
        model.pickUp(item);
        if (item != null) view.showPickedUp(item.getName());
    }

    public boolean useItem(String name) {
        // Utilise un objet par nom.
        boolean ok = model.useItem(name);
        if (!ok) view.showItemNotFound();
        return ok;
    }

    public void heal(int amount) {
        // Soigne un peu de PV.
        model.heal(amount);
    }

    public void gainXP(int amount) {
        // Gagne de l'XP et monte peut-etre de niveau.
        model.gainXP(amount);
    }

    public void levelUp() {
        // Force un level up.
        model.levelUp();
        view.showLevelUp();
    }

    public void regenerateResource() {
        // Regen un peu de ressource.
        model.regenerateResource();
    }

    public void equipWeapon(Weapon weapon) {
        // Equipe une arme.
        model.equipWeapon(weapon);
        if (weapon != null) view.showWeaponEquipped(weapon.getName());
    }

    public void equipEquipment(Equipment equipment) {
        // Equipe une armure.
        model.equipEquipment(equipment);
        if (equipment != null) view.showArmorEquipped(equipment.getName());
    }

    public void unequipWeapon() {
        // Retire l'arme.
        model.unequipWeapon();
        view.showWeaponRemoved();
    }

    public void unequipEquipment() {
        // Retire l'armure.
        model.unequipEquipment();
        view.showArmorRemoved();
    }
}

