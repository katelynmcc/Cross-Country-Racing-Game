package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.services.NameService;
import seng201.team0.services.ShopService;

/**
 * The controller class for the MainScreen, manages the different elements of the screen and links it with necessary behaviours
 *
 * @author Hannah
 */
public class MainController extends ScreenController {
    /// fxml elements
    @FXML
    private Label greeterLabel;
    @FXML
    private Button garageButton;
    @FXML
    private Button raceButton;
    @FXML
    private Button shopButton;
    @FXML
    private Label moneyLabel;
    @FXML
    private Label seasonLabel;
    @FXML
    private Label raceLabel;

    /**
     * Constructs the controller and links it with the race manager
     *
     * @param raceManager - the games hub of player and game flow information
     */
    public MainController(RaceManager raceManager) { super(raceManager); }

    /**
     * Updates the players money, chosen season length, and races entered
     */
    public void updateStats() {
        moneyLabel.setText(String.format("Money : $%,d", ShopService.getMoney()));
        seasonLabel.setText(String.format("Season Length: %s", getRaceManager().getSeasonLength()));
        raceLabel.setText(String.format("Races remaining: %s", getRaceManager().getSeasonLength()-getRaceManager().getRacesEntered()));
    }

    /**
     * Asks race manager to prepare and set up the garage screen
     */
    public void onGarageClicked() {
        getRaceManager().openGarage();
    }

    /**
     * Asks race manager to prepare and set up the shop screen
     */
    public void onShopClicked() {
        getRaceManager().openShop();
    }

    /**
     * Asks race manager to prepare and set up the race setup screen
     */
    public void onRaceClicked() {
        getRaceManager().setupRace();
    }

    /**
     * Sets all Labels to display information and assigns behaviours to buttons
     */
    public void initialize() {
        greeterLabel.setText("Hi, " + NameService.capitalize(getRaceManager().getName()) + "!");
        updateStats();
        garageButton.setOnAction(event -> onGarageClicked());
        shopButton.setOnAction(event -> onShopClicked());
        raceButton.setOnAction(event -> onRaceClicked());
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/MainScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Main Screen";
    }

}
