package adventuretextui.combatantsmvc.heroesmvc.heroesview;

import adventuretextui.combatantsmvc.combatantsview.CombatantView;
import domain.items.Item;
import languagesettings.GeneralLanguageSettings;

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

        System.out.println(GeneralLanguageSettings.format("hero.extras", level, totalAttack, totalDefense, xp, locationName));
        System.out.println(GeneralLanguageSettings.format("hero.resource", resourceName, resource, maxResource));
    }

    public void renderBag(List<Item> items) {
        // Print bag items.
        if (!visible) return;
        if (items == null || items.isEmpty()) {
            System.out.println(GeneralLanguageSettings.text("bag.empty"));
            return;
        }
        System.out.println(GeneralLanguageSettings.text("bag.header"));
        for (Item i : items) {
            if (i != null) System.out.println("- " + GeneralLanguageSettings.itemName(i));
        }
    }

    public void showMoveFailed() {
        // Move failed.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.move_failed"));
    }

    public void showWrongCode() {
        // Wrong code.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.wrong_code"));
    }

    public void showPickedUp(String itemName) {
        // Item picked up.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("hero.picked_up", itemName));
    }

    public void showItemNotFound() {
        // Item not found.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.item_not_found"));
    }

    public void showLevelUp() {
        // Level up message.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.level_up"));
    }

    public void showWeaponEquipped(String weaponName) {
        // Weapon equipped.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("hero.weapon_equipped", weaponName));
    }

    public void showArmorEquipped(String armorName) {
        // Armor equipped.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("hero.armor_equipped", armorName));
    }

    public void showWeaponRemoved() {
        // Weapon removed.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.weapon_removed"));
    }

    public void showArmorRemoved() {
        // Armor removed.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.armor_removed"));
    }

    public void showAssassinAttack() {
        // Assassin attack text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.assassin_attack"));
    }

    public void showAssassinSpecial() {
        // Assassin special text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.assassin_special"));
    }

    public void showWarriorAttack() {
        // Warrior attack text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.warrior_attack"));
    }

    public void showWarriorSpecial() {
        // Warrior special text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.warrior_special"));
    }

    public void showMageAttack() {
        // Mage attack text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.mage_attack"));
    }

    public void showMageSpecial() {
        // Mage special text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.mage_special"));
    }
}

