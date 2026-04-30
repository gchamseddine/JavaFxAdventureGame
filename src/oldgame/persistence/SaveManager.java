package oldgame.persistence;
import java.io.*;
import java.util.List;
import oldgame.domain.character.combatants.heroes.Heroes;
import oldgame.domain.items.Item;
import oldgame.domain.location.Location;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.application.GameEngine;
import oldgame.persistence.HelperFunctions;
	public class SaveManager {
		
		private static final String SAVE_FILE = "savegame.txt";
		
		public static void save(GameEngine engine) {
		        try (Writer writer = new BufferedWriter(new FileWriter(SAVE_FILE))) {

		            // les infos liees a l' hero
		        	Heroes hero = engine.getPlayer();
		        	
		            writer.write("# HERO \n");
		            
		            writer.write(hero.getName() + "\n");
		            writer.write(hero.getLevel() + "\n");
		            writer.write(hero.getXP() + "\n");
		            writer.write(hero.getCurrentHealth() + "/" + hero.getMaxHealth() + "\n");
		            writer.write(hero.getResourceName() + ":" + hero.getCurrentResource() + "/" + hero.getMaxResource() + "\n");
		            writer.write(hero.getstartingRoom().getName() + "\n");

		            // infos liee a la bag du hero
		            writer.write("\n# INVENTORY \n");
		            
		            List<Item> items = hero.getBag().getItems();
		            if (items.isEmpty()) {
		                writer.write("(empty)\n");
		            } else {
		                for (Item item : items) {
		                    writer.write(item.getName() + "\n");
		                }
		            }

		            // les equipement du hero
		            writer.write("\n# EQUIPPED \n");
		            
		            if (hero.getEquippedWeapon() != null) {
		                writer.write("Weapon: " + hero.getEquippedWeapon().getName() + "\n");
		            } else {
		                writer.write("Weapon: none\n");
		            }

		            if (hero.getEquippedEquipment() != null) {
		                writer.write("Armor: " + hero.getEquippedEquipment().getName() + "\n");
		            } else {
		                writer.write("Armor: none\n");
		            }

		            // sauvegarde des location  comme on a plusieurs location la liste des location d un jeu est dans le gameengine 
		            writer.write("\n# LOCATIONS\n");
		            for (Location loc : engine.getAllLocations()) {
		                writer.write("[" + loc.getName() + "] " + loc.getDesc() + "\n");

		                // sauveguardes des items dans chaque location
		                if (loc.getObjects().isEmpty()) {
		                    writer.write("Items: (none)\n");
		                } else {
		                    writer.write("Items: ");
		                    for (Item i : loc.getObjects()) {
		                        writer.write(i.getName() + ", ");
		                    }
		                    writer.write("\n");
		                }

		                // Save monsters chaque  liste de monstre par location 
		                if (loc.getMonsters().isEmpty()) {
		                    writer.write("Monsters: (none)\n");
		                } else {
		                    for (Monsters m : loc.getMonsters()) {
		                        writer.write("Monster: " + m.getName() + " " +
		                                     m.getCurrentHealth() + "/" + m.getMaxHealth() + "\n");
		                    }
		                 //pas besoin de sauvegarder les npcs les creautures
		                }
		                	
		                writer.write("\n");
		            }



		            writer.write("\n# END \n");
		            System.out.println(" Game saved successfully!");

		        } catch (IOException e) {
		            System.err.println(" Error saving game: " + e.getMessage());
		        }
		    }
		//trim c est pour enlever les espaces et les tabulations 
		public class LoadManager {

		    private static final String SAVE_FILE = "savegame.txt";

		    public static void load(GameEngine engine) {
		        File file = new File(SAVE_FILE);
		        if (!file.exists()) {
		            System.out.println(" No saved game found.");
		            return;
		        }

		        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
		            Heroes hero = engine.getPlayer();
		            String line;
		            Location currentLocation = null;

		            while ((line = reader.readLine()) != null) {
		                line = line.trim();

		                // Hero data
		                String name = reader.readLine();
		                //ici on fait pas de set au nom parceque le nom est final on peut pas le changer 
		                
		                
		                // Level
		                hero.setLevel(Integer.parseInt(reader.readLine()));

		                // XP
		                hero.setXP(Integer.parseInt(reader.readLine()));

		                //Health
		                int[] health = HelperFunctions.parseCurrentAndMax(reader.readLine());
		                hero.setCurrentHealth(health[0]);
		                hero.setMaxHealth(health[1]);


		                // Resource
		                String resourceLine = reader.readLine();
		                String[] parts = resourceLine.split(":");
		                hero.setResourceName(parts[0]);
		                int[] resource = HelperFunctions.parseCurrentAndMax(parts[1]);
		                hero.setCurrentResource(resource[0]);
		                hero.setMaxResource(resource[1]);

		                // Starting room
		                String roomName = reader.readLine();
		                Location start = HelperFunctions.findLocationByName(engine.getAllLocations(), roomName);
		                if (start != null) {
		                    hero.setStartingRoom(start);
		                }

		                System.out.println(" Hero loaded successfully: " + hero.getName());
		                break;
		            }
		        }
		      catch (IOException e) {
	            System.err.println(" Erreur de chargement : " + e.getMessage());
		      }    
		                

		        
		    }
		}
	}
		  	
		


