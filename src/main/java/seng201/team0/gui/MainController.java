package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.services.NameService;

public class MainController extends ScreenController {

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


    public MainController(RaceManager raceManager) { super(raceManager); }

    public void updateStats() {
        moneyLabel.setText(String.format("Money : $%,d", getRaceManager().getMoney()));
        seasonLabel.setText(String.format("Season Length: %s", getRaceManager().getSeasonLength()));
        raceLabel.setText(String.format("Races remaining: %s", getRaceManager().getSeasonLength()-getRaceManager().getRacesEntered()));

    }
    public void onGarageClicked() {
        getRaceManager().openGarage();
    }

    public void onShopClicked() {
        getRaceManager().openShop();
    }

    public void onRaceClicked() {
        getRaceManager().setupRace();
    }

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
