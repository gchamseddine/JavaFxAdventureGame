package adventureui.items.bagMVC.bagView;

import adventureui.items.itemView.ItemView;

public class BagView extends ItemView {

    private final BagCountView countView;
    //private final BagContentsView contentsView;
    private final BagItemsView itemsView;

    public BagView() {
        super();

        this.countView = new BagCountView();
        this.itemsView = new BagItemsView();

        getChildren().clear();
        getChildren().addAll(
            getNameView(),
            countView,
            itemsView
        );

        setSpacing(10);
    }

    public BagCountView getCountView() {
        return countView;
    }

    public BagItemsView getItemsView() {
        return itemsView;
    }
}