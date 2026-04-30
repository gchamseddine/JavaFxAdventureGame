package oldgame.persistence;

import java.util.List;

import oldgame.domain.location.Location;

public class HelperFunctions {
	
	// Parse une chaine du format current/max en tableau d'entiers Exemple : 45/120 en [45, 120]
	
	//on peut pas les instaciers ces fonctions sont independant de  tous= attribut il lisent juste le contenue on utilise pas "this" 
	    public static int[] parseCurrentAndMax(String s) {

	        // Verifie si la chaine est invalide
	        if (s == null || !s.contains("/")) {
	            return new int[]{100, 100};  // Valeurs par défaut
	        } 
	        else {
	            // Separe la chaine au niveau du /
	            String[] parts = s.split("/");

	            // Nettoie les espaces et convertit en entiers
	            int current = Integer.parseInt(parts[0].trim());
	            int max = Integer.parseInt(parts[1].trim());

	            // Retourne les deux valeurs sous forme de tableau
	            return new int[]{current, max};
	        }
    }

    // helper pour trouver une location par nom donee dans une liste de locations qui va etre dfans le gameengine 
    public static Location findLocationByName(List<Location> locations, String name) {
        return locations.stream()
                .filter(l -> l.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}

