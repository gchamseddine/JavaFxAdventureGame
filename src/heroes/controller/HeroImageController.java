package heroes.controller;

import heroes.model.HeroesModel;
import heroes.view.HeroImageView;

public class HeroImageController {

    private final HeroesModel model;
    private final HeroImageView view;

    public HeroImageController(HeroesModel model, HeroImageView view) {
        this.model = model;
        this.view = view;

        bind();
    }

    private void bind() {
        view.imageProperty().bind(model.imageProperty());
    }
}