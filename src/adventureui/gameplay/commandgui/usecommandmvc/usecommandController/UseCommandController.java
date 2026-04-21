package adventureui.gameplay.commandgui.usecommandmvc.usecommandController;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.usecommandmvc.usecommandModel.UseCommandModel;
import adventureui.gameplay.commandgui.usecommandmvc.usecommandView.UseCommandView;
import adventureui.items.bagMVC.bagModel.BagModel;
import adventureui.items.itemModel.ItemModel;
import domain.character.combatants.heroes.Heroes;
import domain.items.Item;
import mvc.Controller;

public class UseCommandController extends Controller {

    private final UseCommandModel model;
    private final UseCommandView view;

    private final ItemModel itemModel;
    private final Item itemDomain;
    private final Heroes heroDomain;
    private final HeroesModel heroModel;
    private final BagModel bagModel;
    private final Runnable refreshBagAction;

    public UseCommandController(
        UseCommandModel model,
        UseCommandView view,
        ItemModel itemModel,
        Item itemDomain,
        Heroes heroDomain,
        HeroesModel heroModel,
        BagModel bagModel,
        Runnable refreshBagAction
    ) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.itemModel = itemModel;
        this.itemDomain = itemDomain;
        this.heroDomain = heroDomain;
        this.heroModel = heroModel;
        this.bagModel = bagModel;
        this.refreshBagAction = refreshBagAction;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> onUseClicked());
    }

    private void onUseClicked() {
        model.run();

        itemModel.use(heroDomain);
        heroDomain.getBag().removeItem(itemDomain);

        heroModel.syncFromDomain();
        heroModel.syncHeroProps();

        bagModel.syncBagProps();
        refreshBagAction.run();

        model.reset();
    }

    @Override
    public UseCommandModel getModel() {
        return model;
    }

    @Override
    public UseCommandView getView() {
        return view;
    }
}