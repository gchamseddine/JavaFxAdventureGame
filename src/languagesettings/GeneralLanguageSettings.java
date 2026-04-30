package languagesettings;

import oldgame.domain.items.Item;
import oldgame.domain.location.Location;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public final class GeneralLanguageSettings {

    private static final ObjectProperty<AppLanguage> current =
        new SimpleObjectProperty<>(AppLanguage.EN);

    private static final Map<String, String> EN = new HashMap<>();
    private static final Map<String, String> FR = new HashMap<>();

    static {
        // ---------- Commande lang ----------
        EN.put("lang.title", "Choose a language:");
        EN.put("lang.hint", "Type: lang <number> or lang <en|fr>");
        EN.put("lang.changed", "Language changed to: %s");
        EN.put("authors.content", "Adventure Game\nAuthors :\n\nABRINY Charbel\nABOU Pierre\nCHAMSEDDINE Ghadi");

        FR.put("lang.title", "Choisissez une langue :");
        FR.put("lang.hint", "Tapez : lang <numéro> ou lang <en|fr>");
        FR.put("lang.changed", "Langue changée : %s");
        FR.put("authors.content", "Jeu d'aventure\nAuteurs :\n\nABRINY Charbel\nABOU Pierre\nCHAMSEDDINE Ghadi");

        // ---------- Commun / moteur ----------
        EN.put("engine.welcome", "Welcome to the Adventure Jungle Game!");
        EN.put("engine.help_hint", "Type 'help' to see available commands.");
        EN.put("engine.new_session", "New game session.");
        EN.put("engine.choose_hero", "Choose your hero type:");
        EN.put("engine.hero_choice_1", "1) Warrior");
        EN.put("engine.hero_choice_2", "2) Mage");
        EN.put("engine.hero_choice_3", "3) Assassin");
        EN.put("engine.invalid_hero_choice", "Invalid choice. Default hero: Warrior.");
        EN.put("engine.starting_in", "Starting in: %s");
        EN.put("engine.good_luck", "Good luck, %s!");
        EN.put("engine.quit_saved", "Game saved to: %s");
        EN.put("engine.quit_save_failed", "Could not save game to: %s");

        FR.put("engine.welcome", "Bienvenue dans le jeu d'aventure (Jungle) !");
        FR.put("engine.help_hint", "Tapez 'help' pour voir les commandes disponibles.");
        FR.put("engine.new_session", "Nouvelle session de jeu.");
        FR.put("engine.choose_hero", "Choisissez votre type de héros :");
        FR.put("engine.hero_choice_1", "1) Guerrier");
        FR.put("engine.hero_choice_2", "2) Mage");
        FR.put("engine.hero_choice_3", "3) Assassin");
        FR.put("engine.invalid_hero_choice", "Choix invalide. Héros par défaut : Guerrier.");
        FR.put("engine.starting_in", "Départ dans : %s");
        FR.put("engine.good_luck", "Bonne chance, %s !");
        FR.put("engine.quit_saved", "Partie sauvegardée : %s");
        FR.put("engine.quit_save_failed", "Impossible de sauvegarder : %s");

        // ---------- Gestionnaire de commandes ----------
        EN.put("cmd.unknown", "Unknown command.");
        FR.put("cmd.unknown", "Commande inconnue.");

        // ---------- Help (aide) ----------
        EN.put("help.available", "Available commands:");
        FR.put("help.available", "Commandes disponibles :");

        // ---------- Language ----------
        EN.put("lang.choose", "Language:");
        FR.put("lang.choose", "Langue :");

        // ---------- Go (deplacement) ----------
        EN.put("go.where", "Go where?");
        EN.put("go.no_room", "No room.");
        EN.put("go.no_exit", "No exit %s.");
        EN.put("go.need_code", "This door needs a secret code. Enter code: ");
        EN.put("go.bad_code", "Code must be a number.");
        EN.put("go.moved", "Moved to: %s");

        FR.put("go.where", "Aller où ?");
        FR.put("go.no_room", "Aucun lieu.");
        FR.put("go.no_exit", "Aucune sortie %s.");
        FR.put("go.need_code", "Cette porte a besoin d'un code secret. Entrez le code : ");
        FR.put("go.bad_code", "Le code doit être un nombre.");
        FR.put("go.moved", "Déplacé vers : %s");

        // ---------- Attack (combat) ----------
        EN.put("attack.who", "Attack who?");
        EN.put("attack.no_monster", "There is no such monster here!");
        EN.put("attack.combat_start", "Combat begins between %s and %s!");
        EN.put("attack.new_round", "New Round");
        EN.put("attack.status", "Status:");
        EN.put("attack.monster_defeated", "%s has been defeated!");
        EN.put("attack.hero_defeated", "%s has been slain...");

        FR.put("attack.who", "Attaquer qui ?");
        FR.put("attack.no_monster", "Il n'y a pas ce monstre ici !");
        FR.put("attack.combat_start", "Le combat commence entre %s et %s !");
        FR.put("attack.new_round", "Nouveau tour");
        FR.put("attack.status", "Statut :");
        FR.put("attack.monster_defeated", "%s a été vaincu !");
        FR.put("attack.hero_defeated", "%s a été tué...");

        EN.put("attack.hero_dead", "You are dead...");
        FR.put("attack.hero_dead", "Vous êtes mort...");

        // ---------- Take / Use (prendre / utiliser) ----------
        EN.put("take.what", "Take what?");
        EN.put("take.no_item", "There is no such item here.");
        EN.put("take.taken", "Taken: %s");
        EN.put("use.what", "Use what?");
        EN.put("use.no_item", "You don’t have that item.");
        EN.put("use.used", "Used: %s");
        EN.put("use.equipped", "Equipped : %s");

        FR.put("take.what", "Prendre quoi ?");
        FR.put("take.no_item", "Il n'y a pas cet objet ici.");
        FR.put("take.taken", "Pris : %s");
        FR.put("use.what", "Utiliser quoi ?");
        FR.put("use.no_item", "Vous n'avez pas cet objet.");
        FR.put("use.used", "Utilisé : %s");
        FR.put("use.equipped", "Equipé : %s");

        EN.put("take.no_item_here", "There is no item on this tile.");
        FR.put("take.no_item_here", "Il n'y a aucun objet sur cette case.");


        // ---------- Talk (parler) ----------
        EN.put("talk.to_whom", "Talk to whom?");
        EN.put("talk.no_one", "There is no one named %s here.");
        FR.put("talk.to_whom", "Parler à qui ?");
        FR.put("talk.no_one", "Il n'y a personne nommé %s ici.");

        // ---------- Look (regarder) ----------
        EN.put("look.you_are_in", "You are in: %s");
        EN.put("look.no_exits", "No visible exits.");
        EN.put("look.exits", "Exits: ");
        EN.put("look.no_items", "No items here.");
        EN.put("look.items", "Items:");
        EN.put("look.no_monsters", "No monsters around.");
        EN.put("look.monsters", "Monsters:");
        EN.put("look.no_creatures", "No creatures around.");
        EN.put("look.creatures", "You see the following creatures:");
        EN.put("look.friendly", "(friendly)");
        EN.put("look.hostile", "(hostile)");

        FR.put("look.you_are_in", "Vous êtes dans : %s");
        FR.put("look.no_exits", "Aucune sortie visible.");
        FR.put("look.exits", "Sorties : ");
        FR.put("look.no_items", "Aucun objet ici.");
        FR.put("look.items", "Objets :");
        FR.put("look.no_monsters", "Aucun monstre aux alentours.");
        FR.put("look.monsters", "Monstres :");
        FR.put("look.no_creatures", "Aucune créature aux alentours.");
        FR.put("look.creatures", "Vous voyez les créatures suivantes :");
        FR.put("look.friendly", "(amical)");
        FR.put("look.hostile", "(hostile)");

        // ---------- Status / Bag (etat / sac) ----------
        EN.put("status.header", "Status:");
        EN.put("bag.header", "Bag:");
        EN.put("bag.empty", "Bag: empty");
        FR.put("status.header", "Statut :");
        FR.put("bag.header", "Sac :");
        FR.put("bag.empty", "Sac : vide");

        // ---------- Quit / Restart (quitter / recommencer) ----------
        EN.put("quit.bye", "Thanks for playing! See you next time.");
        FR.put("quit.bye", "Merci d'avoir joué ! À la prochaine.");

        EN.put("quit.title", "Quit Game");
        FR.put("quit.title", "Quitter le jeu");

        EN.put("quit.header", "You are about to quit the game.");
        FR.put("quit.header", "Vous êtes sur le point de quitter le jeu.");

        EN.put("quit.confirm", "Are you sure you want to exit?");
        FR.put("quit.confirm", "Voulez-vous vraiment quitter ?");

        EN.put("restart.restarting", "Restarting the game...");
        FR.put("restart.restarting", "Redémarrage du jeu...");

        EN.put("restart.missing_state", "Missing game state.");
        FR.put("restart.missing_state", "État du jeu manquant.");

        EN.put("restart.hint", "Logs are printed in the console.");
        FR.put("restart.hint", "Les messages sont affichés dans la console.");

        EN.put("restart.done", "Game restarted.");
        FR.put("restart.done", "Jeu redémarré.");

        EN.put("restart.failed", "Restart failed: %s");
        FR.put("restart.failed", "Échec du redémarrage : %s");

        // ---------- Load / Save (charger / sauver) ----------
        EN.put("load.no_save", "No save found. Use 'save' first, or pass the full path to 'load'.");
        EN.put("load.looking", "Looking for save at: %s");
        EN.put("load.failed", "Load failed: %s");
        EN.put("load.loaded_hero", "Loaded hero: %s (Lvl %d) HP %d/%d Room: %s");
        EN.put("save.ok", "Game saved to: %s");
        EN.put("save.failed", "Save failed (could not write): %s");
        EN.put("save.missing_state", "Missing game state.");

        FR.put("load.no_save", "Aucune sauvegarde trouvée. Utilisez 'save' d'abord, ou donnez le chemin complet à 'load'.");
        FR.put("load.looking", "Recherche de la sauvegarde : %s");
        FR.put("load.failed", "Échec du chargement : %s");
        FR.put("load.loaded_hero", "Héros chargé : %s (Niv %d) PV %d/%d Lieu : %s");
        FR.put("save.ok", "Partie sauvegardée : %s");
        FR.put("save.failed", "Échec de la sauvegarde (écriture impossible) : %s");
        FR.put("save.missing_state", "État du jeu manquant.");

        // ---------- Vues combat (heros / monstres) ----------
        EN.put("combatant.line", "%s | HP %d/%d | ATK %d");
        EN.put("hero.extras", "Lvl %d | ATK %d | DEF %d | XP %d | Room: %s");
        EN.put("hero.resource", "%s %d/%d");
        EN.put("hero.move_failed", "Move failed.");
        EN.put("hero.wrong_code", "Wrong code.");
        EN.put("hero.picked_up", "Picked up: %s");
        EN.put("hero.item_not_found", "Item not found.");
        EN.put("hero.level_up", "Level up!");
        EN.put("hero.weapon_equipped", "Weapon equipped: %s");
        EN.put("hero.armor_equipped", "Armor equipped: %s");
        EN.put("hero.weapon_removed", "Weapon removed.");
        EN.put("hero.armor_removed", "Armor removed.");
        EN.put("hero.assassin_attack", "You strike fast.");
        EN.put("hero.assassin_special", "You hide in the shadows...");
        EN.put("hero.warrior_attack", "You swing your weapon hard.");
        EN.put("hero.warrior_special", "You shout a war cry!");
        EN.put("hero.mage_attack", "You cast a spell.");
        EN.put("hero.mage_special", "You focus your magic...");
        EN.put("monster.xp_reward", "XP reward: %d");
        EN.put("monster.dragon_strike", "The dragon lashes with claws and tail.");
        EN.put("monster.dragon_prepare_fire", "The dragon inhales, throat glowing...");
        EN.put("monster.dwarf_swing", "The dwarf swings a heavy axe.");
        EN.put("monster.dwarf_defensive", "The dwarf raises shield and braces.");
        EN.put("monster.troll_swing", "The troll swings a crude club.");
        EN.put("monster.troll_angry", "The troll roars and beats its chest.");

        FR.put("combatant.line", "%s | PV %d/%d | ATQ %d");
        FR.put("hero.extras", "Niv %d | ATQ %d | DEF %d | XP %d | Lieu : %s");
        FR.put("hero.resource", "%s %d/%d");
        FR.put("hero.move_failed", "Déplacement impossible.");
        FR.put("hero.wrong_code", "Mauvais code.");
        FR.put("hero.picked_up", "Ramassé : %s");
        FR.put("hero.item_not_found", "Objet introuvable.");
        FR.put("hero.level_up", "Niveau supérieur !");
        FR.put("hero.weapon_equipped", "Arme équipée : %s");
        FR.put("hero.armor_equipped", "Armure équipée : %s");
        FR.put("hero.weapon_removed", "Arme retirée.");
        FR.put("hero.armor_removed", "Armure retirée.");
        FR.put("hero.assassin_attack", "Vous frappez rapidement.");
        FR.put("hero.assassin_special", "Vous vous cachez dans l'ombre...");
        FR.put("hero.warrior_attack", "Vous frappez très fort.");
        FR.put("hero.warrior_special", "Vous poussez un cri de guerre !");
        FR.put("hero.mage_attack", "Vous lancez un sort.");
        FR.put("hero.mage_special", "Vous concentrez votre magie...");
        FR.put("monster.xp_reward", "Récompense XP : %d");
        FR.put("monster.dragon_strike", "Le dragon attaque avec griffes et queue.");
        FR.put("monster.dragon_prepare_fire", "Le dragon inspire, la gorge luisante...");
        FR.put("monster.dwarf_swing", "Le nain balance une lourde hache.");
        FR.put("monster.dwarf_defensive", "Le nain se met en position défensive.");
        FR.put("monster.troll_swing", "Le troll frappe avec une massue.");
        FR.put("monster.troll_angry", "Le troll rugit et se frappe la poitrine.");

        EN.put("combatant.attack", "Attack : %d");
        FR.put("combatant.attack", "Attaque : %d");

        EN.put("combatant.hp", "HP  : %d / %d");
        FR.put("combatant.hp", "PV : %d / %d");

        EN.put("hero.location", "Location: %s");
        FR.put("hero.location", "Lieu : %s");

        EN.put("hero.energy", "Energy : %s");
        FR.put("hero.energy", "Energie : %s");

        EN.put("hero.total_attack", "Total Attack : %d");
        FR.put("hero.total_attack", "Attaque Total: %d");

        EN.put("hero.xp", "XP : %d / %d");
        FR.put("hero.xp", "XP : %d / %d");

        // ---------- Objets du domaine (objets / lieux) ----------
        // Objets (par nom simple de classe)
        EN.put("weapon.attack_bonus", "Adds %s attack");
        FR.put("weapon.attack_bonus", "Ajoute %s attaque");

        EN.put("equipment.defence_bonus", "Adds %s defence");
        FR.put("equipment.defence_bonus", "Ajoute %s défense");
        
        EN.put("wand.power_bonus", "Adds %s resources");
        FR.put("wand.power_bonus", "Ajoute %s ressources");

        EN.put("healingwand.healing_bonus", "Adds %s HP");
        FR.put("healingwand.healing_bonus", "Ajoute %s points de vie");

        EN.put("food.heal_bonus", "Adds %s HP");
        FR.put("food.heal_bonus", "Ajoute %s points de vie");

        EN.put("item.Apple.name", "Apple");
        FR.put("item.Apple.name", "Pomme");
        EN.put("item.Apple.desc", "A simple apple.");
        FR.put("item.Apple.desc", "Une simple pomme.");

        EN.put("item.CookedMeat.name", "Cooked meat");
        FR.put("item.CookedMeat.name", "Viande cuite");
        EN.put("item.CookedMeat.desc", "A piece of cooked meat.");
        FR.put("item.CookedMeat.desc", "Un morceau de viande cuite.");

        EN.put("item.HealingPotion.name", "Healing potion");
        FR.put("item.HealingPotion.name", "Potion de soin");
        EN.put("item.HealingPotion.desc", "Restores some health.");
        FR.put("item.HealingPotion.desc", "Restaure des points de vie.");

        EN.put("item.FireWand.name", "Fire wand");
        FR.put("item.FireWand.name", "Baguette de feu");
        EN.put("item.FireWand.desc", "A wand that channels fire magic.");
        FR.put("item.FireWand.desc", "Une baguette qui canalise la magie du feu.");

        EN.put("item.IceWand.name", "Ice wand");
        FR.put("item.IceWand.name", "Baguette de glace");
        EN.put("item.IceWand.desc", "A wand that channels ice magic.");
        FR.put("item.IceWand.desc", "Une baguette qui canalise la magie de glace.");

        EN.put("item.HealingWand.name", "Healing wand");
        FR.put("item.HealingWand.name", "Baguette de soin");
        EN.put("item.HealingWand.desc", "A wand that can heal its user.");
        FR.put("item.HealingWand.desc", "Une baguette capable de soigner son utilisateur.");

        EN.put("item.IronSword.name", "Iron sword");
        FR.put("item.IronSword.name", "Épée en fer");
        EN.put("item.IronSword.desc", "A basic iron sword.");
        FR.put("item.IronSword.desc", "Une épée simple en fer.");

        EN.put("item.LongBow.name", "Long bow");
        FR.put("item.LongBow.name", "Arc long");
        EN.put("item.LongBow.desc", "A long bow for ranged attacks.");
        FR.put("item.LongBow.desc", "Un arc long pour attaquer à distance.");

        EN.put("item.BattleAxe.name", "Battle axe");
        FR.put("item.BattleAxe.name", "Hache de guerre");
        EN.put("item.BattleAxe.desc", "A heavy battle axe.");
        FR.put("item.BattleAxe.desc", "Une lourde hache de guerre.");

        EN.put("item.LeatherArmor.name", "Leather armor");
        FR.put("item.LeatherArmor.name", "Armure en cuir");
        EN.put("item.LeatherArmor.desc", "Light armor made of leather.");
        FR.put("item.LeatherArmor.desc", "Une armure légère en cuir.");

        EN.put("item.WoodenShield.name", "Wooden shield");
        FR.put("item.WoodenShield.name", "Bouclier en bois");
        EN.put("item.WoodenShield.desc", "A simple wooden shield.");
        FR.put("item.WoodenShield.desc", "Un simple bouclier en bois.");

        // Lieux (par nom, normalise avec safeKey: minuscules + espaces -> _)
        EN.put("location.tower.name", "Tower");
        FR.put("location.tower.name", "Tour");
        EN.put("location.tower.desc", "This is the starting point of the game.");
        FR.put("location.tower.desc", "C'est le point de départ du jeu.");

        EN.put("location.village.name", "Village");
        FR.put("location.village.name", "Village");
        EN.put("location.village.desc", "The village is ok.");
        FR.put("location.village.desc", "Le village est correct.");

        EN.put("location.bigcave.name", "Big cave");
        FR.put("location.bigcave.name", "Grande grotte");
        EN.put("location.bigcave.desc", "Here, we can find important objects.");
        FR.put("location.bigcave.desc", "Ici, on peut trouver des objets importants.");

        EN.put("location.mirage.name", "Mirage");
        FR.put("location.mirage.name", "Mirage");
        EN.put("location.mirage.desc", "We can drink here.");
        FR.put("location.mirage.desc", "On peut boire ici.");

        EN.put("location.losttemple.name", "Lost temple");
        FR.put("location.losttemple.name", "Temple perdu");
        EN.put("location.losttemple.desc", "This temple is 30 years old.");
        FR.put("location.losttemple.desc", "Ce temple a 30 ans.");

        EN.put("location.rootcavern.name", "Root cavern");
        FR.put("location.rootcavern.name", "Caverne des racines");
        EN.put("location.rootcavern.desc", "This cavern...");
        FR.put("location.rootcavern.desc", "Cette caverne...");

        EN.put("location.dragonlairzone.name", "Dragon lair");
        FR.put("location.dragonlairzone.name", "Antre du dragon");
        EN.put("location.dragonlairzone.desc", "This is the location with the final boss.");
        FR.put("location.dragonlairzone.desc", "C'est le lieu du boss final.");

        // ---------- Commande music ----------
        EN.put("music.usage", "Usage: music [on|off|mute|unmute]");
        EN.put("music.muted", "Music muted.");
        EN.put("music.unmuted", "Music unmuted.");
        EN.put("music.current_muted", "Music is currently muted.");
        EN.put("music.current_playing", "Music is currently playing.");

        FR.put("music.usage", "Usage : music [on|off|mute|unmute]");
        FR.put("music.muted", "Musique coupée.");
        FR.put("music.unmuted", "Musique activée.");
        FR.put("music.current_muted", "La musique est actuellement coupée.");
        FR.put("music.current_playing", "La musique est actuellement en lecture.");

        // ---------- Launcher ----------
        EN.put("launcher.title", "Choose game mode:");
        EN.put("launcher.option_console", "1) Console (Text UI)");
        EN.put("launcher.option_graphic", "2) Graphic (JavaFX)");
        EN.put("launcher.config", "CONFIG");
        EN.put("launcher.config.title", "Graphics configuration");
        EN.put("launcher.config.header", "Choose game resolution");
        EN.put("launcher.config.content", "Resolution:");
        EN.put("launcher.res.fullscreen", "Fullscreen");
        EN.put("launcher.prompt", "> ");
        EN.put("launcher.invalid", "Invalid choice. Type 1 or 2.");
        EN.put("ui.hero_choice.title", "Hero selection");
        EN.put("ui.hero_choice.header", "Choose your hero");
        EN.put("ui.hero_choice.content", "Class:");
        EN.put("ui.map_choice.title", "Map selection");
        EN.put("ui.map_choice.header", "Choose a map");
        EN.put("ui.map_choice.content", "Map:");

        FR.put("launcher.title", "Choisissez le mode de jeu :");
        FR.put("launcher.option_console", "1) Console (Text UI)");
        FR.put("launcher.option_graphic", "2) Graphique (JavaFX)");
        FR.put("launcher.config", "CONFIG");
        FR.put("launcher.config.title", "Configuration graphique");
        FR.put("launcher.config.header", "Choisissez la résolution du jeu");
        FR.put("launcher.config.content", "Résolution :");
        FR.put("launcher.res.fullscreen", "Plein écran");
        FR.put("launcher.prompt", "> ");
        FR.put("launcher.invalid", "Choix invalide. Tapez 1 ou 2.");
        FR.put("ui.hero_choice.title", "Choix du héros");
        FR.put("ui.hero_choice.header", "Choisissez votre héros");
        FR.put("ui.hero_choice.content", "Classe :");
        FR.put("ui.map_choice.title", "Choix de la map");
        FR.put("ui.map_choice.header", "Choisissez une map");
        FR.put("ui.map_choice.content", "Map :");
    }

    private GeneralLanguageSettings() {}

    public static AppLanguage getCurrentLanguage() {
        return current.get();
    }

    public static void setCurrentLanguage(AppLanguage language) {
        current.set(language != null ? language : AppLanguage.EN);
    }

    public static ObjectProperty<AppLanguage> currentLanguageProperty() {
        return current;
    }

    public static String text(String key) {
        if (key == null) return "";
        Map<String, String> dict = getCurrentLanguage() == AppLanguage.FR ? FR : EN;
        return dict.getOrDefault(key, key);
    }

    public static String format(String key, Object... args) {
        return String.format(text(key), args);
    }

    // ---------- Aides pour traduire les objets du domaine ----------
    // On centralise ici pour eviter de dependre d'une autre classe.

    public static String itemName(Item item) {
        if (item == null) return "";
        String key = "item." + item.getClass().getSimpleName() + ".name";
        String translated = text(key);
        return translated.equals(key) ? item.getName() : translated;
    }

    public static String itemDescription(Item item) {
        if (item == null) return "";
        String key = "item." + item.getClass().getSimpleName() + ".desc";
        String translated = text(key);
        return translated.equals(key) ? item.getDescription() : translated;
    }

    public static String locationName(Location location) {
        if (location == null) return "";
        String key = "location." + safeKey(location.getName()) + ".name";
        String translated = text(key);
        return translated.equals(key) ? location.getName() : translated;
    }

    public static String locationDescription(Location location) {
        if (location == null) return "";
        String key = "location." + safeKey(location.getName()) + ".desc";
        String translated = text(key);
        return translated.equals(key) ? location.getDesc() : translated;
    }

    private static String safeKey(String raw) {
        if (raw == null) return "unknown";
        return raw.trim().toLowerCase().replaceAll("\\s+", "_");
    }
}

