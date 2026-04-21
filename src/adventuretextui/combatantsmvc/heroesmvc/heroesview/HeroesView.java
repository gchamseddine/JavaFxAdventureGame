package adventuretextui.combatantsmvc.heroesmvc.heroesview;

import adventuretextui.combatantsmvc.combatantsview.CombatantView;
import domain.items.Item;

import java.util.List;

public class HeroesView extends CombatantView {

    public void renderHeroExtras(
            int totalAttack,
            int totalDefense,
            int level,
            int xp,
            String resourceName,
            int resource,
            int maxResource,
            String locationName
    ) {
        // Print hero info after the base line.
        if (!visible) return;

        System.out.printf("Lvl %d | ATK %d | DEF %d | XP %d | Room: %s%n",
                level, totalAttack, totalDefense, xp, locationName);
        System.out.printf("%s %d/%d%n",
                resourceName, resource, maxResource);
    }

    public void renderBag(List<Item> items) {
        // Print bag items.
        if (!visible) return;
        if (items == null || items.isEmpty()) {
            System.out.println("Bag: empty");
            return;
        }
        System.out.println("Bag:");
        for (Item i : items) {
            if (i != null) System.out.println("- " + i.getName());
        }
    }

    public void showMoveFailed() {
        // Move failed.
        if (!visible) return;
        System.out.println("Move failed.");
    }

    public void showWrongCode() {
        // Wrong code.
        if (!visible) return;
        System.out.println("Wrong code.");
    }

    public void showPickedUp(String itemName) {
        // Item picked up.
        if (!visible) return;
        System.out.printf("Picked up: %s%n", itemName);
    }

    public void showItemNotFound() {
        // Item not found.
        if (!visible) return;
        System.out.println("Item not found.");
    }

    public void showLevelUp() {
        // Level up message.
        if (!visible) return;
        System.out.println("Level up!");
    }

    public void showWeaponEquipped(String weaponName) {
        // Weapon equipped.
        if (!visible) return;
        System.out.printf("Weapon equipped: %s%n", weaponName);
    }

    public void showArmorEquipped(String armorName) {
        // Armor equipped.
        if (!visible) return;
        System.out.printf("Armor equipped: %s%n", armorName);
    }

    public void showWeaponRemoved() {
        // Weapon removed.
        if (!visible) return;
        System.out.println("Weapon removed.");
    }

    public void showArmorRemoved() {
        // Armor removed.
        if (!visible) return;
        System.out.println("Armor removed.");
    }

    public void showAssassinAttack() {
        // Assassin attack text.
        if (!visible) return;
        System.out.println("You strike fast.");
    }

    public void showAssassinSpecial() {
        // Assassin special text.
        if (!visible) return;
        System.out.println("You hide in the shadows...");
    }

    public void showWarriorAttack() {
        // Warrior attack text.
        if (!visible) return;
        System.out.println("You swing your weapon hard.");
    }

    public void showWarriorSpecial() {
        // Warrior special text.
        if (!visible) return;
        System.out.println("You shout a war cry!");
    }

    public void showMageAttack() {
        // Mage attack text.
        if (!visible) return;
        System.out.println("You cast a spell.");
    }

    public void showMageSpecial() {
        // Mage special text.
        if (!visible) return;
        System.out.println("You focus your magic...");
    }
}

