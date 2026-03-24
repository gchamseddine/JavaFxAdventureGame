package adventureui.items.bagMVC.bagView;

import adventureui.items.itemView.ItemView;

public class BagView extends ItemView {

    private final BagCountView countView;
    private final BagContentsView contentsView;

    public BagView() {
        super();

        this.countView = new BagCountView();
        this.contentsView = new BagContentsView();

        getChildren().addAll(countView, contentsView);
    }

    public BagCountView getCountView() {
        return countView;
    }

    public BagContentsView getContentsView() {
        return contentsView;
    }
}