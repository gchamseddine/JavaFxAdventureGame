package adventuretextui.commands.look;

import domain.character.combatants.monsters.Monsters;
import domain.character.npcs.Creatures;
import domain.items.Item;
import domain.location.Location;
import domain.location.exits.Exit;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LookCommandView implements mvc.View {

    private boolean visible = true;

    public void showLocation(Location loc) {
        // Print room name and description.
        if (!visible) return;
        if (loc == null) return;
        System.out.println("you are in: " + loc.getName());
        System.out.println(loc.getDesc());
    }

    public void showExits(Map<String, Exit> exits) {
        // Print exits.
        if (!visible) return;
        if (exits == null || exits.isEmpty()) {
            System.out.println("No visible exits.");
            return;
        }
        System.out.print("Exits: ");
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
        // Print items.
        if (!visible) return;
        if (items == null) {
            System.out.println("No items here.");
            return;
        }
        boolean any = false;
        for (Item i : items) any = true;
        if (!any) {
            System.out.println("No items here.");
            return;
        }
        System.out.println("Items:");
        for (Item i : items) System.out.println(" - " + i.getName() + ": " + i.getDescription());
    }

    public void showMonsters(Iterable<Monsters> monsters) {
        // Print monsters.
        if (!visible) return;
        if (monsters == null) {
            System.out.println("No Monsters around.");
            return;
        }
        boolean any = false;
        for (Monsters m : monsters) any = true;
        if (!any) {
            System.out.println("No Monsters around.");
            return;
        }
        System.out.println("Monsters:");
        for (Monsters m : monsters) System.out.println(" - " + m.getName());
    }

    public void showNPCs(Iterable<Creatures> npcs) {
        // Print npcs.
        if (!visible) return;
        if (npcs == null) {
            System.out.println("No creatures around.");
            return;
        }
        boolean any = false;
        for (Creatures c : npcs) any = true;
        if (!any) {
            System.out.println("No creatures around.");
            return;
        }
        System.out.println("You see the following creatures:");
        for (Creatures c : npcs) {
            String friendlyTag = c.isFriendly() ? "(friendly)" : "(hostile)";
            System.out.println(" - " + c.getName() + " " + friendlyTag + ": " + c.getDescription());
        }
    }

    @Override
    public void hide() {
        // Stop showing this view.
        visible = false;
    }

    @Override
    public void show() {
        // Start showing this view.
        visible = true;
    }
}

