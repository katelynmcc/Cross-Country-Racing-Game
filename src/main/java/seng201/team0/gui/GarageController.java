package seng201.team0.gui;

import seng201.team0.RaceManager;

public class GarageController extends ScreenController {

    public GarageController(RaceManager raceManager) {super(raceManager);}

    @Override
    protected String getFXMLFile() {
        return "/fxml/GarageScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Garage";
    }
}
