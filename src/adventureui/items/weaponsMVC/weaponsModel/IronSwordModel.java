package adventureui.items.weaponsMVC.weaponsModel;

import oldgame.domain.items.weapons.IronSword;
import javafx.scene.image.Image;

public class IronSwordModel extends WeaponsModel {
    
    private final IronSword ironSword;
    
    public IronSwordModel(IronSword ironSword){
        super(ironSword);
        this.ironSword = ironSword;

        setImage(
            new Image(
                java.util.Objects.requireNonNull(
                    getClass().getResourceAsStream("/ressources/images/sword.png")
                )
            )
        );
    }
}
