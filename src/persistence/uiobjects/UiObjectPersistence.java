package persistence.uiobjects;

import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.location.Location;
import locationMVC.model.LocationModel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class UiObjectPersistence {

    private UiObjectPersistence() {
        // Classe utilitaire.
    }

    public static boolean save(String fileName, Heroes hero, List<Location> allLocations) {
        return save(fileName, hero, allLocations, -1, -1);
    }

    public static boolean save(String fileName, Heroes hero, List<Location> allLocations, int playerRow, int playerCol) {
        // Sauvegarde dans un fichier .dat.
        if (fileName == null || fileName.isBlank()) return false;
        if (hero == null) return false;
        if (allLocations == null) return false;

        SaveGame save = new SaveGame();
        save.hero = ObjectSaveSupport.buildHeroState(hero);
        save.hero.playerRow = playerRow;
        save.hero.playerCol = playerCol;
        save.locations = ObjectSaveSupport.buildLocationStates(allLocations);
        save.locationPlacementSeeds = LocationModel.snapshotPlacementSeeds(allLocations);

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(save);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static SaveGame load(String fileName) {
        // Charge un fichier de sauvegarde.
        if (fileName == null || fileName.isBlank()) return null;
        File file = new File(fileName);
        if (!file.exists()) return null;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = in.readObject();
            if (!(obj instanceof SaveGame)) return null;
            return (SaveGame) obj;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Load failed for " + file.getAbsolutePath(), e);
        }
    }
}

