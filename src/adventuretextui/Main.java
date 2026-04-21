package adventuretextui;

import adventuretextui.gameenginemvc.gameenginecontroller.TextGameEngineController;
import adventuretextui.gameenginemvc.gameenginemodel.TextGameEngineModel;
import adventuretextui.gameenginemvc.gameengineview.TextGameEngineView;

public class Main {

    public static void main(String[] args) {
        new TextGameEngineController(new TextGameEngineModel(), new TextGameEngineView()).start();
    }
}

