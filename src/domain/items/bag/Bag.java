
package domain.items.bag;

import domain.character.combatants.heroes.Heroes;
import domain.items.Item;

import java.util.ArrayList;
import java.util.List;

/**
 * Sac contenant d'autres objets.
 */
public class Bag extends Item {

    private final List<Item> items = new ArrayList<>();

    public Bag(String name, String description) {
        super(name, description);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public Item findByName(String name) {
        return items.stream()
                .filter(i -> i.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void listItems() {
        if (items.isEmpty()) {
            System.out.println("Le sac est vide.");
        } else {
            System.out.println("Contenu du sac " + getName() + " :");
            for (Item i : items) {
                System.out.println(" - " + i.getName());
            }
        }
    }

    @Override
    public void use(Heroes hero) {
        System.out.println(hero.getName() + " ouvre le sac " + getName() + ".");
        listItems();
    }
}
