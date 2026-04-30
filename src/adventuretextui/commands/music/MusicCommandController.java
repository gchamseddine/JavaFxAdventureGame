package adventuretextui.commands.music;

import audio.MusicToggle;

public class MusicCommandController extends mvc.Controller {

    private final MusicCommandModel model;
    private final MusicCommandView view;

    public MusicCommandController(MusicCommandModel model, MusicCommandView view) {
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public MusicCommandModel getModel() {
        return model;
    }

    @Override
    public MusicCommandView getView() {
        return view;
    }

    public void execute() {
        if (!model.hasArg()) {
            view.showCurrent(MusicToggle.isMuted());
            view.showUsage();
            return;
        }

        if (model.isExplicitMute()) {
            MusicToggle.setMuted(true);
            view.showMuted();
            return;
        }

        if (model.isExplicitUnmute()) {
            MusicToggle.setMuted(false);
            view.showUnmuted();
            return;
        }

        // Sinon, par defaut on inverse l'etat.
        MusicToggle.toggle();
        view.showCurrent(MusicToggle.isMuted());
    }
}

