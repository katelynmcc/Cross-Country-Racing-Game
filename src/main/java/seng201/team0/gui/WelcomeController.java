package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.RaceManager;

import java.io.IOException;

/**
 * Controller for the Starting Page of app; "WelcomeScreen.fxml"
 */

public class WelcomeController extends ScreenController {

    @FXML
    private Button startButton;
    //only attribute

    public WelcomeController(RaceManager raceManager) { super(raceManager); }

    public void initialize() {
        startButton.setOnAction(event -> {onStartClicked();});
    }

    @FXML
    public void onStartClicked() {
        getRaceManager().onGameStart();
    }

    @Override
    public String getFXMLFile() {
        return "/fxml/WelcomeScreen.fxml";
    }

    @Override
    public String getTitle() {
        return "Start Page";
    }
}
