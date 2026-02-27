package heroes.controller;

import heroes.model.HeroesModel;
import heroes.view.HeroView;

public class HeroController {

    private final HeroesModel model;
    private final HeroView view;

    public HeroController(HeroesModel model, HeroView view) {
        this.model = model;
        this.view = view;

        view.bind(model);
    }
}