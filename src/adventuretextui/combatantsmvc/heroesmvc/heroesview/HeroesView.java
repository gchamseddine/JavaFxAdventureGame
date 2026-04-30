package adventuretextui.combatantsmvc.heroesmvc.heroesview;

import adventuretextui.combatantsmvc.combatantsview.CombatantView;
import oldgame.domain.items.Item;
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
        // Affiche les infos du heros apres la ligne de base.
        if (!visible) return;

        System.out.println(GeneralLanguageSettings.format("hero.extras", level, totalAttack, totalDefense, xp, locationName));
        System.out.println(GeneralLanguageSettings.format("hero.resource", resourceName, resource, maxResource));
    }

    public void renderBag(List<Item> items) {
        // Affiche les objets du sac.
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
        // Deplacement impossible.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.move_failed"));
    }

    public void showWrongCode() {
        // Mauvais code.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.wrong_code"));
    }

    public void showPickedUp(String itemName) {
        // Objet ramasse.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("hero.picked_up", itemName));
    }

    public void showItemNotFound() {
        // Objet introuvable.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.item_not_found"));
    }

    public void showLevelUp() {
        // Message de level up.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.level_up"));
    }

    public void showWeaponEquipped(String weaponName) {
        // Arme equipee.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("hero.weapon_equipped", weaponName));
    }

    public void showArmorEquipped(String armorName) {
        // Armure equipee.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("hero.armor_equipped", armorName));
    }

    public void showWeaponRemoved() {
        // Arme retiree.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.weapon_removed"));
    }

    public void showArmorRemoved() {
        // Armure retiree.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.armor_removed"));
    }

    public void showAssassinAttack() {
        // Texte d'attaque (assassin).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.assassin_attack"));
    }

    public void showAssassinSpecial() {
        // Texte special (assassin).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.assassin_special"));
    }

    public void showWarriorAttack() {
        // Texte d'attaque (guerrier).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.warrior_attack"));
    }

    public void showWarriorSpecial() {
        // Texte special (guerrier).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.warrior_special"));
    }

    public void showMageAttack() {
        // Texte d'attaque (mage).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.mage_attack"));
    }

    public void showMageSpecial() {
        // Texte special (mage).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("hero.mage_special"));
    }
}

