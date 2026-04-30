package adventureui.items.weaponsMVC.weaponsModel;

import oldgame.domain.items.weapons.BattleAxe;
import javafx.scene.image.Image;

public class BattleAxeModel extends WeaponsModel {
    
    private final BattleAxe battleAxe;
    
    public BattleAxeModel(BattleAxe battleAxe){
        super(battleAxe);
        this.battleAxe = battleAxe;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/battleaxe.png")
                )
            )
        );
    }
}
