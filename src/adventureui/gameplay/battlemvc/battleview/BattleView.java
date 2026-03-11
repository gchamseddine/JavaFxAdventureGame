package adventureui.gameplay.battlemvc.battleview;


import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BattleView extends VBox {

    private final HeroView heroView = new HeroView();
    private final MonsterView monsterView = new MonsterView();

    private final Button attackButton = new Button("Attack");
    private final ListView<String> logView = new ListView<>();

    public BattleView() {
        setSpacing(15);

        HBox panels = new HBox(30, heroView, monsterView);
        HBox actions = new HBox(10, attackButton);

        logView.setPrefHeight(160);

        getChildren().addAll(panels, actions, logView);
    }

    public HeroView getHeroView() { return heroView; }
    public MonsterView getMonsterView() { return monsterView; }

    public Button getAttackButton() { return attackButton; }
    public ListView<String> getLogView() { return logView; }
}