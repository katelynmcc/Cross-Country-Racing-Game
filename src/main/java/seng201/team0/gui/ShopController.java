package seng201.team0.gui;

import seng201.team0.RaceManager;

public class ShopController extends ScreenController {

    public ShopController(RaceManager raceManager) { super(raceManager); }

    @Override
    protected String getFXMLFile() {
        return "/fxml/ShopScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop";
    }
}
