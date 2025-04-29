package seng201.team0.gui;

import seng201.team0.RaceManager;

public class MainController extends ScreenController {

    public MainController(RaceManager raceManager) { super(raceManager); }

    @Override
    protected String getFXMLFile() {
        return "/fxml/MainScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Main Screen";
    }

}
