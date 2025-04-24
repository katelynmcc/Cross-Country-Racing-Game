package seng201.team0.gui;

import seng201.team0.RaceManager;

public class CarSetupController extends ScreenController {

    CarSetupController(RaceManager raceManager) { super(raceManager); }

    @Override
    protected String getFXMLFile() {
        return "/fxml/CarSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Choose your Car!";
    }

}
