package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.RaceManager;

/**
 * Controller for the Starting Page of app; "WelcomeScreen.fxml"
 *
 * @author Hannah
 */
public class WelcomeController extends ScreenController {
    /// FXML element of screen
    @FXML
    private Button startButton;

    /**
     * Constructs the controller and links it with the race manager
     *
     * @param raceManager - the games' hub of player and game flow information
     */
    public WelcomeController(RaceManager raceManager) { super(raceManager); }

    /**
     * connects button th behaviour method
     */
    public void initialize() {
        startButton.setOnAction(event -> {onStartClicked();});
    }

    /**
     * Asks the race manager to prepare and display the User Setup Screen
     */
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
