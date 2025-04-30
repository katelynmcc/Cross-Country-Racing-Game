package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.RaceManager;

public class ShopController extends ScreenController {

    @FXML
    private Button backButton;

    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    public ShopController(RaceManager raceManager) { super(raceManager); }

    public void initialize() {
        backButton.setOnAction(event -> onBackClicked());
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/ShopScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop";
    }
}
