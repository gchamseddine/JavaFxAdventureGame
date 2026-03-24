package adventureui.items.magicMVC.magicController;

import adventureui.items.itemController.ItemController;
import adventureui.items.magicMVC.magicModel.MagicModel;
import adventureui.items.magicMVC.magicView.MagicView;

public class MagicController extends ItemController {
    private final MagicModel model;
    private final MagicView view;

    private final PowerController powerController;

    public MagicController(MagicModel model, MagicView view){
        super(model , view);
        this.model = model;
        this.view = view;

        this.powerController = new PowerController(model, view.getPowerView());

        subControllers.add(powerController);
    }
    
    @Override
    public MagicModel getModel(){
        return model;
    }

    @Override
    public MagicView getView(){
        return view;
    }

}
