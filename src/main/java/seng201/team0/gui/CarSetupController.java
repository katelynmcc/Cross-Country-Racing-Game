package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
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
        //limited to 3 cars at this stage
    }

    public void onCarClicked(List<Car> cars, int carIndex) {
        updateCarStats(cars.get(carIndex));
        buyButton.setDisable(false);
        }

    public void updateCarStats(Car car) {
        carNameLabel.setText(car.getName());
        speedLabel.setText(String.format("Top Speed: %skm/hr", car.getSpeed()));
        handlingLabel.setText(String.format("Handling: %s", car.getHandling()));
        fuelLabel.setText(String.format("Fuel Economy: %skm/tank", car.getFuelEconomy()));
        reliabilityLabel.setText(String.format("Reliability: %s", car.getReliabilityString()));
        carPriceLabel.setText(String.format("$%,d", car.getCost()));
    }

    public void initialize() {
        greetingLabel.setText( NameService.capitalize(name) + ", choose you car!");
        moneyLabel.setText(String.format("BANK $%,d", getRaceManager().getMoney()));
        buyButton.setDisable(true);
        continueButton.setOnAction(event -> onContinueClicked());
        //should only work if at least one car is owned!

        /**
         * This ListView Initialisation authored by seng201 teaching team & Hannah
         */
        // Initializing the ListView
        carList.setCellFactory(new CarCellFactory());
        carList.setItems(FXCollections.observableArrayList(getRaceManager().getDefaultCars()));

        // Handling user input with ListViews
        // By default a user can only select one item, though we can allow multiple with
        carList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        // Add a listener that runs when the selection changes (and just prints it for now)
        carList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            onCarClicked(getRaceManager().getDefaultCars(), carList.getSelectionModel().getSelectedIndices().getFirst());

            /**
             * next is assigning buttons to their functions
             * @author Hannah
             */
            buyButton.setOnAction(event -> onBuyClicked());
        });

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
