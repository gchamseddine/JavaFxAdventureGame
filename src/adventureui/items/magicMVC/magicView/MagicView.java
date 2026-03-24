package adventureui.items.magicMVC.magicView;

import adventureui.items.itemView.ItemView;

public class MagicView extends ItemView {
    
    private final PowerView powerView;

    public MagicView(){
        super();

        this.powerView = new PowerView();

        getChildren().addAll(
            powerView
        );
    }

    public PowerView getPowerView(){
        return powerView;
    }
}
