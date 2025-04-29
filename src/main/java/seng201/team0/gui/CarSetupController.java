package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.services.NameService;

import java.util.List;

public class CarSetupController extends ScreenController {

    @FXML
    private Label greetingLabel;
    @FXML
    private Label moneyLabel;
    @FXML
    private Button buyButton;
    @FXML
    private Button continueButton;
    @FXML
    private ListView<Car> carList;
    @FXML
    private Label carNameLabel;
    @FXML
    private Label carPriceLabel;
    @FXML
    private Label speedLabel;
    @FXML
    private Label handlingLabel;
    @FXML
    private Label fuelLabel;
    @FXML
    private Label reliabilityLabel;
    private final String name = getRaceManager().getName();
    private List<Car> boughtCars;

    public CarSetupController(RaceManager raceManager) { super(raceManager); }

    public void onBuyClicked() {
        //links to a shop service for buying and ownership
        //updates the money view
        //updates the car to "owned" in listView
    }
    public void initialize() {
        greetingLabel.setText( NameService.capitalizeName(name) + ", choose you car!");

        continueButton.setOnAction(event -> onContinueClicked());
    }

    private void onContinueClicked() {
        getRaceManager().onCarSetupComplete(boughtCars);
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/CarSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Choose your Car!";
    }

}
