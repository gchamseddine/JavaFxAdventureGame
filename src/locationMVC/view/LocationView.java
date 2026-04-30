package locationMVC.view;

import mvc.View;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.items.Item;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.npcs.Creatures;
import oldgame.domain.character.combatants.heroes.Assassins;
import oldgame.domain.location.Direction;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;

import java.util.Map;

public class LocationView extends GridPane implements View {

    private static final int GRID_SIZE = 9;
    private double cellSize = 110;

    @FunctionalInterface
    public interface CellContentProvider {
        Object getCellContent(int row, int col);
    }

    // --- Theme visuel ---
    private String backgroundColor = "#1a1a2e";
    private String borderColor     = "#4a4a8a";
    private String emptyCellColor  = "#1a1a3a";

    // --- Sprite du joueur (heros) ---
    private Image playerImage;

    public LocationView() {
        this.setHgap(2);
        this.setVgap(2);
        this.setPadding(new Insets(10));
        lockGridGeometry();
        applyTheme();
    }

    public boolean setCellSize(double newCellSize) {
        double s = Math.max(30, Math.min(260, newCellSize));
        if (Math.abs(s - cellSize) < 0.5) return false;
        cellSize = s;
        lockGridGeometry();
        return true;
    }

    public double getCellSize() {
        return cellSize;
    }

    public double basePixelWidth() {
        // Largeur "naturelle" de la grille (sans scale) : cellules + gaps + padding.
        double cells = GRID_SIZE * cellSize;
        double gaps = (GRID_SIZE - 1) * getHgap();
        double pad = getPadding() == null ? 0 : (getPadding().getLeft() + getPadding().getRight());
        return cells + gaps + pad;
    }

    public double basePixelHeight() {
        // Hauteur "naturelle" de la grille (sans scale) : cellules + gaps + padding.
        double cells = GRID_SIZE * cellSize;
        double gaps = (GRID_SIZE - 1) * getVgap();
        double pad = getPadding() == null ? 0 : (getPadding().getTop() + getPadding().getBottom());
        return cells + gaps + pad;
    }

    private void lockGridGeometry() {
        // Force une grille uniforme : meme taille pour chaque case,
        // sinon GridPane peut "tricher" en fonction du contenu (labels/images).
        getColumnConstraints().clear();
        getRowConstraints().clear();

        for (int i = 0; i < GRID_SIZE; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setMinWidth(cellSize);
            cc.setPrefWidth(cellSize);
            cc.setMaxWidth(cellSize);
            getColumnConstraints().add(cc);

            RowConstraints rc = new RowConstraints();
            rc.setMinHeight(cellSize);
            rc.setPrefHeight(cellSize);
            rc.setMaxHeight(cellSize);
            getRowConstraints().add(rc);
        }
    }

    // --- mvc.View ---

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
        setDisable(false);
    }

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
        setDisable(true);
    }

    // --- Theme ---

    public void applyTheme(String backgroundColor, String borderColor, String emptyCellColor) {
        this.backgroundColor = backgroundColor;
        this.borderColor     = borderColor;
        this.emptyCellColor  = emptyCellColor;
        applyTheme();
    }

    private void applyTheme() {
        this.setStyle("-fx-background-color: " + backgroundColor + ";");
    }

    // --- Mise a jour ---

    public void update(CellContentProvider contentProvider, int playerRow, int playerCol) {
        this.getChildren().clear();
        for (int row = 0; row < GRID_SIZE; row++)
            for (int col = 0; col < GRID_SIZE; col++)
                this.add(buildCell(row, col, contentProvider.getCellContent(row, col), row == playerRow && col == playerCol), col, row);
    }

    public void setPlayerObject(Object playerDomain) {
        // On essaye de reutiliser le meme resolveur d'images que pour la map.
        this.playerImage = playerDomain == null ? null : resolveImage(playerDomain);
    }

    // --- Construction d'une case ---

    private StackPane buildCell(int row, int col, Object content, boolean isPlayerHere) {
        StackPane cell = new StackPane();
        cell.setPrefSize(cellSize, cellSize);
        cell.setMinSize(cellSize, cellSize);
        cell.setMaxSize(cellSize, cellSize);

        boolean isBorder = (row == 0 || row == GRID_SIZE - 1
                || col == 0 || col == GRID_SIZE - 1);

        String bg = isBorder ? borderColor : emptyCellColor;
        cell.setStyle("-fx-background-color: " + bg + "; -fx-border-color: " + borderColor + "; -fx-border-width: 1;");

        if (content != null) {
            Image img = resolveImage(content);
            if (img != null) {
                ImageView iv = new ImageView(img);
                double icon = Math.max(18, cellSize * 0.70);
                iv.setFitWidth(icon);
                iv.setFitHeight(icon);
                iv.setPreserveRatio(true);
                iv.setSmooth(true);
                cell.getChildren().add(iv);
            } else {
                Label label = new Label(getCellText(content));
                label.setWrapText(true);
                label.setAlignment(Pos.CENTER);
                label.setStyle(getCellStyle(content));
                label.setMaxWidth(cellSize - 8);
                label.setMaxHeight(cellSize - 8);
                cell.getChildren().add(label);
            }
        }

        if (isPlayerHere) {
            if (playerImage != null) {
                ImageView hero = new ImageView(playerImage);
                double h = Math.max(14, cellSize * 0.52);
                hero.setFitWidth(h);
                hero.setFitHeight(h);
                hero.setPreserveRatio(true);
                hero.setSmooth(true);
                StackPane.setAlignment(hero, Pos.CENTER);
                cell.getChildren().add(hero);
            } else {
                Label player = new Label("🙂");
                player.setStyle("-fx-font-size: 18;");
                StackPane.setAlignment(player, Pos.CENTER);
                cell.getChildren().add(player);
            }
        }

        return cell;
    }

    private String getCellText(Object content) {
        if (content instanceof Exit exit) {
            // Emoji  n'est pas fiable sur Windows, on met un texte clair.
            Direction d = exit.getExit();
            if (d == null) return "EXIT";
            return switch (d) {
                case NORTH -> "EXIT N";
                case SOUTH -> "EXIT S";
                case EAST  -> "EXIT E";
                case WEST  -> "EXIT W";
                default    -> "EXIT";
            };
        }
        if (content instanceof Item)      return ((Item) content).getName();
        if (content instanceof Monsters)  return ((Monsters) content).getName();
        if (content instanceof Creatures) return ((Creatures) content).getName();
        return "";
    }

    private String getCellStyle(Object content) {
        if (content instanceof Exit)      return "-fx-text-fill: #ffdd44; -fx-font-size: 18; -fx-font-weight: bold;";
        if (content instanceof Item)      return "-fx-text-fill: #44ddaa; -fx-font-size: 10;";
        if (content instanceof Monsters)  return "-fx-text-fill: #ff4444; -fx-font-size: 10;";
        if (content instanceof Creatures) return "-fx-text-fill: #44aaff; -fx-font-size: 10;";
        return "";
    }

    private static final Map<Class<?>, String> IMAGE_BY_DOMAIN_CLASS = Map.ofEntries(
            Map.entry(oldgame.domain.items.weapons.LongBow.class, "/ressources/images/longbow.png"),
            Map.entry(oldgame.domain.items.weapons.IronSword.class, "/ressources/images/sword.png"),
            Map.entry(oldgame.domain.items.weapons.BattleAxe.class, "/ressources/images/battleaxe.png"),

            Map.entry(oldgame.domain.items.magic.IceWand.class, "/ressources/images/icewand.png"),
            Map.entry(oldgame.domain.items.magic.HealingWand.class, "/ressources/images/healingwand.png"),
            Map.entry(oldgame.domain.items.magic.FireWand.class, "/ressources/images/firewand.png"),

            Map.entry(oldgame.domain.items.food.CookedMeat.class, "/ressources/images/cookedmeat.png"),
            Map.entry(oldgame.domain.items.food.HealingPotion.class, "/ressources/images/potion.png"),
            Map.entry(oldgame.domain.items.food.Apple.class, "/ressources/images/apple.png"),

            Map.entry(oldgame.domain.items.equipment.WoodenShield.class, "/ressources/images/shield.png"),
            Map.entry(oldgame.domain.items.equipment.LeatherArmor.class, "/ressources/images/armor.png"),

            Map.entry(oldgame.domain.character.combatants.heroes.Warriors.class, "/ressources/images/warriors.png"),
            Map.entry(oldgame.domain.character.combatants.heroes.Mages.class, "/ressources/images/mages.png"),
            Map.entry(Assassins.class, "/ressources/images/assassin.jpg"),

            Map.entry(oldgame.domain.character.combatants.monsters.Dragon.class, "/ressources/images/dragons.png"),
            Map.entry(oldgame.domain.character.combatants.monsters.Dwarfs.class, "/ressources/images/dwarfs.png"),
            Map.entry(oldgame.domain.character.combatants.monsters.Trolls.class, "/ressources/images/troll.jpg")
    );

    private Image resolveImage(Object content) {
        String path = IMAGE_BY_DOMAIN_CLASS.get(content.getClass());
        if (path == null) return null;
        try {
            return new Image(java.util.Objects.requireNonNull(getClass().getResourceAsStream(path)));
        } catch (Exception e) {
            return null;
        }
    }
}