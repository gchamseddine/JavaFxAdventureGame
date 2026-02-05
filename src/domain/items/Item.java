package domain.items;

import domain.character.combatants.heroes.Heroes;


/**
 * Classe de base abstraite pour tous les objets du jeu.
 * Les attributs sont privés, accessibles via getters (encapsulation).
 */
public abstract class Item {

    private final String name;
    private final String description;

    protected Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName()        { return name; }
    public String getDescription() { return description; }

    /**
     * Effet de l'objet lorsqu'il est utilisé par le héros.
     * Chaque famille d'objets spécialise cette méthode (directement
     * ou via un pattern Template Method).
     */
    public abstract void use(Heroes  hero);
}
