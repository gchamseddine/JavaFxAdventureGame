package adventuretextui.commands.look;

import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.npcs.Creatures;
import oldgame.domain.items.Item;
import oldgame.domain.location.Location;
import oldgame.domain.location.exits.Exit;
import languagesettings.GeneralLanguageSettings;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LookCommandView implements mvc.View {

    private boolean visible = true;

    public void showLocation(Location loc) {
        // Affiche le nom de la salle + sa description.
        if (!visible) return;
        if (loc == null) return;
        System.out.println(GeneralLanguageSettings.format("look.you_are_in", GeneralLanguageSettings.locationName(loc)));
        System.out.println(GeneralLanguageSettings.locationDescription(loc));
    }

    public void showExits(Map<String, Exit> exits) {
        // Affiche les sorties possibles.
        if (!visible) return;
        if (exits == null || exits.isEmpty()) {
            System.out.println(GeneralLanguageSettings.text("look.no_exits"));
            return;
        }
        System.out.print(GeneralLanguageSettings.text("look.exits"));
        Set<String> names = new HashSet<>();
        for (Exit ex : exits.values()) {
            if (ex == null || ex.getDestination() == null) continue;
            String n = ex.getDestination().getName();
            if (n == null) continue;
            names.add(n.trim());
        }
        for (String n : names) System.out.print(n + " ");
        System.out.println();
    }

    public void showItems(Iterable<Item> items) {
        // Affiche les objets presents.
        if (!visible) return;
        if (items == null) {
            System.out.println(GeneralLanguageSettings.text("look.no_items"));
            return;
        }
        boolean any = false;
        for (Item i : items) any = true;
        if (!any) {
            System.out.println(GeneralLanguageSettings.text("look.no_items"));
            return;
        }
        System.out.println(GeneralLanguageSettings.text("look.items"));
        for (Item i : items) System.out.println(" - " + GeneralLanguageSettings.itemName(i) + ": " + GeneralLanguageSettings.itemDescription(i));
    }

    public void showMonsters(Iterable<Monsters> monsters) {
        // Affiche les monstres presents.
        if (!visible) return;
        if (monsters == null) {
            System.out.println(GeneralLanguageSettings.text("look.no_monsters"));
            return;
        }
        boolean any = false;
        for (Monsters m : monsters) any = true;
        if (!any) {
            System.out.println(GeneralLanguageSettings.text("look.no_monsters"));
            return;
        }
        System.out.println(GeneralLanguageSettings.text("look.monsters"));
        for (Monsters m : monsters) System.out.println(" - " + m.getName());
    }

    public void showNPCs(Iterable<Creatures> npcs) {
        // Affiche les PNJ / creatures presentes.
        if (!visible) return;
        if (npcs == null) {
            System.out.println(GeneralLanguageSettings.text("look.no_creatures"));
            return;
        }
        boolean any = false;
        for (Creatures c : npcs) any = true;
        if (!any) {
            System.out.println(GeneralLanguageSettings.text("look.no_creatures"));
            return;
        }
        System.out.println(GeneralLanguageSettings.text("look.creatures"));
        for (Creatures c : npcs) {
            String friendlyTag = c.isFriendly() ? GeneralLanguageSettings.text("look.friendly") : GeneralLanguageSettings.text("look.hostile");
            System.out.println(" - " + c.getName() + " " + friendlyTag + ": " + c.getDescription());
        }
    }

    @Override
    public void hide() {
        // On arrete d'afficher la vue.
        visible = false;
    }

    @Override
    public void show() {
        // On re-affiche la vue.
        visible = true;
    }
}

